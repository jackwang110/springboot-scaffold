package com.yourcompany.project.service;

import com.baomidou.mybatisplus.core.metadata.IPage;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;
import com.yourcompany.project.dao.entity.BaseEntity;
import com.yourcompany.project.dao.mapper.BaseMapper;

import java.util.List;

public interface BaseService<T extends BaseEntity> {

    BaseMapper<T> getBaseMapper();

    default T getById(Long id) {
        if (id == null) {
            return null;
        }
        return getBaseMapper().selectById(id);
    }

    default List<T> list() {
        return getBaseMapper().selectList(null);
    }

    default IPage<T> page(int pageNum, int pageSize) {
        Page<T> page = new Page<>(pageNum, pageSize);
        return getBaseMapper().selectPage(page);
    }

    default boolean save(T entity) {
        if (entity == null) {
            return false;
        }
        return getBaseMapper().insert(entity) > 0;
    }

    default boolean update(T entity) {
        if (entity == null || entity.getId() == null) {
            return false;
        }
        return getBaseMapper().updateById(entity) > 0;
    }

    default boolean removeById(Long id) {
        if (id == null) {
            return false;
        }
        return getBaseMapper().deleteById(id) > 0;
    }

    default boolean saveBatch(List<T> entities) {
        if (entities == null || entities.isEmpty()) {
            return false;
        }
        for (T entity : entities) {
            getBaseMapper().insert(entity);
        }
        return true;
    }

    default boolean updateBatch(List<T> entities) {
        if (entities == null || entities.isEmpty()) {
            return false;
        }
        for (T entity : entities) {
            getBaseMapper().updateById(entity);
        }
        return true;
    }
}
