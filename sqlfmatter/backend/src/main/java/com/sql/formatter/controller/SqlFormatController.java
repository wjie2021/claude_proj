package com.sql.formatter.controller;

import com.sql.formatter.service.SqlFormatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/sql")
@CrossOrigin(origins = "*")
public class SqlFormatController {

    @Autowired
    private SqlFormatService sqlFormatService;

    /**
     * 格式化SQL接口
     */
    @PostMapping("/format")
    public Map<String, Object> formatSql(@RequestBody Map<String, String> request) {
        Map<String, Object> response = new HashMap<>();
        String sql = request.get("sql");

        if (sql == null || sql.trim().isEmpty()) {
            response.put("success", false);
            response.put("message", "SQL语句不能为空");
            return response;
        }

        try {
            String formatted = sqlFormatService.format(sql);
            response.put("success", true);
            response.put("data", formatted);
        } catch (Exception e) {
            response.put("success", false);
            response.put("message", "格式化失败: " + e.getMessage());
        }

        return response;
    }
}
