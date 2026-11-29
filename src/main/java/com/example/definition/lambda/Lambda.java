package com.example.definition.lambda;

import com.example.definition.model.FormPayload;
import com.example.definition.property.AwsProperties;
import com.example.definition.service.FormService;
import com.example.definition.service.HistoryService;
import com.example.definition.service.ScheduleService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Supplier;

@Configuration(proxyBeanMethods = false)
@AllArgsConstructor
@Slf4j
public class Lambda {

    private final FormService formService;

    private final S3Client s3Client;

    private final AwsProperties awsProperties;

    private final HistoryService historyService;

    private final ScheduleService scheduleService;

    @Bean
    Supplier<String> test1() {
        return ()->"test1";
    }

    @Bean
    Supplier<String> test2() {
        return ()->"test2";
    }

//    @Bean
//    Consumer<FormPayload> upsertForms() {
//        return formPayload -> {
//            var formDTOS = formService.buildFormDTOs(formPayload);
//            formService.insertOrUpdateForms(formDTOS);
//        };
//    }
//
//    @Bean
//    Consumer<?> notification() {
//        return _ -> awsProperties.s3().bucketNames().forEach(bucketName -> {
//            ListObjectsV2Request request = ListObjectsV2Request.builder()
//                    .bucket(bucketName)
//                    // .prefix("2026") // 可选：指定前缀筛选，比如只找某个时间戳开头的目录
//                    .build();
//
//            try {
//                ListObjectsV2Response response = s3Client.listObjectsV2(request);
//                // 遍历获取每个文件的元数据信息
//                var contents = response.contents();
//
//                String batchId = null;
//                for (int i = contents.size() - 2; i >= 0; i--) {
//                    var current = contents.get(i).key();
//                    var currentPrefix = current.substring(0, current.indexOf("/"));
//                    var next = contents.get(i + 1).key();
//                    var nextPrefix = next.substring(0, next.indexOf("/"));
//                    if (currentPrefix.equals(nextPrefix)) {
//                        batchId = currentPrefix;
//                        break;
//                    }
//                }
//                if (batchId != null) {
//
//                    // 1. 定义与字符串匹配的格式化器
//                    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss");
//
//                    // 2. 将字符串解析为 LocalDateTime
//                    LocalDateTime updateTime = LocalDateTime.parse(batchId, formatter);
//
//                    String service = bucketName.substring(0, bucketName.lastIndexOf("-store"));
//                    if (!historyService.hasUpdateHistory(updateTime, service)) {
//                        var formPayload = formService.downloadAndExtract(batchId, bucketName);
//                        var formDTOS = formService.buildFormDTOs(formPayload);
//                        scheduleService.insertOrUpdateFormsScheduled(formDTOS, updateTime, service);
//                    }
//
//                    Thread.startVirtualThread(() -> {
//                        List<String> keys = contents.stream().map(S3Object::key).toList();
//                        batchDeleteFiles(keys, bucketName);
//                    });
//                }
//            } catch (NoSuchBucketException e) {
//                log.info("No such bucket {}", bucketName);
//            }
//
//        });
//    }
//
//    private void batchDeleteFiles(List<String> s3Keys, String bucketName) {
//        // 1. 将需要删除的文件 Key 转换成 ObjectIdentifier 列表
//        List<ObjectIdentifier> objectsToDelete = s3Keys.stream()
//                .map(key -> ObjectIdentifier.builder().key(key).build())
//                .toList();
//
//        // 2. 构建批量删除请求
//        DeleteObjectsRequest deleteRequest = DeleteObjectsRequest.builder()
//                .bucket(bucketName)
//                .delete(Delete.builder().objects(objectsToDelete).build())
//                .build();
//
//        // 3. 执行批量删除
//        s3Client.deleteObjects(deleteRequest);
//    }

}
