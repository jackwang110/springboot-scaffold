package com.yourcompany.project.dao.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yourcompany.project.dao.entity.BaseEntity;

import java.util.List;

public interface BaseMapper<T extends BaseEntity> extends com.baomidou.mybatisplus.core.mapper.BaseMapper<T> {

    default IPage<T> selectPage(Page<T> page) {
        return selectPage(page, null);
    }

    IPage<T> selectPage(Page<T> page, T entity);

    default T selectById(Long id) {
        return selectById(id);
    }

    default List<T> selectList() {
        return selectList(null);
    }

    default int insert(T entity) {
        return insert(entity);
    }

    default int updateById(T entity) {
        return updateById(entity);
    }

    default int deleteById(Long id) {
        return deleteById(id);
    }
}
