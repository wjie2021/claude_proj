package com.sql.formatter.service;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class SqlFormatService {

    private static final int FIELDS_PER_LINE = 5;
    private static final int KEYWORD_WIDTH = 8;

    /**
     * 格式化SQL语句
     * 规则：
     * 1. 查询字段一行5个
     * 2. 关键字右对齐
     */
    public String format(String sql) {
        if (sql == null || sql.trim().isEmpty()) {
            return "";
        }

        // 清理SQL
        sql = sql.trim().replaceAll("\\s+", " ");

        StringBuilder result = new StringBuilder();
        String upperSql = sql.toUpperCase();

        // 解析SELECT部分
        int selectIdx = upperSql.indexOf("SELECT");
        int fromIdx = upperSql.indexOf("FROM");

        if (selectIdx >= 0 && fromIdx > selectIdx) {
            // 提取SELECT后的字段
            String fieldsStr = sql.substring(selectIdx + 6, fromIdx).trim();
            String[] fields = splitFields(fieldsStr);

            // 格式化SELECT关键字，右对齐
            result.append(padRight("SELECT", KEYWORD_WIDTH));
            result.append(" ");

            // 每行5个字段
            for (int i = 0; i < fields.length; i++) {
                result.append(fields[i].trim());
                if (i < fields.length - 1) {
                    result.append(", ");
                }
                // 每5个字段换行
                if ((i + 1) % FIELDS_PER_LINE == 0 && i < fields.length - 1) {
                    result.append("\n");
                    // 对齐到SELECT后面的位置
                    result.append(padRight("", KEYWORD_WIDTH));
                    result.append(" ");
                }
            }
            result.append("\n");

            // 处理FROM及后续部分
            String remaining = sql.substring(fromIdx).trim();
            result.append(formatRemaining(remaining));
        } else {
            // 非SELECT语句，简单格式化
            result.append(sql);
        }

        return result.toString();
    }

    /**
     * 格式化FROM之后的部分
     */
    private String formatRemaining(String sql) {
        StringBuilder result = new StringBuilder();
        String upperSql = sql.toUpperCase();

        // 关键字列表
        String[] keywords = {"FROM", "WHERE", "AND", "OR", "GROUP BY", "ORDER BY", "HAVING", "LIMIT", "JOIN", "LEFT JOIN", "RIGHT JOIN", "INNER JOIN"};

        // 分割SQL
        String currentKeyword = null;
        String remaining = sql;

        while (!remaining.isEmpty()) {
            remaining = remaining.trim();
            if (remaining.isEmpty()) break;

            upperSql = remaining.toUpperCase();
            int earliestIdx = Integer.MAX_VALUE;
            String foundKeyword = null;

            // 找到最早出现的关键字
            for (String keyword : keywords) {
                int idx = upperSql.indexOf(keyword);
                if (idx >= 0 && idx < earliestIdx) {
                    earliestIdx = idx;
                    foundKeyword = keyword;
                }
            }

            if (foundKeyword != null && earliestIdx < remaining.length()) {
                // 输出之前的内容
                if (earliestIdx > 0) {
                    String before = remaining.substring(0, earliestIdx).trim();
                    if (!before.isEmpty()) {
                        result.append(before);
                        result.append("\n");
                    }
                }

                // 输出关键字，右对齐
                result.append(padRight(foundKeyword, KEYWORD_WIDTH));
                result.append(" ");
                remaining = remaining.substring(earliestIdx + foundKeyword.length()).trim();
            } else {
                // 没有更多关键字
                result.append(remaining);
                break;
            }
        }

        return result.toString();
    }

    /**
     * 分割字段（处理逗号和括号）
     */
    private String[] splitFields(String fieldsStr) {
        List<String> fields = new ArrayList<>();
        StringBuilder current = new StringBuilder();
        int depth = 0;

        for (char c : fieldsStr.toCharArray()) {
            if (c == '(') depth++;
            if (c == ')') depth--;
            if (c == ',' && depth == 0) {
                fields.add(current.toString().trim());
                current = new StringBuilder();
            } else {
                current.append(c);
            }
        }
        if (current.length() > 0) {
            fields.add(current.toString().trim());
        }

        return fields.toArray(new String[0]);
    }

    /**
     * 右对齐填充
     */
    private String padRight(String text, int width) {
        if (text.length() >= width) {
            return text;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < width - text.length(); i++) {
            sb.append(" ");
        }
        sb.append(text);
        return sb.toString();
    }
}
