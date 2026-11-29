package com.example.definition.service;

import lombok.AllArgsConstructor;
//import org.springframework.dao.IncorrectResultSizeDataAccessException;
//import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
//import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Service;

import java.sql.Types;
import java.time.LocalDateTime;

@AllArgsConstructor
@Service
public class HistoryService {

//    private final NamedParameterJdbcTemplate namedJdbcTemplate;
//
//    public void saveRecord(LocalDateTime updateTime, String service) {
//        String sql = """
//                INSERT INTO update_history (update_time, service) VALUES (:updateTime, :service)
//                """;
//        MapSqlParameterSource params = new MapSqlParameterSource();
//        params.addValue("updateTime", updateTime, Types.TIMESTAMP);
//        params.addValue("service", service, Types.VARCHAR);
//        int rowsAffected = namedJdbcTemplate.update(sql, params);
//        if (rowsAffected != 1) {
//            throw new IncorrectResultSizeDataAccessException(
//                    "Failed to insert into update_history, expected 1 row affected but got %d (service=%s, updateTime=%s)"
//                            .formatted(rowsAffected, service, updateTime),
//                    1,
//                    rowsAffected
//            );
//        }
//
//    }
//
//    public boolean hasUpdateHistory(LocalDateTime updateTime, String service) {
//
//
//        String sql = """
//                SELECT EXISTS (
//                    SELECT 1
//                    FROM update_history
//                    WHERE update_time > :updateTime AND service = :service
//                );
//                """;
//        MapSqlParameterSource params = new MapSqlParameterSource();
//        params.addValue("updateTime", updateTime, Types.TIMESTAMP);
//        params.addValue("service", service, Types.VARCHAR);
//
//        return Boolean.TRUE.equals(namedJdbcTemplate.queryForObject(sql, params, Boolean.class));
//
////        return namedJdbcTemplate.query(
////                sql,
////                params,
////                rs -> {
////                    if (rs.next()) {
////                        // EXISTS 返回的是单行单列，取第一列的布尔值
////                        return rs.getBoolean(1);
////                    }
////                    return false;
////                }
////        );
//    }


}
