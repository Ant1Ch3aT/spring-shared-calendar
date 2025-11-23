package kr.co.sharedcalendar.entity;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "schedule")
@Builder
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ScheduleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id", nullable = false)  // FK 이름
    private UserEntity user;

    @OneToMany(mappedBy = "schedule", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @Setter
    private List<ScheduleMemberEntity> members = new ArrayList<>();

    @Column(length = 50, nullable = false)
    @Setter
    private String name;

    @Column(length = 1000, nullable = false)
    @Setter
    private String description;

    @Column(nullable = false)
    @Setter
    private Instant startAt;

    @Column(nullable = false)
    @Setter
    private Instant endAt;

    @Column(nullable = false)
    @CreationTimestamp
    private Instant createdAt;

    @UpdateTimestamp
    @Column(nullable = false)
    private Instant updatedAt;

    @Column
    @Setter
    private Instant deletedAt;
}