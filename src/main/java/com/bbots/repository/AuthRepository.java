package com.bbots.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.bbots.model.Auth101Config;
import com.bbots.model.AuthDataBlock;
import com.bbots.model.AuthRecord;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AuthRepository {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    // --- AUTH101 Mappers ---
    private final RowMapper<Auth101Config> configMapper = (rs, rowNum) -> new Auth101Config(
            rs.getString("PROGRAM_ID"),
            rs.getString("PROGRAM_NAME"),
            rs.getBoolean("APPROVAL_REQ"),
            rs.getBoolean("PRE_APPROVE_PROC"),
            rs.getString("PRE_EXEC_METHOD"),
            rs.getString("PRE_PROCESS_NAME"),
            rs.getBoolean("POST_APPROVE_PROC"),
            rs.getString("POST_EXEC_METHOD"),
            rs.getString("POST_PROCESS_NAME"),
            rs.getBoolean("IS_TRAN"),
            rs.getInt("AUTH_LEVELS")
    );

    // --- AUTH101 Methods ---
    public List<Auth101Config> getAllConfigs() {
        return jdbcTemplate.query("SELECT * FROM AUTH101", configMapper);
    }

    public Auth101Config getConfigById(String id) {
        return jdbcTemplate.queryForObject("SELECT * FROM AUTH101 WHERE PROGRAM_ID = ?", configMapper, id);
    }

    public void updateConfig(Auth101Config cfg) {
        String sql = "UPDATE AUTH101 SET APPROVAL_REQ = ?, PRE_APPROVE_PROC = ?, PRE_EXEC_METHOD = ?, " +
                     "PRE_PROCESS_NAME = ?, POST_APPROVE_PROC = ?, POST_EXEC_METHOD = ?, " +
                     "POST_PROCESS_NAME = ?, AUTH_LEVELS = ? WHERE PROGRAM_ID = ?";
        jdbcTemplate.update(sql, cfg.isApprovalReq(), cfg.isPreApproveProc(), cfg.getPreExecMethod(),
                cfg.getPreProcessName(), cfg.isPostApproveProc(), cfg.getPostExecMethod(),
                cfg.getPostProcessName(), cfg.getLevels(), cfg.getId());
    }

    // --- AUTH001/002 Methods ---
    public List<AuthRecord> getQueue() {
        String sql = "SELECT * FROM AUTH001 WHERE FLUSER = 0 OR SLUSER = 0 OR TLUSER = 0 ORDER BY ENTRY_DATE DESC";
        return jdbcTemplate.query(sql, (rs, rowNum) -> {
            AuthRecord record = new AuthRecord();
            record.setOrgCode(rs.getString("ORG_CODE"));
            record.setProgramId(rs.getString("PROGRAM_ID"));
            record.setAuthSl(rs.getLong("AUTH_SL"));
            record.setDisplayRemarks(rs.getString("DISPLAY_REMARKS"));
            record.setFlUser(rs.getInt("FLUSER"));
            record.setEntryUser(rs.getString("ENTRY_USER"));
            record.setEntryDate(rs.getTimestamp("ENTRY_DATE"));
            // Fetch blocks
            record.setDataBlocks(getDataBlocks(record.getAuthSl()));
            return record;
        });
    }

    public List<AuthDataBlock> getDataBlocks(Long authSl) {
        return jdbcTemplate.query("SELECT * FROM AUTH002 WHERE AUTH_SL = ?", (rs, rowNum) -> new AuthDataBlock(
                rs.getLong("AUTH_SL"),
                rs.getInt("REC_SL"),
                rs.getString("TABLE_NAME"),
                rs.getString("DATA_JSON")
        ), authSl);
    }

    public void processAuth(Long authSl, int level, String userId, int status) {
        String column = level == 1 ? "FLUSER" : (level == 2 ? "SLUSER" : "TLUSER");
        String sql = "UPDATE AUTH001 SET " + column + " = ?, " + column + "_ID = ?, " + column + "_DATE = CURRENT_TIMESTAMP WHERE AUTH_SL = ?";
        jdbcTemplate.update(sql, status, userId, authSl);
    }
}
