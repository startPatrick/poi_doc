package com.example.doc.word.service;

import com.example.doc.word.dto.ApplyStyleRequest;
import com.example.doc.word.dto.WordDocumentDto;

import java.io.IOException;
import java.util.Map;

/**
 * Word 文档服务接口。
 * <p>
 * 提供三类能力：
 * 1. 解析（.doc/.docx -> 结构化 DTO）
 * 2. 固定模板生成（业务数据 -> .docx）
 * 3. 样式增强（对已有 .docx 执行样式操作）
 */
public interface WordDocumentService {

    /**
     * 解析本地 Word 文件。
     *
     * @param path 本地文件绝对路径或相对路径
     * @return 结构化文档对象
     * @throws IOException 文件读写异常
     */
    WordDocumentDto parse(String path) throws IOException;

    /**
     * 按固定模板生成 Word 文档。
     *
     * @param templateCode 模板编码（当前支持 BASIC_REPORT）
     * @param outputPath 输出文件路径
     * @param data 模板数据
     * @return 实际输出路径
     * @throws IOException 文件写出异常
     */
    String generateFromFixedTemplate(String templateCode, String outputPath, Map<String, Object> data) throws IOException;

    /**
     * 对已有文档执行样式增强。
     *
     * @param request 样式请求参数
     * @return 输出文件路径
     * @throws IOException 文件读写异常
     */
    String applyStyleOps(ApplyStyleRequest request) throws IOException;
}
