package com.example.doc.word.dto;

import java.util.ArrayList;
import java.util.List;

/**
 * Word 文档结构化解析结果。
 */
public class WordDocumentDto {

    /** 文件类型：docx/doc */
    private String fileType;
    /** 标题集合 */
    private List<HeadingDto> headings = new ArrayList<>();
    /** 段落集合 */
    private List<ParagraphDto> paragraphs = new ArrayList<>();
    /** 表格集合 */
    private List<TableDto> tables = new ArrayList<>();

    public String getFileType() {
        return fileType;
    }

    public void setFileType(String fileType) {
        this.fileType = fileType;
    }

    public List<HeadingDto> getHeadings() {
        return headings;
    }

    public void setHeadings(List<HeadingDto> headings) {
        this.headings = headings;
    }

    public List<ParagraphDto> getParagraphs() {
        return paragraphs;
    }

    public void setParagraphs(List<ParagraphDto> paragraphs) {
        this.paragraphs = paragraphs;
    }

    public List<TableDto> getTables() {
        return tables;
    }

    public void setTables(List<TableDto> tables) {
        this.tables = tables;
    }

    /** 标题信息 */
    public static class HeadingDto {
        private int level;
        private String text;

        public HeadingDto() {
        }

        public HeadingDto(int level, String text) {
            this.level = level;
            this.text = text;
        }

        public int getLevel() {
            return level;
        }

        public void setLevel(int level) {
            this.level = level;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }

    /** 段落信息 */
    public static class ParagraphDto {
        private String text;
        private TextStyleDto style;

        public ParagraphDto() {
        }

        public ParagraphDto(String text, TextStyleDto style) {
            this.text = text;
            this.style = style;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }

        public TextStyleDto getStyle() {
            return style;
        }

        public void setStyle(TextStyleDto style) {
            this.style = style;
        }
    }

    /** 文本样式信息 */
    public static class TextStyleDto {
        private boolean bold;
        private String fontFamily;
        private Integer fontSize;
        private String alignment;

        public boolean isBold() {
            return bold;
        }

        public void setBold(boolean bold) {
            this.bold = bold;
        }

        public String getFontFamily() {
            return fontFamily;
        }

        public void setFontFamily(String fontFamily) {
            this.fontFamily = fontFamily;
        }

        public Integer getFontSize() {
            return fontSize;
        }

        public void setFontSize(Integer fontSize) {
            this.fontSize = fontSize;
        }

        public String getAlignment() {
            return alignment;
        }

        public void setAlignment(String alignment) {
            this.alignment = alignment;
        }
    }

    /** 表格信息 */
    public static class TableDto {
        private int index;
        private List<TableRowDto> rows = new ArrayList<>();

        public int getIndex() {
            return index;
        }

        public void setIndex(int index) {
            this.index = index;
        }

        public List<TableRowDto> getRows() {
            return rows;
        }

        public void setRows(List<TableRowDto> rows) {
            this.rows = rows;
        }
    }

    /** 表格行信息 */
    public static class TableRowDto {
        private List<TableCellDto> cells = new ArrayList<>();

        public List<TableCellDto> getCells() {
            return cells;
        }

        public void setCells(List<TableCellDto> cells) {
            this.cells = cells;
        }
    }

    /** 表格单元格信息 */
    public static class TableCellDto {
        private String text;

        public TableCellDto() {
        }

        public TableCellDto(String text) {
            this.text = text;
        }

        public String getText() {
            return text;
        }

        public void setText(String text) {
            this.text = text;
        }
    }
}
