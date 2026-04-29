package com.zretc.pojo;

import jakarta.persistence.*;

import java.util.Date;

@Entity
@Table(name = "emp")
public class Emp {

    @Id
    @Column(name = "id", nullable = false, unique = true)
    private Integer id;
    private String name;
    private String age;
    private String sex;
    private Date hiredate;
    private String phone;


    // 多对一关联：多个员工对应一个部门
    @ManyToOne(fetch = FetchType.EAGER) // 急加载：查询员工时自动联合查询部门信息
    @JoinColumn(name = "d_id") // 指定外键字段，与数据库emp表的d_id对应
    private Duty duty; // 直接封装关联的Dept实体（已有实体，无需新建）

    // 临时字段：仅用于接收前端传递的d_id，不映射数据库
    @Transient // 关键：标记该字段非数据库表字段，JPA忽略它
    private Integer d_id; // 对应前端传递的d_id（注意前端参数名尽量与该字段一致）

    public Emp() {
    }

    public Emp(Integer id, String name) {
        this.id = id;
        this.name = name;
    }

    public Emp(Integer id, String name, Integer d_id) {
        this.id = id;
        this.name = name;
        this.d_id = d_id;
    }

    public Emp(Integer id, String name, String age, String sex, Date hiredate, String phone, Duty duty, Integer d_id) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.sex = sex;
        this.hiredate = hiredate;
        this.phone = phone;
        this.duty = duty;
        this.d_id = d_id;
    }

    @Override
    public String toString() {
        return "Emp{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age='" + age + '\'' +
                ", sex='" + sex + '\'' +
                ", hiredate=" + hiredate +
                ", phone='" + phone + '\'' +
                ", duty=" + duty +
                ", d_id=" + d_id +
                '}';
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAge() {
        return age;
    }

    public void setAge(String age) {
        this.age = age;
    }

    public String getSex() {
        return sex;
    }

    public void setSex(String sex) {
        this.sex = sex;
    }

    public Date getHiredate() {
        return hiredate;
    }

    public void setHiredate(Date hiredate) {
        this.hiredate = hiredate;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Duty getDuty() {
        return duty;
    }

    public void setDuty(Duty duty) {
        this.duty = duty;
    }

    public Integer getD_id() {
        return d_id;
    }

    public void setD_id(Integer d_id) {
        this.d_id = d_id;
    }
}
