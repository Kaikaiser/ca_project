package com.tongji.storage.api.dto;

import java.util.Map;

/**
 * 预签名直传响应。
 */
public record StoragePresignResponse(
        String objectKey,    // 对象存储键
        String putUrl,       // 预签名PUT URL
        Map<String, String> headers, // 请求头（如Content-Type）
        int expiresIn        // URL有效期（秒）
) {}