package com.zretc.pojo;


import jakarta.persistence.*;

@Entity
public class Duty {

    @Id
    @Column(name = "d_id", nullable = false, unique = true)
    private Integer d_id;
    private String d_type;
    private String department;
    private Integer wage;//工资

    public Duty() {
    }

    public Duty(String d_type, Integer d_id) {
        this.d_id = d_id;
        this.d_type = d_type;
    }

    public Duty(Integer d_id, String d_type, String department, Integer wage) {
        this.d_id = d_id;
        this.d_type = d_type;
        this.department = department;
        this.wage = wage;
    }

    @Override
    public String toString() {
        return "Duty{" +
                "d_id=" + d_id +
                ", d_type='" + d_type + '\'' +
                ", department='" + department + '\'' +
                ", wage=" + wage +
                '}';
    }

    public Integer getD_id() {
        return d_id;
    }

    public void setD_id(Integer d_id) {
        this.d_id = d_id;
    }

    public String getD_type() {
        return d_type;
    }

    public void setD_type(String d_type) {
        this.d_type = d_type;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Integer getWage() {
        return wage;
    }

    public void setWage(Integer wage) {
        this.wage = wage;
    }
}
