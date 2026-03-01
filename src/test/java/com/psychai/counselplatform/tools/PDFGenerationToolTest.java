package com.psychai.counselplatform.tools;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@Disabled("Generates local files; enable when running in a controlled environment.")
class PDFGenerationToolTest {

    @Test
    void generatePDF() {
        PDFGenerationTool tool = new PDFGenerationTool();
        String fileName = "心理咨询-调节建议.pdf";
        String content = "本文件为测试生成内容：包含睡眠卫生、呼吸练习与压力管理建议。";
        String result = tool.generatePDF(fileName, content);
        assertNotNull(result);
    }
}
