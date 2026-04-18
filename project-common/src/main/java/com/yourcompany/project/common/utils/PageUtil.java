package com.yourcompany.project.common.utils;

import cn.hutool.core.collection.CollUtil;
import cn.hutool.core.util.PageUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class PageUtil extends cn.hutool.core.bean.BeanUtil {

    public static int getPageNumber(Integer pageNum, Integer defaultPageNum) {
        if (pageNum == null || pageNum < 1) {
            return defaultPageNum != null ? defaultPageNum : 1;
        }
        return pageNum;
    }

    public static int getPageSize(Integer pageSize, Integer defaultPageSize, int maxPageSize) {
        if (pageSize == null || pageSize < 1) {
            return defaultPageSize != null ? defaultPageSize : 10;
        }
        if (pageSize > maxPageSize) {
            return maxPageSize;
        }
        return pageSize;
    }

    public static int calculateOffset(Integer pageNum, Integer pageSize) {
        int pageNumber = getPageNumber(pageNum, 1);
        int pageSizeValue = getPageSize(pageSize, 10, 100);
        return (pageNumber - 1) * pageSizeValue;
    }

    public static int calculateTotalPages(long total, int pageSize) {
        if (total <= 0 || pageSize <= 0) {
            return 0;
        }
        return (int) ((total + pageSize - 1) / pageSize);
    }

    public static <T> List<T> getPageData(List<T> list, int pageNum, int pageSize) {
        if (CollUtil.isEmpty(list)) {
            return new ArrayList<>();
        }
        int total = list.size();
        int start = (pageNum - 1) * pageSize;
        if (start >= total) {
            return new ArrayList<>();
        }
        int end = Math.min(start + pageSize, total);
        return list.subList(start, end);
    }

    public static <T> PageResult<T> createPageResult(List<T> list, int pageNum, int pageSize) {
        long total = CollUtil.isEmpty(list) ? 0 : list.size();
        List<T> pageData = getPageData(list, pageNum, pageSize);
        int totalPages = calculateTotalPages(total, pageSize);
        return new PageResult<>(pageData, total, pageNum, pageSize, totalPages);
    }

    public static class PageResult<T> {
        private List<T> records;
        private long total;
        private int pageNum;
        private int pageSize;
        private int totalPages;
        private boolean hasNext;
        private boolean hasPrevious;

        public PageResult() {
        }

        public PageResult(List<T> records, long total, int pageNum, int pageSize, int totalPages) {
            this.records = records;
            this.total = total;
            this.pageNum = pageNum;
            this.pageSize = pageSize;
            this.totalPages = totalPages;
            this.hasNext = pageNum < totalPages;
            this.hasPrevious = pageNum > 1;
        }

        public List<T> getRecords() {
            return records;
        }

        public void setRecords(List<T> records) {
            this.records = records;
        }

        public long getTotal() {
            return total;
        }

        public void setTotal(long total) {
            this.total = total;
        }

        public int getPageNum() {
            return pageNum;
        }

        public void setPageNum(int pageNum) {
            this.pageNum = pageNum;
        }

        public int getPageSize() {
            return pageSize;
        }

        public void setPageSize(int pageSize) {
            this.pageSize = pageSize;
        }

        public int getTotalPages() {
            return totalPages;
        }

        public void setTotalPages(int totalPages) {
            this.totalPages = totalPages;
        }

        public boolean isHasNext() {
            return hasNext;
        }

        public void setHasNext(boolean hasNext) {
            this.hasNext = hasNext;
        }

        public boolean isHasPrevious() {
            return hasPrevious;
        }

        public void setHasPrevious(boolean hasPrevious) {
            this.hasPrevious = hasPrevious;
        }
    }
}
