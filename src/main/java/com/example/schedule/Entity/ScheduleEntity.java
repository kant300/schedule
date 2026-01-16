package com.example.schedule.Entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name="schedule")
@Setter @Getter
@AllArgsConstructor @NoArgsConstructor
@ToString @Builder
public class ScheduleEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    //변수id와 테이블 컬럼id와 연계
    //빈값은 불가능
    @Column(name="id", nullable = false)
    private Long id;
    //변수 title와 컬럼title 연계, 저장할수 있는 최대 길이는 50
    @Column(name="title", length=50)
    private String title;
    @Column(name="description") //길이가 255자
    private String description;
    //변수startTime와 컬럼startTime 연계
    private LocalDate startTime;
    private LocalDate endTime;
    private String location;
}
//변수를 선언하고 바로 DTO에 복사