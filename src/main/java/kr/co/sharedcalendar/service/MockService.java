package kr.co.sharedcalendar.service;

import kr.co.sharedcalendar.entity.ScheduleEntity;
import kr.co.sharedcalendar.entity.ScheduleMemberEntity;
import kr.co.sharedcalendar.entity.UserEntity;
import kr.co.sharedcalendar.repository.ScheduleRepository;
import kr.co.sharedcalendar.repository.UserRepository;

import java.time.Duration;
import java.time.Instant;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import lombok.RequiredArgsConstructor;
import net.datafaker.Faker;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MockService implements IMockService {
    private final UserRepository userRepository;
    private final ScheduleRepository scheduleRepository;
    private final Faker faker = new Faker();

    @Override
    public void run() {
        Instant startAt = Instant.now().atZone(ZoneId.systemDefault())
                .withDayOfMonth(1)
                .toLocalDate()
                .atStartOfDay(ZoneId.systemDefault())
                .toInstant();

        List<UserEntity> users = mockUsers();
        mockSchedules(startAt, users);
    }

    private List<UserEntity> mockUsers() {
        List<UserEntity> users = new ArrayList<>(
                IntStream.range(0, 9)
                        .mapToObj(i -> mockUser())
                        .toList()
        );

        users.add(
                UserEntity.builder()
                        .name("최선진")
                        .loginId("lupin")
                        .loginPassword("uclQZA4bN0DpisuT5mnGV2b2Zw3RYJupH/QQUrpIxvM=")
                        .build()
        );

        userRepository.saveAll(users);

        return users;
    }

    private UserEntity mockUser() {
        return UserEntity.builder()
                .name(faker.name().fullName())
                .loginId(faker.name().firstName())
                .loginPassword("-") // 모킹으로 생성된 계정은 로그인 불가능
                .build();
    }

    private void mockSchedules(
            Instant startAt,
            List<UserEntity> users
    ) {
        Iterator<Instant> dateStream = Stream.iterate(startAt, i -> i.plus(Duration.ofHours(3))).iterator();

        List<ScheduleEntity> schedules = users.stream()
                .flatMap(user -> mockSchedules(dateStream, user, users).stream())
                .toList();

        scheduleRepository.saveAll(schedules);
    }

    private List<ScheduleEntity> mockSchedules(
            Iterator<Instant> stream,
            UserEntity user,
            List<UserEntity> users
    ) {
        return IntStream.range(0, 12)
                .mapToObj(i -> mockSchedule(stream, user, users))
                .toList();
    }

    private ScheduleEntity mockSchedule(
            Iterator<Instant> stream,
            UserEntity user,
            List<UserEntity> users
    ) {
        users = new ArrayList<>(users.stream().filter(o -> !o.equals(user)).toList());

        Collections.shuffle(users);

        ScheduleEntity schedule = ScheduleEntity.builder()
                .user(user)
                .name(faker.job().keySkills())
                .description(faker.lorem().paragraph())
                .startAt(stream.next())
                .endAt(stream.next())
                .build();

        schedule.setMembers(users.subList(0, 4)
                                    .stream()
                                    .map(o -> ScheduleMemberEntity
                                            .builder()
                                            .user(o)
                                            .schedule(schedule)
                                            .build()
                                    ).toList());

        return schedule;
    }
}
