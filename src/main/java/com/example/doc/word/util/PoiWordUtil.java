package com.example.doc.word.util;

import org.apache.poi.xwpf.model.XWPFHeaderFooterPolicy;
import org.apache.poi.xwpf.usermodel.ParagraphAlignment;
import org.apache.poi.xwpf.usermodel.TextAlignment;
import org.apache.poi.xwpf.usermodel.XWPFAbstractNum;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFFooter;
import org.apache.poi.xwpf.usermodel.XWPFHeader;
import org.apache.poi.xwpf.usermodel.XWPFNumbering;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.apache.poi.xwpf.usermodel.XWPFTableCell;
import org.apache.poi.xwpf.usermodel.XWPFTableRow;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTAbstractNum;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTLvl;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTPageMar;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTSectPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTblPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTTcPr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTVerticalJc;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STHdrFtr;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STMerge;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STNumberFormat;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.STVerticalJc;

import java.math.BigInteger;
import java.util.Collections;
import java.util.List;

/**
 * Apache POI Word 工具类（以 XWPF/.docx 为主）。
 * <p>
 * 提供文档排版中常见的文本、段落、表格、页边距、页眉页脚与列表能力。
 */
public final class PoiWordUtil {

    private PoiWordUtil() {
    }

    /**
     * 添加多级标题（Heading1~Heading9）。
     * <p>
     * 为提升跨编辑器/模板稳定性，这里同时设置 styleId 与 outlineLvl。
     */
    public static XWPFParagraph addHeading(XWPFDocument document, String text, int level) {
        int safeLevel = Math.max(1, Math.min(level, 9));
        XWPFParagraph paragraph = document.createParagraph();
        paragraph.setStyle("Heading" + safeLevel);

        CTPPr pPr = paragraph.getCTP().isSetPPr() ? paragraph.getCTP().getPPr() : paragraph.getCTP().addNewPPr();
        pPr.addNewOutlineLvl().setVal(BigInteger.valueOf(safeLevel - 1L));

        XWPFRun run = paragraph.createRun();
        run.setBold(true);
        run.setText(text);
        return paragraph;
    }

    /**
     * 添加普通段落并应用段落/字体配置。
     */
    public static XWPFParagraph addParagraph(XWPFDocument document, String text, ParagraphOptions options) {
        XWPFParagraph paragraph = document.createParagraph();
        applyParagraphOptions(paragraph, options);
        XWPFRun run = paragraph.createRun();
        run.setText(text);
        if (options != null && options.fontOptions != null) {
            setRunFont(run, options.fontOptions);
        }
        return paragraph;
    }

    /**
     * 应用段落配置：对齐、行距、段前后距、首行缩进。
     */
    public static void applyParagraphOptions(XWPFParagraph paragraph, ParagraphOptions options) {
        if (options == null) {
            return;
        }
        if (options.alignment != null) {
            paragraph.setAlignment(options.alignment);
        }
        if (options.textAlignment != null) {
            paragraph.setVerticalAlignment(options.textAlignment);
        }
        if (options.spacingBefore != null) {
            paragraph.setSpacingBefore(options.spacingBefore);
        }
        if (options.spacingAfter != null) {
            paragraph.setSpacingAfter(options.spacingAfter);
        }
        if (options.spacingBetween != null) {
            paragraph.setSpacingBetween(options.spacingBetween);
        }
        if (options.firstLineIndent != null) {
            paragraph.setIndentationFirstLine(options.firstLineIndent);
        }
    }

    /**
     * 将段落中命中的目标文本拆分并加粗。
     */
    public static void boldSpecificText(XWPFParagraph paragraph, String targetText) {
        if (targetText == null || targetText.isBlank()) {
            return;
        }
        String paragraphText = paragraph.getText();
        if (paragraphText == null || paragraphText.isBlank() || !paragraphText.contains(targetText)) {
            return;
        }

        FontOptions baseFont = new FontOptions();
        if (!paragraph.getRuns().isEmpty()) {
            XWPFRun firstRun = paragraph.getRuns().get(0);
            baseFont.fontFamily = firstRun.getFontFamily();
            baseFont.fontSize = firstRun.getFontSize();
            baseFont.bold = firstRun.isBold();
            baseFont.color = firstRun.getColor();
        }

        while (!paragraph.getRuns().isEmpty()) {
            paragraph.removeRun(0);
        }

        int fromIndex = 0;
        int targetLen = targetText.length();
        while (fromIndex < paragraphText.length()) {
            int matchIndex = paragraphText.indexOf(targetText, fromIndex);
            if (matchIndex < 0) {
                String remain = paragraphText.substring(fromIndex);
                XWPFRun normalRun = paragraph.createRun();
                setRunFont(normalRun, baseFont);
                normalRun.setText(remain);
                break;
            }

            if (matchIndex > fromIndex) {
                String prefix = paragraphText.substring(fromIndex, matchIndex);
                XWPFRun normalRun = paragraph.createRun();
                setRunFont(normalRun, baseFont);
                normalRun.setText(prefix);
            }

            XWPFRun boldRun = paragraph.createRun();
            setRunFont(boldRun, baseFont);
            boldRun.setBold(true);
            boldRun.setText(targetText);
            fromIndex = matchIndex + targetLen;
        }
    }

    /**
     * 设置 run 字体样式（字体、字号、粗斜体、颜色）。
     */
    public static void setRunFont(XWPFRun run, FontOptions options) {
        if (options == null) {
            return;
        }
        if (options.fontFamily != null && !options.fontFamily.isBlank()) {
            run.setFontFamily(options.fontFamily);
        }
        if (options.fontSize != null && options.fontSize > 0) {
            run.setFontSize(options.fontSize);
        }
        if (options.bold != null) {
            run.setBold(options.bold);
        }
        if (options.italic != null) {
            run.setItalic(options.italic);
        }
        if (options.color != null && !options.color.isBlank()) {
            run.setColor(options.color);
        }
    }

    /**
     * 插入表格并写入二维数据。
     */
    public static XWPFTable insertTable(XWPFDocument document, List<List<String>> tableData) {
        List<List<String>> safeData = tableData;
        if (safeData == null || safeData.isEmpty()) {
            safeData = Collections.singletonList(Collections.singletonList(""));
        }

        int rows = safeData.size();
        int cols = safeData.get(0).isEmpty() ? 1 : safeData.get(0).size();
        XWPFTable table = document.createTable(rows, cols);

        for (int rowIndex = 0; rowIndex < rows; rowIndex++) {
            List<String> rowData = safeData.get(rowIndex);
            XWPFTableRow row = table.getRow(rowIndex);
            for (int colIndex = 0; colIndex < cols; colIndex++) {
                String value = colIndex < rowData.size() ? rowData.get(colIndex) : "";
                XWPFTableCell cell = row.getCell(colIndex);
                cell.removeParagraph(0);
                XWPFParagraph p = cell.addParagraph();
                p.setAlignment(ParagraphAlignment.CENTER);
                XWPFRun run = p.createRun();
                run.setText(value == null ? "" : value);
            }
        }

        return table;
    }

    /**
     * 应用表格样式（边框、表头底色、表头加粗）。
     */
    public static void applyTableStyle(XWPFTable table, TableStyleOptions options) {
        if (table == null || options == null) {
            return;
        }
        table.setWidth("100%");

        String borderColor = normalizeColor(options.borderColor, "000000");
        int borderSize = options.borderSize == null ? 4 : options.borderSize;
        table.setInsideHBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);
        table.setInsideVBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);
        table.setTopBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);
        table.setBottomBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);
        table.setLeftBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);
        table.setRightBorder(XWPFTable.XWPFBorderType.SINGLE, borderSize, 0, borderColor);

        CTTblPr tblPr = table.getCTTbl().getTblPr();
        if (tblPr == null) {
            tblPr = table.getCTTbl().addNewTblPr();
        }
        if (tblPr.getTblLayout() == null) {
            tblPr.addNewTblLayout();
        }

        if (!table.getRows().isEmpty()) {
            XWPFTableRow header = table.getRow(0);
            for (XWPFTableCell cell : header.getTableCells()) {
                CTTcPr tcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();
                CTShd shd = tcPr.isSetShd() ? tcPr.getShd() : tcPr.addNewShd();
                shd.setFill(normalizeColor(options.headerBackgroundColor, "D9E1F2"));
                if (!cell.getParagraphs().isEmpty() && !cell.getParagraphs().get(0).getRuns().isEmpty()) {
                    cell.getParagraphs().get(0).getRuns().get(0).setBold(true);
                }
            }
        }
    }

    /**
     * 横向合并单元格。
     */
    public static void mergeCellsHorizontally(XWPFTable table, int row, int fromCell, int toCell) {
        if (table == null || row < 0 || row >= table.getNumberOfRows()) {
            return;
        }
        for (int i = fromCell; i <= toCell; i++) {
            CTTcPr tcPr = table.getRow(row).getCell(i).getCTTc().isSetTcPr()
                    ? table.getRow(row).getCell(i).getCTTc().getTcPr()
                    : table.getRow(row).getCell(i).getCTTc().addNewTcPr();
            if (i == fromCell) {
                tcPr.addNewHMerge().setVal(STMerge.RESTART);
            } else {
                tcPr.addNewHMerge().setVal(STMerge.CONTINUE);
            }
        }
    }

    /**
     * 纵向合并单元格。
     */
    public static void mergeCellsVertically(XWPFTable table, int col, int fromRow, int toRow) {
        if (table == null) {
            return;
        }
        for (int i = fromRow; i <= toRow; i++) {
            XWPFTableCell cell = table.getRow(i).getCell(col);
            CTTcPr tcPr = cell.getCTTc().isSetTcPr() ? cell.getCTTc().getTcPr() : cell.getCTTc().addNewTcPr();
            CTVMerge vMerge = tcPr.isSetVMerge() ? tcPr.getVMerge() : tcPr.addNewVMerge();
            if (i == fromRow) {
                vMerge.setVal(STMerge.RESTART);
            } else {
                vMerge.setVal(STMerge.CONTINUE);
            }

            CTVerticalJc vAlign = tcPr.isSetVAlign() ? tcPr.getVAlign() : tcPr.addNewVAlign();
            vAlign.setVal(STVerticalJc.CENTER);
        }
    }

    /**
     * 设置页面边距（单位：twips）。
     */
    public static void setPageMargins(XWPFDocument document, int top, int right, int bottom, int left) {
        CTSectPr sectPr = document.getDocument().getBody().isSetSectPr()
                ? document.getDocument().getBody().getSectPr()
                : document.getDocument().getBody().addNewSectPr();
        CTPageMar pageMar = sectPr.isSetPgMar() ? sectPr.getPgMar() : sectPr.addNewPgMar();
        pageMar.setTop(BigInteger.valueOf(top));
        pageMar.setRight(BigInteger.valueOf(right));
        pageMar.setBottom(BigInteger.valueOf(bottom));
        pageMar.setLeft(BigInteger.valueOf(left));
    }

    /**
     * 添加页眉页脚。
     */
    public static void addHeaderFooter(XWPFDocument document, String headerText, String footerText) {
        XWPFHeaderFooterPolicy policy = document.createHeaderFooterPolicy();

        if (headerText != null && !headerText.isBlank()) {
            XWPFHeader header = policy.createHeader(STHdrFtr.DEFAULT);
            XWPFParagraph p = header.createParagraph();
            p.setAlignment(ParagraphAlignment.CENTER);
            p.createRun().setText(headerText);
        }

        if (footerText != null && !footerText.isBlank()) {
            XWPFFooter footer = policy.createFooter(STHdrFtr.DEFAULT);
            XWPFParagraph p = footer.createParagraph();
            p.setAlignment(ParagraphAlignment.CENTER);
            p.createRun().setText(footerText);
        }
    }

    /**
     * 添加有序列表。
     */
    public static void addNumberedList(XWPFDocument document, List<String> items) {
        if (items == null || items.isEmpty()) {
            return;
        }

        XWPFNumbering numbering = document.createNumbering();
        CTAbstractNum abstractNum = CTAbstractNum.Factory.newInstance();
        abstractNum.setAbstractNumId(BigInteger.ZERO);
        CTLvl lvl = abstractNum.addNewLvl();
        lvl.setIlvl(BigInteger.ZERO);
        lvl.addNewNumFmt().setVal(STNumberFormat.DECIMAL);
        lvl.addNewLvlText().setVal("%1.");
        lvl.addNewPPr();

        XWPFAbstractNum xwpfAbstractNum = new XWPFAbstractNum(abstractNum);
        BigInteger abstractNumId = numbering.addAbstractNum(xwpfAbstractNum);
        BigInteger numId = numbering.addNum(abstractNumId);

        for (String item : items) {
            XWPFParagraph paragraph = document.createParagraph();
            paragraph.setNumID(numId);
            XWPFRun run = paragraph.createRun();
            run.setText(item);
        }
    }

    /**
     * 将字符串解析为段落对齐枚举，非法值返回 null。
     */
    public static ParagraphAlignment parseAlignment(String alignment) {
        if (alignment == null || alignment.isBlank()) {
            return null;
        }
        try {
            return ParagraphAlignment.valueOf(alignment.trim().toUpperCase());
        } catch (IllegalArgumentException ex) {
            return null;
        }
    }

    private static String normalizeColor(String color, String defaultColor) {
        if (color == null || color.isBlank()) {
            return defaultColor;
        }
        return color.replace("#", "").toUpperCase();
    }

    /**
     * 段落样式参数。
     */
    public static class ParagraphOptions {
        public ParagraphAlignment alignment;
        public TextAlignment textAlignment;
        public Integer spacingBefore;
        public Integer spacingAfter;
        public Double spacingBetween;
        public Integer firstLineIndent;
        public FontOptions fontOptions;
    }

    /**
     * 字体样式参数。
     */
    public static class FontOptions {
        public String fontFamily;
        public Integer fontSize;
        public Boolean bold;
        public Boolean italic;
        public String color;
    }

    /**
     * 表格样式参数。
     */
    public static class TableStyleOptions {
        public String borderColor;
        public Integer borderSize;
        public String headerBackgroundColor;
    }
}
