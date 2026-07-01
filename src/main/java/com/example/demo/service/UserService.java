package com.example.demo.service;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.User;

import java.util.List;

public interface UserService {

    User selectById(Long id);

    List<User> selectList();

    List<User> searchByCondition(String name, Integer state);

    Page<User> selectPage(Page<User> page, String name, Integer state);

    int insert(User user);

    int updateById(User user);

    int deleteById(Long id);
}
