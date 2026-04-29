package com.zretc.service.impl;

import com.zretc.dao.DutyRepository;
import com.zretc.dao.EmpRepository;
import com.zretc.pojo.Duty;
import com.zretc.pojo.Emp;
import com.zretc.service.DutyService;
import com.zretc.util.Code;
import com.zretc.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DutyServiceImpl implements DutyService {

    @Autowired
    private DutyRepository dutyRepository;
    @Autowired
    private EmpRepository empRepository;

    @Override
    public List<Duty> findAll() {
        return dutyRepository.findAll();
    }

    @Override
    public Duty findById(Integer d_id) {
        return dutyRepository.findById(d_id).orElse(null);
    }

    @Override
    public Duty save(Duty duty) {
        if (duty.getD_id() == null) {
            throw new RuntimeException("请指定职务ID");
        }

        return dutyRepository.save(duty);
    }

    @Override
    public Result deleteById(Integer d_id) {
        Result result;
        dutyRepository.findById(d_id).ifPresent(dutyRepository::delete);
        Optional<Duty> duty = dutyRepository.findById(d_id);
        if (!duty.isPresent()) {
            result = new Result(Code.DELETE_OK, duty);
        } else {
            result = new Result(Code.DELETE_ERR, duty);
        }
        return result;
    }
}
