package com.sonnymba.springcorelab.web.catalog;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Component;
import org.springframework.util.StreamUtils;

/**
 * Reads the exercise sources copied into the jar under {@code lab-sources/} at build time
 * (see the maven-resources-plugin execution in lab-web/pom.xml). Only paths declared by an
 * exercise are ever requested, so no user input reaches the classpath lookup.
 */
@Component
public class SourceRepository {

    static final String ROOT = "lab-sources/";

    private final Map<String, String> cache = new ConcurrentHashMap<>();

    public String read(String path) {
        return cache.computeIfAbsent(path, this::load);
    }

    private String load(String path) {
        ClassPathResource resource = new ClassPathResource(ROOT + path);
        if (!resource.exists()) {
            return "// Source not packaged: " + path + "\n// Build with Maven so lab-web copies the module sources.";
        }
        try (InputStream in = resource.getInputStream()) {
            return StreamUtils.copyToString(in, StandardCharsets.UTF_8);
        } catch (IOException ex) {
            throw new UncheckedIOException(ex);
        }
    }
}
