package com.zretc.dao;

import com.zretc.pojo.Duty;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface DutyRepository extends JpaRepository<Duty, Integer> {
    // JPA默认提供findById(Integer id)，用于通过d_id查询Duty
}
