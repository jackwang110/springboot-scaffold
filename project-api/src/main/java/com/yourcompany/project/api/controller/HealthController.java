package com.yourcompany.project.api.controller;

import com.yourcompany.project.common.result.Result;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.Data;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.RuntimeMXBean;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@Tag(name = "System", description = "System information and health check")
@RestController
@RequestMapping("/api")
public class HealthController {

    @Operation(summary = "Health check")
    @GetMapping("/health")
    public Result<Map<String, Object>> health() {
        Map<String, Object> healthInfo = new HashMap<>();
        healthInfo.put("status", "UP");
        healthInfo.put("timestamp", LocalDateTime.now());
        return Result.success(healthInfo);
    }

    @Operation(summary = "Get system information")
    @GetMapping("/info")
    public Result<SystemInfo> getSystemInfo() {
        SystemInfo info = new SystemInfo();
        RuntimeMXBean runtimeBean = ManagementFactory.getRuntimeMXBean();
        MemoryMXBean memoryBean = ManagementFactory.getMemoryMXBean();

        info.setHostname(runtimeBean.getHostName());
        info.setUptime(runtimeBean.getUptime());
        info.setJavaVersion(runtimeBean.getVmVendor() + " " + runtimeBean.getSpecVersion());
        info.setStartTime(runtimeBean.getStartTime());

        info.setTotalMemory(memoryBean.getHeapMemoryUsage().getInit() / 1024 / 1024);
        info.setUsedMemory(memoryBean.getHeapMemoryUsage().getUsed() / 1024 / 1024);
        info.setMaxMemory(memoryBean.getHeapMemoryUsage().getMax() / 1024 / 1024);

        return Result.success(info);
    }

    @Data
    public static class SystemInfo {
        private String hostname;
        private Long uptime;
        private String javaVersion;
        private Long startTime;
        private Long totalMemory;
        private Long usedMemory;
        private Long maxMemory;
    }
}
