package com.example.doc.word.dto;

/**
 * 解析请求参数。
 */
public class ParseWordRequest {

    /** 待解析文件路径 */
    private String path;

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }
}
