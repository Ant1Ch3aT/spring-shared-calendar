package kr.co.sharedcalendar.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import kr.co.sharedcalendar.auth.Auth;
import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.entity.ScheduleMemberEntity;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.exception.ScheduleNotFoundException;
import kr.co.sharedcalendar.exception.UnauthorizedException;
import kr.co.sharedcalendar.exception.UserNotFoundException;
import kr.co.sharedcalendar.response.BasicResponse;
import kr.co.sharedcalendar.service.IScheduleService;
import kr.co.sharedcalendar.vo.ScheduleCreateVo;
import kr.co.sharedcalendar.vo.ScheduleModifyVo;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/schedules")
public class ScheduleController {
    private final IScheduleService service;

    public record Schedule(
            @Schema(description = "일정에 초대받은사람") List<User> guests,
            User owner,
            String name,
            String description,
            Instant startAt,
            Instant endAt,
            @Schema(description = "삭제된 시각 삭제되지 않은 경우 null", nullable = true) Instant deletedAt
    ) {
        public static Schedule create(ScheduleEntity entity) {
            return new Schedule(
                    entity.getMembers() == null ? new ArrayList<>() : entity.getMembers()
                            .stream()
                            .map(User::create)
                            .toList(),
                    User.create(entity.getUser()),
                    entity.getName(),
                    entity.getDescription(),
                    entity.getStartAt(),
                    entity.getEndAt(),
                    entity.getDeletedAt()
            );
        }
    }

    public record User(Long id, String loginId, String name) {
        public static User create(ScheduleMemberEntity entity) {
            return create(entity.getUser());
        }

        public static User create(UserEntity entity) {
            return new User(entity.getId(), entity.getLoginId(), entity.getName());
        }
    }

    public record ScheduleResponse(@Schema(example = "200") int code, Schedule schedule) {
    }

    public record ScheduleCollectResponse(@Schema(example = "200") int code, List<Schedule> schedules) {
    }

    @GetMapping
    @Operation(summary = "검색", description = "일정 시작일 순서대로 일정을 검색한다.")
    @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = ScheduleCollectResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    public ScheduleCollectResponse retrieve(
            @Auth UserEntity user,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) @Schema(example = "2025-11-01T00:00:00.000Z", description = "startAt 보다 이후에 종료한 일정조회") Instant startAt,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) @Schema(example = "2025-11-30T23:59:59.999Z", description = "endAt 보다 이전에 시작한 일정조회") Instant endAt
    ) {
        return new ScheduleCollectResponse(
                200,
                service.retrieve(user, startAt, endAt)
                        .stream()
                        .map(Schedule::create)
                        .toList()
        );
    }

    @GetMapping("deleted")
    @Operation(summary = "휴지통", description = "최근 삭제된 순서대로 삭제된 일정을 조회한다.")
    @ApiResponse(responseCode = "200", description = "조회 성공", content = @Content(schema = @Schema(implementation = ScheduleCollectResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    public ScheduleCollectResponse retrieveDeleted(
            @Auth UserEntity user
    ) {
        return new ScheduleCollectResponse(
                200,
                service.findDeletedAll(user)
                        .stream()
                        .map(Schedule::create)
                        .toList()
        );
    }

    public record SchedulePayloadRequest(
            @Schema(example = "기말고사") String name,
            @Schema(example = "기말고사가 밉다. 그래도 하긴 해야지....") String description,
            Instant startAt, Instant endAt) {
    }

    @PostMapping
    @Operation(summary = "생성", description = "일정을 생성한다.")
    @ApiResponse(responseCode = "200", description = "일정 생성 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    public ScheduleResponse create(
            @RequestBody SchedulePayloadRequest request,
            @Auth UserEntity user
    ) {
        ScheduleCreateVo vo = new ScheduleCreateVo(
                user,
                request.name(),
                request.description(),
                request.startAt(),
                request.endAt()
        );
        ScheduleEntity entity = service.create(vo);
        return new ScheduleResponse(200, Schedule.create(entity));
    }

    @GetMapping("{id}")
    @Operation(summary = "조회", description = "ID로 일정을 조회한다.")
    @ApiResponse(responseCode = "200", description = "일정 조회 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 접근 불가능한 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    public ScheduleResponse find(
            @PathVariable Long id,
            @Auth UserEntity user
    ) throws ScheduleNotFoundException {
        ScheduleEntity entity = service.findById(id, user, false, true);
        return new ScheduleResponse(200, Schedule.create(entity));
    }

    @PostMapping("{id}")
    @Operation(summary = "수정", description = "일정을 수정한다.")
    @ApiResponse(responseCode = "200", description = "일정 수정 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 수정 권한이 없는 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    public ScheduleResponse modify(
            @RequestBody SchedulePayloadRequest request,
            @Auth UserEntity user,
            @PathVariable Long id
    ) throws ScheduleNotFoundException {
        ScheduleModifyVo vo = new ScheduleModifyVo(
                id,
                user,
                request.name(),
                request.description(),
                request.startAt(),
                request.endAt()
        );
        ScheduleEntity entity = service.modify(vo);
        return new ScheduleResponse(200, Schedule.create(entity));
    }

    @DeleteMapping("{id}")
    @Operation(summary = "삭제", description = "일정을 삭제한다.")
    @ApiResponse(responseCode = "200", description = "일정 삭제 성공", content = @Content(schema = @Schema(implementation = BasicResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 수정 권한이 없는 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    public BasicResponse delete(
            @Auth UserEntity user,
            @PathVariable Long id
    ) throws ScheduleNotFoundException {
        service.softDelete(user, id);

        return BasicResponse.successResponse;
    }

    @PostMapping("{id}/restore")
    @Operation(summary = "복구", description = "삭제된 일정을 복구한다.")
    @ApiResponse(responseCode = "200", description = "일정 복구 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 수정 권한이 없는 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    public ScheduleResponse restore(
            @Auth UserEntity user,
            @PathVariable Long id
    ) throws ScheduleNotFoundException {
        ScheduleEntity entity = service.restore(user, id);
        return new ScheduleResponse(200, Schedule.create(entity));
    }

    public record InviteRequest(@Schema(example = "1") Long userId) {
    }

    @PostMapping("{id}/invite")
    @Operation(summary = "일정에 초대", description = "일정에 다른 계정의 읽기 권한을 부여한다.")
    @ApiResponse(responseCode = "200", description = "일정에 초대 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 수정 권한이 없는 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 사용자 혹은 본인", content = @Content(schema = @Schema(implementation = UserNotFoundException.Response.class)))
    public ScheduleResponse invite(
            @Auth UserEntity user,
            @RequestBody InviteRequest request,
            @PathVariable Long id
    ) throws ScheduleNotFoundException, UserNotFoundException {
        ScheduleEntity entity = service.invite(user, id, request.userId);
        return new ScheduleResponse(200, Schedule.create(entity));
    }

    @PostMapping("{id}/revoke")
    @Operation(summary = "일정에 초대 회수", description = "일정에 다른 계정의 읽기 권한을 회수한다.")
    @ApiResponse(responseCode = "200", description = "일정에 초대 회수 성공", content = @Content(schema = @Schema(implementation = ScheduleResponse.class)))
    @ApiResponse(responseCode = "401", description = "로그인 만료됨", content = @Content(schema = @Schema(implementation = UnauthorizedException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 일정 혹은 수정 권한이 없는 일정", content = @Content(schema = @Schema(implementation = ScheduleNotFoundException.Response.class)))
    @ApiResponse(responseCode = "404", description = "존재하지 않는 사용자 혹은 본인", content = @Content(schema = @Schema(implementation = UserNotFoundException.Response.class)))
    public ScheduleResponse revoke(
            @Auth UserEntity user,
            @RequestBody InviteRequest request,
            @PathVariable Long id
    ) throws UserNotFoundException, ScheduleNotFoundException {
        ScheduleEntity entity = service.revoke(user, id, request.userId);
        return new ScheduleResponse(200, Schedule.create(entity));
    }
}
