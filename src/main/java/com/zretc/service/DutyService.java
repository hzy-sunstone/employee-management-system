package com.zretc.service;

import com.zretc.pojo.Duty;
import com.zretc.util.Result;

import java.util.List;

public interface DutyService {
    List<Duty> findAll();          // 查询所有员工（自动关联部门）
    Duty findById(Integer d_id);     // 根据ID查员工
    Duty save(Duty duty);            // 新增/修改员工
    Result deleteById(Integer d_id);  // 根据ID删员工
}
