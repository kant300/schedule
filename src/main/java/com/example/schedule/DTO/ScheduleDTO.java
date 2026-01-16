package com.example.schedule.DTO;

import lombok.*;

import java.time.LocalDate;

@Setter @Getter
@AllArgsConstructor @NoArgsConstructor
@ToString @Builder
public class ScheduleDTO {
    private Long id;
    private String title;
    private String description;
    private LocalDate startTime;
    private LocalDate endTime;
    private String location;
}
