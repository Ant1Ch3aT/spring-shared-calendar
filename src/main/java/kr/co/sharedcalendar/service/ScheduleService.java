package kr.co.sharedcalendar.service;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.exception.ScheduleNotFoundException;
import kr.co.sharedcalendar.repository.ScheduleRepository;
import kr.co.sharedcalendar.vo.ScheduleCreateVo;
import kr.co.sharedcalendar.vo.ScheduleModifyVo;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Objects;

@Service
@RequiredArgsConstructor
public class ScheduleService implements IScheduleService {
    private final ScheduleRepository repository;

    @Override
    public ScheduleEntity findById(Long id) throws ScheduleNotFoundException {
        ScheduleEntity entity = repository.findById(id).orElseThrow(() -> new ScheduleNotFoundException(id));

        // 논리적 삭제 된 경우
        if (Objects.nonNull(entity.getDeletedAt())) throw new ScheduleNotFoundException(id);

        // todo 접근 가능 확인

        return entity;
    }

    @Override
    public ScheduleEntity create(ScheduleCreateVo vo) {
        ScheduleEntity entity = ScheduleEntity.builder()
                .user(vo.user())
                .name(vo.name())
                .description(vo.description())
                .startAt(vo.startAt())
                .endAt(vo.endAt())
                .build();

        return repository.save(entity);
    }

    @Override
    public ScheduleEntity modify(ScheduleModifyVo vo) throws ScheduleNotFoundException {
        ScheduleEntity entity = findById(vo.scheduleId());

        // 일정 소유자가 아니면 수정 불가
        if (!entity.getUser().equals(vo.user())) throw new ScheduleNotFoundException(vo.scheduleId());

        entity.setName(vo.name());
        entity.setDescription(vo.description());
        entity.setStartAt(vo.startAt());
        entity.setEndAt(vo.endAt());

        return repository.save(entity);
    }

    @Override
    public void softDelete(Long id) throws ScheduleNotFoundException {
        ScheduleEntity entity = findById(id);

        // 일정 소유자가 아니면 삭제 불가
        if (!entity.getId().equals(id)) throw new ScheduleNotFoundException(id);

        entity.setDeletedAt(Instant.now());

        repository.save(entity);
    }

    @Override
    public ScheduleEntity restore(Long id) throws ScheduleNotFoundException {
        ScheduleEntity entity = repository.findById(id).orElseThrow(() -> new ScheduleNotFoundException(id));

        // 일정 소유자가 아니면 복구 불가
        if (!entity.getId().equals(id)) throw new ScheduleNotFoundException(id);

        entity.setDeletedAt(null);

        return repository.save(entity);
    }
}
