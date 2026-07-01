package com.example.demo.service.impl;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.User;
import com.example.demo.mapper.UserMapper;
import com.example.demo.service.UserService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.stereotype.Service;

import java.util.List;

@RefreshScope
@Service
public class UserServiceImpl implements UserService {

    private static final Logger log = LoggerFactory.getLogger(UserServiceImpl.class);

    @Value("${a:}")
    private String a;

    @Autowired
    private UserMapper userMapper;

    @Override
    public List<User> selectList() {
        log.info("Nacos test.yml 变量 a = {}", a);
        System.out.println("Nacos test.yml 变量 a = " + a );
        return userMapper.selectList();
    }

    @Override
    public User selectById(Long id) {
        return userMapper.selectById(id);
    }

    @Override
    public List<User> searchByCondition(String name, Integer state) {
        return userMapper.searchByCondition(name, state);
    }

    @Override
    public Page<User> selectPage(Page<User> page, String name, Integer state) {
        return userMapper.selectPage(page, name, state);
    }

    @Override
    public int insert(User user) {
        return userMapper.insert(user);
    }

    @Override
    public int updateById(User user) {
        return userMapper.updateById(user);
    }

    @Override
    public int deleteById(Long id) {
        return userMapper.deleteById(id);
    }
}
