package com.sonnymba.springcorelab.web.api;

/** One source file of an exercise, with its content. */
public final class SourceFileView {

    private final String path;
    private final String name;
    private final String language;
    private final String content;

    public SourceFileView(String path, String content) {
        this.path = path;
        this.name = path.substring(path.lastIndexOf('/') + 1);
        this.language = path.endsWith(".xml") ? "xml" : "java";
        this.content = content;
    }

    public String getPath() { return path; }
    public String getName() { return name; }
    public String getLanguage() { return language; }
    public String getContent() { return content; }
}
