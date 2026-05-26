package com.example.english2cn;

import com.example.english2cn.service.TranslateService;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TranslateServiceTest {

    @Test
    public void testTranslateEmpty() {
        TranslateService s = new TranslateService();
        assertEquals("", s.translate(""));
    }

    @Test
    public void testTranslateNonEmpty() {
        TranslateService s = new TranslateService();
        // initialize dictionary (service normally initializes via Spring)
        s.init();
        assertEquals("你好", s.translate("Hello"));
    }
}
