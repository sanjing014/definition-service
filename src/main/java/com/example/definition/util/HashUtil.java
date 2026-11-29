package com.example.definition.util;

import com.google.common.hash.Hashing;

import java.nio.charset.StandardCharsets;

public class HashUtil {

    /**
     * 生成 128 位的 Murmur3 Hash（返回 32 位 Hex 字符串）
     */
    public static String generateDataHash(String content) {
        return Hashing.murmur3_128()
                .hashString(content, StandardCharsets.UTF_8)
                .toString();
    }
}