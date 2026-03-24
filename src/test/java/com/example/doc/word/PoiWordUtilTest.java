package com.example.doc.word;

import com.example.doc.word.util.PoiWordUtil;
import org.apache.poi.xwpf.usermodel.XWPFDocument;
import org.apache.poi.xwpf.usermodel.XWPFParagraph;
import org.apache.poi.xwpf.usermodel.XWPFRun;
import org.apache.poi.xwpf.usermodel.XWPFTable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.openxmlformats.schemas.wordprocessingml.x2006.main.CTShd;

import java.util.Arrays;
import java.util.List;

class PoiWordUtilTest {

    @Test
    void shouldBoldSpecificTextAndApplyFont() {
        try (XWPFDocument document = new XWPFDocument()) {
            XWPFParagraph paragraph = document.createParagraph();
            XWPFRun run = paragraph.createRun();
            run.setText("Alpha IMPORTANT_KEY Omega");

            PoiWordUtil.boldSpecificText(paragraph, "IMPORTANT_KEY");

            PoiWordUtil.FontOptions fontOptions = new PoiWordUtil.FontOptions();
            fontOptions.fontFamily = "Arial";
            fontOptions.fontSize = 14;
            for (XWPFRun currentRun : paragraph.getRuns()) {
                PoiWordUtil.setRunFont(currentRun, fontOptions);
            }

            boolean keywordIsBold = paragraph.getRuns().stream()
                    .anyMatch(r -> "IMPORTANT_KEY".equals(r.text()) && r.isBold());
            Assertions.assertTrue(keywordIsBold);

            boolean fontApplied = paragraph.getRuns().stream().allMatch(r -> r.getFontSize() == 14);
            Assertions.assertTrue(fontApplied);
        } catch (Exception ex) {
            Assertions.fail(ex);
        }
    }

    @Test
    void shouldInsertAndStyleTable() {
        try (XWPFDocument document = new XWPFDocument()) {
            List<List<String>> rows = Arrays.asList(
                    Arrays.asList("Name", "Value"),
                    Arrays.asList("k1", "v1")
            );
            XWPFTable table = PoiWordUtil.insertTable(document, rows);

            PoiWordUtil.TableStyleOptions options = new PoiWordUtil.TableStyleOptions();
            options.headerBackgroundColor = "D9E1F2";
            options.borderColor = "4F81BD";
            options.borderSize = 6;
            PoiWordUtil.applyTableStyle(table, options);

            Assertions.assertEquals(2, table.getRows().size());
            Assertions.assertEquals("Name", table.getRow(0).getCell(0).getText());

            CTShd shd = table.getRow(0).getCell(0).getCTTc().getTcPr().getShd();
            Assertions.assertNotNull(shd);
            Assertions.assertNotNull(shd.xgetFill());
        } catch (Exception ex) {
            Assertions.fail(ex);
        }
    }
}

