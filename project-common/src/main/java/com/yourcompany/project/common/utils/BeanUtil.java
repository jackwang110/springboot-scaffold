package com.yourcompany.project.common.utils;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.collection.ListUtil;
import cn.hutool.core.util.StrUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Supplier;
import java.util.stream.Collectors;

public class BeanUtil extends cn.hutool.core.bean.BeanUtil {

    public static <T> T copyProperties(Object source, Class<T> targetClass) {
        if (source == null) {
            return null;
        }
        try {
            T target = targetClass.getDeclaredConstructor().newInstance();
            cn.hutool.core.bean.BeanUtil.copyProperties(source, target);
            return target;
        } catch (Exception e) {
            throw new RuntimeException("Failed to copy properties", e);
        }
    }

    public static <S, T> T copyProperties(Object source, Supplier<T> targetSupplier) {
        if (source == null) {
            return null;
        }
        T target = targetSupplier.get();
        cn.hutool.core.bean.BeanUtil.copyProperties(source, target);
        return target;
    }

    public static <S, T> List<T> copyList(List<S> sourceList, Class<T> targetClass) {
        if (CollUtil.isEmpty(sourceList)) {
            return new ArrayList<>();
        }
        return sourceList.stream()
                .map(source -> copyProperties(source, targetClass))
                .collect(Collectors.toList());
    }

    public static <S, T> List<T> copyList(List<S> sourceList, Supplier<T> targetSupplier) {
        if (CollUtil.isEmpty(sourceList)) {
            return new ArrayList<>();
        }
        return sourceList.stream()
                .map(source -> copyProperties(source, targetSupplier))
                .collect(Collectors.toList());
    }

    public static Map<String, Object> toMap(Object bean) {
        if (bean == null) {
            return null;
        }
        return cn.hutool.core.bean.BeanUtil.beanToMap(bean);
    }

    public static <T> T mapToBean(Map<String, Object> map, Class<T> beanClass) {
        if (map == null || map.isEmpty()) {
            return null;
        }
        try {
            T bean = beanClass.getDeclaredConstructor().newInstance();
            cn.hutool.core.bean.BeanUtil.fillBean(bean, new cn.hutool.core.convert.ConvertedMap<>(map, String.class, Object.class));
            return bean;
        } catch (Exception e) {
            throw new RuntimeException("Failed to convert map to bean", e);
        }
    }

    public static boolean isEmpty(Object bean) {
        return bean == null;
    }

    public static boolean isNotEmpty(Object bean) {
        return !isEmpty(bean);
    }

    public static <T> void setProperty(T bean, String propertyName, Object value) {
        if (bean == null || StrUtil.isBlank(propertyName)) {
            return;
        }
        try {
            cn.hutool.core.bean.BeanUtil.setFieldValue(bean, propertyName, value);
        } catch (Exception e) {
            throw new RuntimeException("Failed to set property: " + propertyName, e);
        }
    }

    public static <T> Object getProperty(T bean, String propertyName) {
        if (bean == null || StrUtil.isBlank(propertyName)) {
            return null;
        }
        return cn.hutool.core.bean.BeanUtil.getFieldValue(bean, propertyName);
    }

    public static <T> T toBean(Object source, T target) {
        if (source == null) {
            return null;
        }
        cn.hutool.core.bean.BeanUtil.copyProperties(source, target);
        return target;
    }
}
