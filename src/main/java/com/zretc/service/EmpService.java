package com.zretc.service;

import com.zretc.pojo.Emp;
import com.zretc.util.Result;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Transactional
public interface EmpService{
    // 基础CRUD（复用JPA默认方法）
    List<Emp> findAll();          // 查询所有员工（自动关联部门）
    Emp findById(Integer id);     // 根据ID查员工
    Emp save(Emp emp);            // 新增/修改员工
    Result deleteById(Integer id);  // 根据ID删员工
}


