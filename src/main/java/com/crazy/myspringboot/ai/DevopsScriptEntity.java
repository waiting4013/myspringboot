package com.crazy.myspringboot.ai;

import java.time.LocalDateTime;

/**
 * @author lizhiqiang
 */
public class DevopsScriptEntity {


    private static final long serialVersionUID = 1L;

    /** 主键 */
    private String devopsScriptId;

    /** 部署id */
    private String devopsAppId;

    /** 类型：执行前，执行后 */
    private String type;

    /** 类型：dml ddl */
    private String scriptType;

    /** 数据库链接id */
    private Long resDbId;

    /** schema */
    private String dbSchema;


    /**
     * 数据库用户id
     */
    private Long resDbUserId;


    /**
     * 数据库用户名称
     */
    private String resDbUserName;

    /** sql路径 */
    private String sqlPath;

    /** sql内容 */
    private String sqlContent;

    /** 是否校验：1是，0否 */
    private Integer ifCheck;

    /** 执行状态：未开始、执行中、执行失败、执行完成 */
    private String executeStatus;

    /** 执行结果 */
    private String executeResult;


    /**
     * 执行开始时间
     */
    private LocalDateTime startTime;

    /**
     * 执行结束时间
     */
    private LocalDateTime endTime;

    public String getDevopsScriptId() {
        return devopsScriptId;
    }

    public void setDevopsScriptId(String devopsScriptId) {
        this.devopsScriptId = devopsScriptId;
    }

    public String getDevopsAppId() {
        return devopsAppId;
    }

    public void setDevopsAppId(String devopsAppId) {
        this.devopsAppId = devopsAppId;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Long getResDbId() {
        return resDbId;
    }

    public void setResDbId(Long resDbId) {
        this.resDbId = resDbId;
    }

    public String getDbSchema() {
        return dbSchema;
    }

    public void setDbSchema(String dbSchema) {
        this.dbSchema = dbSchema;
    }

    public String getSqlPath() {
        return sqlPath;
    }

    public void setSqlPath(String sqlPath) {
        this.sqlPath = sqlPath;
    }

    public String getSqlContent() {
        return sqlContent;
    }

    public void setSqlContent(String sqlContent) {
        this.sqlContent = sqlContent;
    }

    public Integer getIfCheck() {
        return ifCheck;
    }

    public void setIfCheck(Integer ifCheck) {
        this.ifCheck = ifCheck;
    }

    public String getExecuteStatus() {
        return executeStatus;
    }

    public void setExecuteStatus(String executeStatus) {
        this.executeStatus = executeStatus;
    }

    public String getExecuteResult() {
        return executeResult;
    }

    public void setExecuteResult(String executeResult) {
        this.executeResult = executeResult;
    }

    public String getScriptType() {
        return scriptType;
    }

    public void setScriptType(String scriptType) {
        this.scriptType = scriptType;
    }


    public LocalDateTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalDateTime startTime) {
        this.startTime = startTime;
    }

    public LocalDateTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalDateTime endTime) {
        this.endTime = endTime;
    }

    public Long getResDbUserId() {
        return resDbUserId;
    }

    public void setResDbUserId(Long resDbUserId) {
        this.resDbUserId = resDbUserId;
    }

    public String getResDbUserName() {
        return resDbUserName;
    }

    public void setResDbUserName(String resDbUserName) {
        this.resDbUserName = resDbUserName;
    }
}
