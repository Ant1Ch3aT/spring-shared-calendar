package kr.co.sharedcalendar.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Instant;

@Entity
@Table(
        name = "schedule_member",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uq_schedule_member_user_schedule",
                        columnNames = {"user_id", "schedule_id"}
                )
        }
)
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleMemberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)  // FK 이름
    private UserEntity user;

    @ManyToOne(optional = false)
    @JoinColumn(name = "schedule_id", nullable = false)  // FK 이름
    private ScheduleEntity schedule;

    @Column(nullable = false)
    @CreationTimestamp
    private Instant createdAt;
}
