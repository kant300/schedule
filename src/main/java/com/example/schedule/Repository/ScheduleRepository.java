package com.example.schedule.Repository;

import com.example.schedule.Entity.ScheduleEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ScheduleRepository extends
        JpaRepository<ScheduleEntity, Long> {

    //필요한 SQL 처리용 메소드를 작업
}
