package com.customrpg;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.Test;

/** 骨架自检：plugin.yml 已打包进核心插件，且版本号已替换。 */
class SkeletonTest {

    @Test
    void pluginYmlIsPackagedWithVersion() throws IOException {
        try (InputStream in = getClass().getClassLoader().getResourceAsStream("plugin.yml")) {
            assertNotNull(in, "plugin.yml 不在 classpath 上");
            String text = new String(in.readAllBytes(), StandardCharsets.UTF_8);
            assertTrue(text.contains("name: CustomRPG-Core"), "插件名不对");
            assertFalse(text.contains("${version}"), "版本号没有被替换");
        }
    }
}
