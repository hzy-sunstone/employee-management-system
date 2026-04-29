package com.zretc.service.impl;


import com.zretc.dao.DutyRepository;
import com.zretc.dao.EmpRepository;
import com.zretc.pojo.Duty;
import com.zretc.pojo.Emp;
import com.zretc.service.EmpService;
import com.zretc.util.Code;
import com.zretc.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service//创建service层的对象
public class EmpServiceImpl implements EmpService {

    //访问dao层
    @Autowired//依赖注入
    private EmpRepository empRepository;
    @Autowired
    private DutyRepository dutyRepository;


    @Override
    public List<Emp> findAll() {
        return empRepository.findAll();
    }

    @Override
    public Emp findById(Integer id) {
        return empRepository.findById(id).orElse(null);
    }

    @Override
    public Emp save(Emp emp) {
        if (emp.getId() == null) {
            throw new RuntimeException("请指定员工ID");
        }

        Integer d_id = emp.getD_id();
        if (d_id != null) {
            // 2. 通过dId查询持久化的Duty对象（JPA要求关联对象必须是持久化状态）
            Optional<Duty> dutyOptional = dutyRepository.findById(d_id);
            if (dutyOptional.isPresent()) {
                Duty duty = dutyOptional.get();
                // 3. 将查询到的Duty设置到Emp的duty字段中
                emp.setDuty(duty);
            } else {
                throw new RuntimeException("对应的部门不存在（d_id=" + d_id + "）");
            }
        }
        return empRepository.save(emp);
    }

    @Override
    public Result deleteById(Integer id) {
        Result result;
        empRepository.findById(id).ifPresent(empRepository::delete);
        Optional<Emp> emp = empRepository.findById(id);
        if (!emp.isPresent()) {
            result = new Result(Code.DELETE_OK, emp);
        } else {
            result = new Result(Code.DELETE_ERR, emp);
        }
        return result;
    }
}