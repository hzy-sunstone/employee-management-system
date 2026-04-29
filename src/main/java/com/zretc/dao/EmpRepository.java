package com.zretc.dao;

import com.zretc.pojo.Emp;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

// JPA的Repository层，继承JpaRepository<实体类, 主键类型>
@Repository
public interface EmpRepository extends JpaRepository<Emp, Integer> {
    // 无需写基础CRUD方法，JPA已默认提供：
    // findAll() → 查询所有Emp（自动关联Duty）
    // findById(Integer id) → 根据ID查Emp
    // save(Emp emp) → 新增/修改Emp
    // deleteById(Integer id) → 根据ID删除Emp
}