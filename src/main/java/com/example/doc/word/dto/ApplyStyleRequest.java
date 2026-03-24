package com.example.doc.word.dto;

/**
 * 样式处理请求参数。
 */
public class ApplyStyleRequest {

    /** 输入文件路径 */
    private String inputPath;
    /** 输出文件路径 */
    private String outputPath;
    /** 需要加粗的关键字 */
    private String keywordToBold;
    /** 字体名称 */
    private String fontFamily;
    /** 字号 */
    private Integer fontSize;
    /** 是否加粗 */
    private Boolean bold;
    /** 段落对齐方式 */
    private String paragraphAlignment;
    /** 表头背景色 */
    private String headerBackgroundColor;
    /** 边框颜色 */
    private String borderColor;

    public String getInputPath() {
        return inputPath;
    }

    public void setInputPath(String inputPath) {
        this.inputPath = inputPath;
    }

    public String getOutputPath() {
        return outputPath;
    }

    public void setOutputPath(String outputPath) {
        this.outputPath = outputPath;
    }

    public String getKeywordToBold() {
        return keywordToBold;
    }

    public void setKeywordToBold(String keywordToBold) {
        this.keywordToBold = keywordToBold;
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

    public Boolean getBold() {
        return bold;
    }

    public void setBold(Boolean bold) {
        this.bold = bold;
    }

    public String getParagraphAlignment() {
        return paragraphAlignment;
    }

    public void setParagraphAlignment(String paragraphAlignment) {
        this.paragraphAlignment = paragraphAlignment;
    }

    public String getHeaderBackgroundColor() {
        return headerBackgroundColor;
    }

    public void setHeaderBackgroundColor(String headerBackgroundColor) {
        this.headerBackgroundColor = headerBackgroundColor;
    }

    public String getBorderColor() {
        return borderColor;
    }

    public void setBorderColor(String borderColor) {
        this.borderColor = borderColor;
    }
}
