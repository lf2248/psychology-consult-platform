package com.psychai.counselplatform.tools;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled("Writes/reads local files; enable when running in a controlled environment.")
class FileOperationToolTest {

    @Test
    void writeAndReadFile() {
        FileOperationTool fileOperationTool = new FileOperationTool();
        String fileName = "counseling-notes.txt";
        String content = "心理咨询平台：文件工具测试内容。";
        String writeResult = fileOperationTool.writeFile(fileName, content);
        assertNotNull(writeResult);

        String readResult = fileOperationTool.readFile(fileName);
        assertNotNull(readResult);
    }
}
