package com.zretc.dao;


import com.zretc.pojo.Password;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LoginReposity extends JpaRepository<Password,String> {
    boolean existsByPassword(String password) ;
}
