package com.example.doc.word.demo;

import com.example.doc.word.dto.ApplyStyleRequest;
import com.example.doc.word.dto.WordDocumentDto;
import com.example.doc.word.service.WordDocumentService;
import com.example.doc.word.service.impl.WordDocumentServiceImpl;
import com.example.doc.word.util.PoiWordUtil;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.TextAlignment;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;

import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 本地演示入口：覆盖调用全部 PoiWordUtil 能力，并串联 Service 的解析/生成/样式流程。
 */
public class WordDemoMain {

    public static void main(String[] args) throws Exception {
        WordDocumentService service = new WordDocumentServiceImpl();

        Path baseDir = Path.of("build", "word-demo");
        Files.createDirectories(baseDir);

        Path utilAllInOne = baseDir.resolve("util-all-features.docx");
        Path generated = baseDir.resolve("demo-report.docx");
        Path styled = baseDir.resolve("demo-report-styled.docx");

        // 1) 直接调用所有工具方法，生成一份“全能力演示文档”
        buildUtilAllInOneDocument(utilAllInOne);

        // 2) 解析演示文档并打印标题级别
        WordDocumentDto parsedUtilDoc = service.parse(utilAllInOne.toString());
        System.out.println("[UTIL DOC] paragraphs=" + parsedUtilDoc.getParagraphs().size()
                + ", tables=" + parsedUtilDoc.getTables().size());
        System.out.println("[UTIL DOC] headings=");
        for (WordDocumentDto.HeadingDto heading : parsedUtilDoc.getHeadings()) {
            System.out.println("  - H" + heading.getLevel() + " " + heading.getText());
        }

        // 3) 固定模板生成 + 样式增强
        Map<String, Object> data = new HashMap<>();
        data.put("title", "POI Feature Demo");
        data.put("summary", "This document validates parse and generation features.");
        data.put("items", List.of("parse", "generate", "style"));
        data.put("tableData", Arrays.asList(
                Arrays.asList("Field", "Value"),
                Arrays.asList("Keyword", "IMPORTANT_KEY"),
                Arrays.asList("Version", "v1")
        ));

        String generatedPath = service.generateFromFixedTemplate("BASIC_REPORT", generated.toString(), data);
        System.out.println("Generated: " + generatedPath);

        WordDocumentDto parsed = service.parse(generatedPath);
        System.out.println("[SERVICE DOC] paragraphs=" + parsed.getParagraphs().size()
                + ", tables=" + parsed.getTables().size());
        System.out.println("[SERVICE DOC] headings=");
        for (WordDocumentDto.HeadingDto heading : parsed.getHeadings()) {
            System.out.println("  - H" + heading.getLevel() + " " + heading.getText());
        }

        ApplyStyleRequest styleRequest = new ApplyStyleRequest();
        styleRequest.setInputPath(generatedPath);
        styleRequest.setOutputPath(styled.toString());
        styleRequest.setKeywordToBold("IMPORTANT_KEY");
        styleRequest.setFontFamily("Times New Roman");
        styleRequest.setFontSize(12);
        styleRequest.setParagraphAlignment("LEFT");
        styleRequest.setHeaderBackgroundColor("E2F0D9");
        styleRequest.setBorderColor("70AD47");

        String styledPath = service.applyStyleOps(styleRequest);
        System.out.println("Styled: " + styledPath);
    }

    /**
     * 构建一份覆盖 PoiWordUtil 全部方法的示例文档。
     */
    private static void buildUtilAllInOneDocument(Path output) throws Exception {
        try (XWPFDocument document = new XWPFDocument()) {
            // setPageMargins
            PoiWordUtil.setPageMargins(document, 1440, 1440, 1440, 1440);

            // addHeaderFooter
            PoiWordUtil.addHeaderFooter(document, "POI 工具类能力演示", "第 1 页");

            // addHeading + 标题样式设置（一级/二级/三级）
            XWPFParagraph mainTitle = PoiWordUtil.addHeading(document, "POI 工具类全量演示", 1);
            PoiWordUtil.ParagraphOptions mainTitleOptions = new PoiWordUtil.ParagraphOptions();
            mainTitleOptions.alignment = ParagraphAlignment.CENTER;
            mainTitleOptions.spacingBefore = 200;
            mainTitleOptions.spacingAfter = 220;
            PoiWordUtil.applyParagraphOptions(mainTitle, mainTitleOptions);
            if (!mainTitle.getRuns().isEmpty()) {
                PoiWordUtil.FontOptions mainTitleFont = new PoiWordUtil.FontOptions();
                mainTitleFont.fontFamily = "Microsoft YaHei";
                mainTitleFont.fontSize = 20;
                mainTitleFont.bold = true;
                mainTitleFont.color = "1F4E79";
                PoiWordUtil.setRunFont(mainTitle.getRuns().get(0), mainTitleFont);
            }

            XWPFParagraph sectionTitle = PoiWordUtil.addHeading(document, "段落与字体", 2);
            PoiWordUtil.ParagraphOptions sectionTitleOptions = new PoiWordUtil.ParagraphOptions();
            sectionTitleOptions.alignment = ParagraphAlignment.LEFT;
            sectionTitleOptions.spacingBefore = 120;
            sectionTitleOptions.spacingAfter = 80;
            PoiWordUtil.applyParagraphOptions(sectionTitle, sectionTitleOptions);
            if (!sectionTitle.getRuns().isEmpty()) {
                PoiWordUtil.FontOptions sectionTitleFont = new PoiWordUtil.FontOptions();
                sectionTitleFont.fontFamily = "Microsoft YaHei";
                sectionTitleFont.fontSize = 15;
                sectionTitleFont.bold = true;
                sectionTitleFont.color = "2F5597";
                PoiWordUtil.setRunFont(sectionTitle.getRuns().get(0), sectionTitleFont);
            }

            XWPFParagraph thirdTitle = PoiWordUtil.addHeading(document, "三级标题示例", 3);
            PoiWordUtil.ParagraphOptions thirdTitleOptions = new PoiWordUtil.ParagraphOptions();
            thirdTitleOptions.alignment = ParagraphAlignment.LEFT;
            thirdTitleOptions.spacingBefore = 60;
            thirdTitleOptions.spacingAfter = 60;
            PoiWordUtil.applyParagraphOptions(thirdTitle, thirdTitleOptions);
            if (!thirdTitle.getRuns().isEmpty()) {
                PoiWordUtil.FontOptions thirdTitleFont = new PoiWordUtil.FontOptions();
                thirdTitleFont.fontFamily = "Microsoft YaHei";
                thirdTitleFont.fontSize = 13;
                thirdTitleFont.bold = true;
                thirdTitleFont.color = "385723";
                PoiWordUtil.setRunFont(thirdTitle.getRuns().get(0), thirdTitleFont);
            }

            // addParagraph + parseAlignment
            PoiWordUtil.ParagraphOptions paragraphOptions = new PoiWordUtil.ParagraphOptions();
            paragraphOptions.alignment = PoiWordUtil.parseAlignment("both");
            paragraphOptions.textAlignment = TextAlignment.TOP;
            paragraphOptions.spacingBefore = 120;
            paragraphOptions.spacingAfter = 120;
            paragraphOptions.spacingBetween = 1.3;
            paragraphOptions.firstLineIndent = 420;
            paragraphOptions.fontOptions = new PoiWordUtil.FontOptions();
            paragraphOptions.fontOptions.fontFamily = "Calibri";
            paragraphOptions.fontOptions.fontSize = 12;
            paragraphOptions.fontOptions.bold = false;
            paragraphOptions.fontOptions.color = "333333";
            PoiWordUtil.addParagraph(document, "本段由 addParagraph 创建，展示段落基础样式。", paragraphOptions);

            // applyParagraphOptions + setRunFont + boldSpecificText
            XWPFParagraph manualParagraph = document.createParagraph();
            PoiWordUtil.ParagraphOptions manualOptions = new PoiWordUtil.ParagraphOptions();
            manualOptions.alignment = ParagraphAlignment.CENTER;
            manualOptions.spacingBefore = 80;
            manualOptions.spacingAfter = 80;
            PoiWordUtil.applyParagraphOptions(manualParagraph, manualOptions);

            XWPFRun manualRun = manualParagraph.createRun();
            manualRun.setText("本段包含关键字 KEYWORD_FOR_BOLD，需要局部加粗。");

            PoiWordUtil.FontOptions runFont = new PoiWordUtil.FontOptions();
            runFont.fontFamily = "Times New Roman";
            runFont.fontSize = 13;
            runFont.bold = false;
            runFont.italic = true;
            runFont.color = "1F4E79";
            PoiWordUtil.setRunFont(manualRun, runFont);
            PoiWordUtil.boldSpecificText(manualParagraph, "KEYWORD_FOR_BOLD");

            // addNumberedList
            PoiWordUtil.addHeading(document, "编号列表", 2);
            PoiWordUtil.addNumberedList(document, Arrays.asList("第一项", "第二项", "第三项"));

            // insertTable + applyTableStyle + mergeCellsHorizontally + mergeCellsVertically
            PoiWordUtil.addHeading(document, "表格样式与合并", 2);
            XWPFTable table = PoiWordUtil.insertTable(document, Arrays.asList(
                    Arrays.asList("分组", "指标", "值"),
                    Arrays.asList("A组", "成功率", "98%"),
                    Arrays.asList("A组", "延迟", "120ms"),
                    Arrays.asList("B组", "成功率", "95%")
            ));

            PoiWordUtil.TableStyleOptions tableStyle = new PoiWordUtil.TableStyleOptions();
            tableStyle.borderColor = "4F81BD";
            tableStyle.borderSize = 6;
            tableStyle.headerBackgroundColor = "D9E1F2";
            PoiWordUtil.applyTableStyle(table, tableStyle);

            // 将表头前两列横向合并
            PoiWordUtil.mergeCellsHorizontally(table, 0, 0, 1);
            // 将第三列第2~3行纵向合并
            PoiWordUtil.mergeCellsVertically(table, 2, 1, 2);

            try (OutputStream outputStream = Files.newOutputStream(output)) {
                document.write(outputStream);
            }
        }

        System.out.println("Util all-in-one doc: " + output);
    }
}
