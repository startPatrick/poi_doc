package com.example.doc.word.controller;

import com.example.doc.word.dto.ApplyStyleRequest;
import com.example.doc.word.dto.GenerateWordRequest;
import com.example.doc.word.dto.ParseWordRequest;
import com.example.doc.word.dto.WordDocumentDto;
import com.example.doc.word.service.WordDocumentService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.io.IOException;
import java.util.Map;

/**
 * Word 能力对外 API。
 */
@RestController
@RequestMapping("/api/word")
public class WordDocumentController {

    private final WordDocumentService wordDocumentService;

    public WordDocumentController(WordDocumentService wordDocumentService) {
        this.wordDocumentService = wordDocumentService;
    }

    /**
     * 解析本地 Word 文件，返回结构化内容。
     */
    @PostMapping("/parse")
    public WordDocumentDto parse(@RequestBody ParseWordRequest request) throws IOException {
        return wordDocumentService.parse(request.getPath());
    }

    /**
     * 按固定模板生成 Word。
     */
    @PostMapping("/generate/fixed-template")
    public Map<String, String> generate(@RequestBody GenerateWordRequest request) throws IOException {
        String outputPath = wordDocumentService.generateFromFixedTemplate(
                request.getTemplateCode(),
                request.getOutputPath(),
                request.getData()
        );
        return Map.of("outputPath", outputPath);
    }

    /**
     * 对已有文档应用样式操作。
     */
    @PostMapping("/style/apply")
    public Map<String, String> applyStyle(@RequestBody ApplyStyleRequest request) throws IOException {
        String outputPath = wordDocumentService.applyStyleOps(request);
        return Map.of("outputPath", outputPath);
    }
}
