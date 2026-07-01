package com.example.demo.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.example.demo.entity.User;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface UserMapper extends BaseMapper<User> {

    /**
     * 按 ID 查询（XML）
     */
    User selectById(@Param("id") Long id);

    /**
     * 查询全部（XML）
     */
    List<User> selectList();

    /**
     * 条件搜索（XML）
     */
    List<User> searchByCondition(@Param("name") String name,
                                 @Param("state") Integer state);

    /**
     * 分页 + 条件查询（XML）
     */
    Page<User> selectPage(Page<User> page,
                          @Param("name") String name,
                          @Param("state") Integer state);

    /**
     * 新增（XML）
     */
    int insert(User user);

    /**
     * 按 ID 更新（XML，只更新非空字段）
     */
    int updateById(User user);

    /**
     * 按 ID 删除（XML）
     */
    int deleteById(@Param("id") Long id);
}
