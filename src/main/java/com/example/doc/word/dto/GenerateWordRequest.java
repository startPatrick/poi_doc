package com.example.doc.word.dto;

import java.util.HashMap;
import java.util.Map;

/**
 * 固定模板生成请求参数。
 */
public class GenerateWordRequest {

    /** 模板编码 */
    private String templateCode;
    /** 输出路径 */
    private String outputPath;
    /** 模板数据 */
    private Map<String, Object> data = new HashMap<>();

    public String getTemplateCode() {
        return templateCode;
    }

    public void setTemplateCode(String templateCode) {
        this.templateCode = templateCode;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    public Map<String, Object> getData() {
        return data;
    }

    public void setData(Map<String, Object> data) {
        this.data = data;
    }
}
