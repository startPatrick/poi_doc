package com.example.doc.word;

import com.example.doc.word.dto.ApplyStyleRequest;
import com.example.doc.word.dto.WordDocumentDto;
import com.example.doc.word.service.WordDocumentService;
import com.example.doc.word.service.impl.WordDocumentServiceImpl;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class WordDocumentServiceImplTest {

    @TempDir
    Path tempDir;

    private final WordDocumentService service = new WordDocumentServiceImpl();

    @Test
    void shouldGenerateAndParseDocx() throws Exception {
        Path output = tempDir.resolve("report.docx");

        Map<String, Object> data = new HashMap<>();
        data.put("title", "Implementation Report");
        data.put("summary", "Summary with IMPORTANT_KEY marker.");
        data.put("items", Arrays.asList("A", "B", "C"));
        data.put("tableData", Arrays.asList(
                Arrays.asList("K", "V"),
                Arrays.asList("Name", "Doc")
        ));

        String generated = service.generateFromFixedTemplate("BASIC_REPORT", output.toString(), data);

        Assertions.assertTrue(Files.exists(Path.of(generated)));

        WordDocumentDto parsed = service.parse(generated);
        Assertions.assertEquals("docx", parsed.getFileType());
        Assertions.assertFalse(parsed.getHeadings().isEmpty());
        Assertions.assertFalse(parsed.getParagraphs().isEmpty());
        Assertions.assertFalse(parsed.getTables().isEmpty());

        List<Integer> levels = parsed.getHeadings().stream()
                .map(WordDocumentDto.HeadingDto::getLevel)
                .collect(Collectors.toList());
        Assertions.assertTrue(levels.contains(1));
        Assertions.assertTrue(levels.contains(2));
        Assertions.assertTrue(levels.contains(3));
    }

    @Test
    void shouldApplyStyleOps() throws Exception {
        Path source = tempDir.resolve("source.docx");
        Path target = tempDir.resolve("styled.docx");

        Map<String, Object> data = new HashMap<>();
        data.put("summary", "Summary contains IMPORTANT_KEY for bold testing.");
        service.generateFromFixedTemplate("BASIC_REPORT", source.toString(), data);

        ApplyStyleRequest request = new ApplyStyleRequest();
        request.setInputPath(source.toString());
        request.setOutputPath(target.toString());
        request.setKeywordToBold("IMPORTANT_KEY");
        request.setFontFamily("Times New Roman");
        request.setFontSize(13);
        request.setParagraphAlignment("CENTER");
        request.setHeaderBackgroundColor("FCE4D6");
        request.setBorderColor("C55A11");

        String resultPath = service.applyStyleOps(request);
        Assertions.assertTrue(Files.exists(Path.of(resultPath)));

        boolean foundBoldKeyword = false;
        try (InputStream inputStream = Files.newInputStream(target);
             XWPFDocument document = new XWPFDocument(inputStream)) {
            for (XWPFParagraph paragraph : document.getParagraphs()) {
                for (XWPFRun run : paragraph.getRuns()) {
                    if ("IMPORTANT_KEY".equals(run.text()) && run.isBold()) {
                        foundBoldKeyword = true;
                        Assertions.assertEquals(13, run.getFontSize());
                        break;
                    }
                }
            }
        }

        Assertions.assertTrue(foundBoldKeyword);
    }

    @Test
    void shouldRejectUnsupportedFileType() {
        Path txtFile = tempDir.resolve("a.txt");
        Assertions.assertThrows(Exception.class, () -> {
            Files.writeString(txtFile, "dummy");
            service.parse(txtFile.toString());
        });
    }
}
