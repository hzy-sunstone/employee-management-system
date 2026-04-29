package com.zretc.controller;

import com.zretc.pojo.Duty;
import com.zretc.pojo.Emp;
import com.zretc.service.DutyService;
import com.zretc.service.EmpService;
import com.zretc.util.Code;
import com.zretc.util.Result;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController//实例化对象
@RequestMapping("/primarykey")
public class PrimaryController {

    //访问Service层
    @Autowired
    private EmpService empService;
    @Autowired
    private DutyService dutyService;

    @RequestMapping("/findAllEmp")
    @GetMapping
    public Result findAllEmp() {
        List<Emp> empList = empService.findAll();
        for (Emp emp : empList) {
            System.out.println(emp); // 会打印员工+关联的部门信息
        }
        //状态码
        Integer code = empList != null ? Code.GET_OK : Code.GET_ERR;

        String msg = empList != null ? "查询成功" : "数据查询失败，请重试！";
        return new Result(code, empList, msg);
    }

    @RequestMapping("/findByIdEmp/{id}")
    @GetMapping
    public Result findByIdEmp(@PathVariable Integer id) {
        Emp emp = empService.findById(id);
        //状态码
        Integer code = emp != null ? Code.GET_OK : Code.GET_ERR;
        String msg = emp != null ? "查询成功" : "数据查询失败，请重试！";
        return new Result(code, emp, msg);
    }

    @PostMapping
    @RequestMapping("/saveEmp")
    public Result saveEmp(@RequestBody Emp emp) {
        Emp rows= empService.save(emp);
        return new Result(rows!=null ? Code.SAVE_OK : Code.SAVE_ERR,rows);
    }

    @DeleteMapping("/DeleteEmp/{id}")
    public Result deleteEmp(@PathVariable Integer id) {//@PathVariable路径参数
        Result rows=empService.deleteById(id);
        return new Result(rows.getCode(),rows);
    }



    @RequestMapping("/findAllDuty")
    @GetMapping
    public Result findAllDuty() {
        List<Duty> dutyList = dutyService.findAll();
        for (Duty duty : dutyList) {
            System.out.println(duty);
        }
        //状态码
        Integer code = dutyList != null ? Code.GET_OK : Code.GET_ERR;
        String msg = dutyList != null ? "查询成功" : "数据查询失败，请重试！";
        return new Result(code, dutyList, msg);
    }

    @RequestMapping("/findByIdDuty/{id}")
    @GetMapping
    public Result findByIdDuty(@PathVariable Integer id) {
        Duty duty = dutyService.findById(id);
        //状态码
        Integer code = duty != null ? Code.GET_OK : Code.GET_ERR;
        String msg = duty != null ? "查询成功" : "数据查询失败，请重试！";
        return new Result(code, duty, msg);
    }

    @PostMapping
    @RequestMapping("/saveDuty")
    public Result saveDuty(@RequestBody Duty duty) {
        Duty rows= dutyService.save(duty);
        return new Result(rows!=null ? Code.SAVE_OK : Code.SAVE_ERR,rows);
    }

    @DeleteMapping("/DeleteDuty/{id}")
    public Result deleteDuty(@PathVariable Integer id) {//@PathVariable路径参数
        Result rows=dutyService.deleteById(id);
        return new Result(rows.getCode(),rows);
    }



}
