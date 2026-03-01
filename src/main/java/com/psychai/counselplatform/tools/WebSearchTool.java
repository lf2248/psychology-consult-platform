package com.psychai.counselplatform.tools;

import cn.hutool.http.HttpUtil;
import cn.hutool.json.JSONArray;
import cn.hutool.json.JSONObject;
import cn.hutool.json.JSONUtil;
import org.springframework.ai.tool.annotation.Tool;
import org.springframework.ai.tool.annotation.ToolParam;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Web search tool (SearchAPI + Baidu engine).
 */
public class WebSearchTool {

    private static final String SEARCH_API_URL = "https://www.searchapi.io/api/v1/search";

    private final String apiKey;

    public WebSearchTool(String apiKey) {
        this.apiKey = apiKey;
    }

    @Tool(description = "Search for information from Baidu Search Engine")
    public String searchWeb(@ToolParam(description = "Search query keyword") String query) {
        Map<String, Object> paramMap = new HashMap<>();
        paramMap.put("q", query);
        paramMap.put("api_key", apiKey);
        paramMap.put("engine", "baidu");

        try {
            String response = HttpUtil.get(SEARCH_API_URL, paramMap);
            JSONObject json = JSONUtil.parseObj(response);
            JSONArray organicResults = json.getJSONArray("organic_results");
            if (organicResults == null || organicResults.isEmpty()) {
                return "[]";
            }

            int limit = Math.min(5, organicResults.size());
            JSONArray simplified = new JSONArray();
            for (int i = 0; i < limit; i++) {
                JSONObject item = organicResults.getJSONObject(i);
                JSONObject out = new JSONObject();
                out.set("title", item.getStr("title"));
                out.set("link", item.getStr("link"));
                out.set("snippet", item.getStr("snippet"));
                simplified.add(out);
            }
            return simplified.toStringPretty();
        } catch (Exception e) {
            return "Error searching Baidu: " + e.getMessage();
        }
    }
}

