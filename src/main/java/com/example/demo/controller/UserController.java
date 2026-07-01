package com.example.demo.controller;

import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserService userService;

    // ==================== 新增 ====================

    @PostMapping("/add")
    public String add(@RequestBody User user) {
        int rows = userService.insert(user);
        return rows > 0 ? "新增成功" : "新增失败";
    }

    // ==================== 删除 ====================

    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        int rows = userService.deleteById(id);
        return rows > 0 ? "删除成功" : "删除失败";
    }

    // ==================== 修改 ====================

    @PutMapping
    public String update(@RequestBody User user) {
        int rows = userService.updateById(user);
        return rows > 0 ? "修改成功" : "修改失败";
    }

    // ==================== 查询 ====================

    @GetMapping("/{id}")
    public User getById(@PathVariable Long id) {
        return userService.selectById(id);
    }

    @GetMapping("/list")
    public List<User> list() {
        return userService.selectList();
    }

    @GetMapping("/page")
    public Page<User> page(@RequestParam(defaultValue = "1") long current,
                           @RequestParam(defaultValue = "10") long size,
                           @RequestParam(required = false) String name,
                           @RequestParam(required = false) Integer state) {
        return userService.selectPage(new Page<>(current, size), name, state);
    }

    @GetMapping("/search")
    public List<User> search(@RequestParam(required = false) String name,
                             @RequestParam(required = false) Integer state) {
        return userService.searchByCondition(name, state);
    }
}
