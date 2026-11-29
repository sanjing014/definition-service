package com.example.definition.service;

import com.example.definition.model.FormDTO;
import com.example.definition.model.FormPayload;
import com.example.definition.util.HashUtil;
import org.springframework.beans.factory.annotation.Qualifier;
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
//import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;
//import org.springframework.transaction.annotation.Transactional;
import software.amazon.awssdk.core.ResponseBytes;
import software.amazon.awssdk.core.sync.ResponseTransformer;
import software.amazon.awssdk.services.s3.S3Client;
import software.amazon.awssdk.services.s3.model.GetObjectRequest;
import software.amazon.awssdk.services.s3.model.GetObjectResponse;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.node.ArrayNode;
import tools.jackson.databind.node.ObjectNode;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.sql.Types;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.StructuredTaskScope;
import java.util.stream.Collectors;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

@Service
public class FormService {

//    private final ObjectMapper objectMapper;
//
//    private final S3Client s3Client;
//
//    private final ObjectMapper yamlMapper;
//
//    private final NamedParameterJdbcTemplate namedJdbcTemplate;
//
//    public FormService(
//            ObjectMapper objectMapper
//            , S3Client s3Client
//            , @Qualifier("yamlMapper") ObjectMapper yamlMapper
//            , NamedParameterJdbcTemplate namedJdbcTemplate
//    ) {
//        this.objectMapper = objectMapper;
//        this.s3Client = s3Client;
//        this.yamlMapper = yamlMapper;
//        this.namedJdbcTemplate = namedJdbcTemplate;
//    }
//
//
//
//    @Transactional
//    public void insertOrUpdateForms(List<FormDTO> formDTOs) {
//        if (formDTOs == null || formDTOs.isEmpty()) {
//            return;
//        }
//
//        int formDTOsSize = formDTOs.size();
//
//        String[] names = new String[formDTOsSize];
//        String[] hashes = new String[formDTOsSize];
//        String[] metas = new String[formDTOsSize];
//        int totalViewEstimate = 0;
//        for (int i = 0; i < formDTOsSize; i++) {
//            FormDTO formDTO = formDTOs.get(i);
//            names[i] = formDTO.name();
//            hashes[i] = formDTO.hash();
//            metas[i] = formDTO.definition();
//            totalViewEstimate += formDTO.viewDTOs().size();
//        }
//
//        String deleteFormSql = "DELETE FROM form WHERE name != ALL(:names)";
//        namedJdbcTemplate.update(deleteFormSql, Map.of("names", names));
//
//        String batchFormSql = """
//                WITH raw_data AS (
//                    SELECT
//                        unnest(:names::text[]) AS name,
//                        unnest(:hashes::text[]) AS hash,
//                        unnest(:metas::jsonb[]) AS meta
//                ),
//                inserted AS (
//                    INSERT INTO form (name, hash, meta)
//                    SELECT name, hash, meta FROM raw_data
//                    ON CONFLICT (name)
//                    DO UPDATE SET hash = EXCLUDED.hash, meta = EXCLUDED.meta
//                    WHERE form.hash != EXCLUDED.hash
//                    RETURNING id, name
//                )
//                SELECT id, name FROM inserted
//                UNION ALL
//                SELECT f.id, f.name FROM form f
//                JOIN raw_data rd ON f.name = rd.name
//                WHERE NOT EXISTS (SELECT 1 FROM inserted i WHERE i.name = f.name);
//                """;
//        MapSqlParameterSource params = new MapSqlParameterSource();
//        params.addValue("names", names, Types.ARRAY);
//        params.addValue("hashes", hashes, Types.ARRAY);
//        params.addValue("metas", metas, Types.ARRAY);
//
//        Map<String, Integer> nameToIdMap = namedJdbcTemplate.query(
//                batchFormSql,
//                params,
//                rs -> {
//                    Map<String, Integer> map = new HashMap<>();
//                    while (rs.next()) {
//                        map.put(rs.getString("name"), rs.getInt("id"));
//                    }
//                    return map;
//                }
//        );
//
//        String deleteViewSql = "DELETE FROM view WHERE form_id = :formId AND name != ALL(:names)";
//        @SuppressWarnings("unchecked")
//        Map<String, Object>[] deleteViewParams = new Map[formDTOsSize];
//
//        String viewSql = """
//                INSERT INTO view (form_id, name, hash, meta, idx)
//                VALUES (:formId, :name, :hash, :meta::jsonb, :idx)
//                ON CONFLICT (form_id, name)
//                DO UPDATE SET hash = EXCLUDED.hash, meta = EXCLUDED.meta, idx = EXCLUDED.idx
//                WHERE view.hash != EXCLUDED.hash OR view.idx != EXCLUDED.idx;
//                """;
//        @SuppressWarnings("unchecked")
//        Map<String, Object>[] viewBatchParams = new Map[totalViewEstimate];
//        int viewBatchIdx = 0;
//
//        for (int i = 0; i < formDTOsSize; i++) {
//            var form = formDTOs.get(i);
//            Integer formId = nameToIdMap.get(form.name());
//            if (formId == null) {
//                throw new IllegalStateException("cannot obtain form_id, name: " + form.name());
//            }
//
//            var viewDTOs = form.viewDTOs();
//            int viewDTOsSize = viewDTOs.size();
//            String[] viewNames = new String[viewDTOsSize];
//
//            for (int idx = 0; idx < viewDTOsSize; idx++) {
//                var v = viewDTOs.get(idx);
//                viewNames[idx] = v.id();
//                viewBatchParams[viewBatchIdx++] = Map.of(
//                        "formId", formId,
//                        "name", v.id(),
//                        "hash", v.hash(),
//                        "meta", v.json(),
//                        "idx", idx
//                );
//            }
//            deleteViewParams[i] = Map.of("formId", formId, "names", viewNames);
//        }
//
//        namedJdbcTemplate.batchUpdate(deleteViewSql, deleteViewParams);
//        namedJdbcTemplate.batchUpdate(viewSql, viewBatchParams);
//
//
//    }
//
//    public List<FormDTO> buildFormDTOs(FormPayload formPayload) {
//        var sections = handleSections(formPayload.sections());
//        return handleView(sections, formPayload.forms());
//    }
//
//
//    private Map<String, JsonNode> handleSections(List<JsonNode> sections) {
//        return sections.stream()
//                .filter(section -> section.has("questions"))
//                .map(section -> section.path("questions"))
//                .flatMap(question -> question.properties().stream())
//                .collect(Collectors.toMap(
//                        Map.Entry::getKey,
//                        Map.Entry::getValue,
//                        (existing, _) -> existing
//                ));
//
//    }
//
//    private List<FormDTO> handleView(Map<String, JsonNode> sections, List<JsonNode> forms) {
//        List<FormDTO> list = new ArrayList<>();
//        forms.forEach(form -> {
//            ArrayNode views = form.path("view").asArray();
//            String definition = objectMapper.writeValueAsString(objectMapper.createObjectNode().put("name", form.path("name").asString()));
//            var formDTO = new FormDTO(
//                    form.path("id").asString(),
//                    definition,
//                    HashUtil.generateDataHash(definition),
//                    new ArrayList<>(views.size())
//            );
//
//            views.forEach(view -> {
//                ArrayNode items = view.path("items").asArray();
//                for (int i = 0; i < items.size(); i++) {
//                    var item = items.path(i).asString();
//                    var newItem = objectMapper.convertValue(sections.get(item), ObjectNode.class);
//                    newItem.put("id", item);
//                    items.set(i, newItem);
//                }
//                String json = view.toString();
//                formDTO.viewDTOs().add(new FormDTO.ViewDTO(view.path("id").asString(), HashUtil.generateDataHash(json), json));
//            });
//
//            list.add(formDTO);
//        });
//        return list;
//    }
//
//    @SuppressWarnings("preview")
//    public FormPayload downloadAndExtract(String batchId, String bucketName) {
//        // 假设服务A上传时的路径规则是：batchId + "/form.zip" 和 batchId + "/section.zip"
//        String formZipKey = batchId + "/form.zip";
//        String sectionZipKey = batchId + "/section.zip";
//
//        try (var scope = StructuredTaskScope.open(StructuredTaskScope.Joiner.allSuccessfulOrThrow())) {
//
//            // 1. 在 scope 中 fork（派生）并发子任务（默认会自动使用虚拟线程）
//            StructuredTaskScope.Subtask<List<JsonNode>> sectionTask = scope.fork(() -> processZipFromS3(sectionZipKey, bucketName));
//            StructuredTaskScope.Subtask<List<JsonNode>> formTask = scope.fork(() -> processZipFromS3(formZipKey, bucketName));
//
//            // 2. 阻塞等待所有子任务完成（或其中一个失败）
//            scope.join();
//
//            // 3. 获取结果并组装（此时所有子任务必然都已经成功返回）
//            return new FormPayload(sectionTask.get(), formTask.get());
//        } catch (InterruptedException e) {
//            throw new RuntimeException("构建 FormPayload 失败", e);
//        }
//    }
//
//    private List<JsonNode> processZipFromS3(String s3Key, String bucketName) throws IOException {
//        // 1. 从 S3/RustFS 获取对象的输入流
//        ResponseBytes<GetObjectResponse> objectBytes = s3Client.getObject(
//                GetObjectRequest.builder()
//                        .bucket(bucketName)
//                        .key(s3Key)
//                        .build(),
//                ResponseTransformer.toBytes()
//        );
//
//        byte[] zipData = objectBytes.asByteArray();
//
//        List<JsonNode> list = new ArrayList<>();
//
//        // 2. 在内存中通过 ZipInputStream 进行解压和 YAML 解析
//        try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipData))) {
//            ZipEntry entry;
//            while ((entry = zis.getNextEntry()) != null) {
//                if (!entry.isDirectory()) {
//                    // 读取当前 YAML 文件的内容
//                    byte[] fileContentBytes = zis.readAllBytes();
//                    String yamlContent = new String(fileContentBytes, StandardCharsets.UTF_8);
//                    list.add(yamlMapper.readValue(yamlContent, JsonNode.class));
//                }
//                zis.closeEntry();
//            }
//        }
//        return list;
//    }
}
