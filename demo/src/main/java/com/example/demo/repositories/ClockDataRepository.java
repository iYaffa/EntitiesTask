package com.example.demo.repositories;

import java.util.List;

import org.springframework.data.repository.CrudRepository;

import com.example.demo.entites.ClockData;

public interface ClockDataRepository extends CrudRepository<ClockData, Long> {
    List<ClockData> findByEmployeeId(long employee_id);

    List<ClockData> findByPosted(boolean isPosted);

    // List<ClockData> findByPostedLimitedTo(boolean isPosted, int limit);

}
