package com.psychai.counselplatform.tools;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
@Disabled("Downloads external resources; enable when network access is allowed.")
class ResourceDownloadToolTest {

    @Test
    void testDownloadResource() {
        ResourceDownloadTool tool = new ResourceDownloadTool();
        String url = "https://www.rfc-editor.org/rfc/rfc9110.txt";
        String fileName = "rfc9110.txt";
        String result = tool.downloadResource(url, fileName);
        assertNotNull(result);
    }
}
