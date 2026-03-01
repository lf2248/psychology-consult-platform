package com.psychai.counselplatform.tools;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@Disabled("Scrapes external pages; enable when network access is allowed.")
class WebScrapingToolTest {

    @Test
    void scrapeWebPage() {
        WebScrapingTool webScrapingTool = new WebScrapingTool();
        String url = "https://en.wikipedia.org/wiki/Stress_management";
        String result = webScrapingTool.scrapeWebPage(url);
        assertNotNull(result);
    }
}
