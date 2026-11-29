package com.example.definition.property;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "aws")
public record AwsProperties(
        String region,
        S3 s3,
        Credentials credentials
) {
    public record Credentials(String accessKey, String secretKey) {
    }

    public record S3( List<String> bucketNames) {
    }
}