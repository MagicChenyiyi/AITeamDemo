package com.example.english2cn.service;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

@Service
public class TranslateService {
    private final Map<String, String> dict = new HashMap<>();

    @PostConstruct
    public void init() {
        ObjectMapper om = new ObjectMapper();
        try (InputStream is = getClass().getResourceAsStream("/dictionary.json")) {
            if (is != null) {
                Map<String, String> loaded = om.readValue(is, new TypeReference<>() {});
                loaded.forEach((k, v) -> dict.put(k.toLowerCase().trim(), v));
            }
        } catch (IOException e) {
            // swallow for demo
        }
    }

    public String translate(String english) {
        if (english == null) return "";
        String trimmed = english.trim();
        if (trimmed.isEmpty()) return "";

        String lc = trimmed.toLowerCase();
        if (dict.containsKey(lc)) {
            return dict.get(lc);
        }

        String[] tokens = trimmed.split("\\s+");
        StringJoiner out = new StringJoiner(" ");
        for (String tok : tokens) {
            String key = tok.replaceAll("[^a-zA-Z0-9]", "").toLowerCase();
            if (key.isEmpty()) continue;
            out.add(dict.getOrDefault(key, tok));
        }
        return out.toString();
    }
}
