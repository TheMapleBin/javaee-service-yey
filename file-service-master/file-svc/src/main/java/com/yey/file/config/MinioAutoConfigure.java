package com.yey.file.config;

import io.minio.BucketExistsArgs;
import io.minio.MakeBucketArgs;
import io.minio.MinioClient;
import jakarta.annotation.PostConstruct;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * @author yey
 * @since 2026-04-16
 */
@Configuration
public class MinioAutoConfigure {
    private static final Logger log = LoggerFactory.getLogger(MinioAutoConfigure.class);

    private final MinioProperties properties;

    public MinioAutoConfigure(MinioProperties properties) {
        this.properties = properties;
    }

    @Bean
    public MinioClient minioClient(MinioProperties properties) {
        return MinioClient.builder().endpoint(properties.getEndpoint()).credentials(properties.getAccessKey(), properties.getSecretKey()).build();
    }

    @PostConstruct
    public void initBucket() {
        try {
            MinioClient client = minioClient(properties);
            String bucketName = properties.getBucketName();
            boolean found = client.bucketExists(BucketExistsArgs.builder().bucket(bucketName).build());
            if (!found) {
                client.makeBucket(MakeBucketArgs.builder().bucket(bucketName).build());
                log.info("Bucket '{}' created successfully", bucketName);
            } else {
                log.info("Bucket '{}' already exists", bucketName);
            }
        } catch (Exception e) {
            log.error("Failed to initialize MinIO bucket", e);
        }
    }
}
