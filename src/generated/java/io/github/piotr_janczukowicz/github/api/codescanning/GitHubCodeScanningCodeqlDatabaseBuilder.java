package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;

@Generated
public final class GitHubCodeScanningCodeqlDatabaseBuilder {

    private long id;
    private String name;
    private String language;
    private GitHubSimpleUser uploader;
    private String contentType;
    private long size;
    private Instant createdAt;
    private Instant updatedAt;
    private String url;
    private String commitOid;

    private GitHubCodeScanningCodeqlDatabaseBuilder() {}

    public static GitHubCodeScanningCodeqlDatabaseBuilder builder() {
        return new GitHubCodeScanningCodeqlDatabaseBuilder();
    }

    public static GitHubCodeScanningCodeqlDatabaseBuilder builder(final GitHubCodeScanningCodeqlDatabase from) {
        return new GitHubCodeScanningCodeqlDatabaseBuilder()
                .id(from.id())
                .name(from.name())
                .language(from.language())
                .uploader(from.uploader())
                .contentType(from.contentType())
                .size(from.size())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .url(from.url())
                .commitOid(from.commitOid());
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder language(final String language) {
        this.language = language;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder uploader(final GitHubSimpleUser uploader) {
        this.uploader = uploader;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder size(final long size) {
        this.size = size;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabaseBuilder commitOid(final String commitOid) {
        this.commitOid = commitOid;
        return this;
    }

    public GitHubCodeScanningCodeqlDatabase build() {
        return new GitHubCodeScanningCodeqlDatabase(id, name, language, uploader, contentType, size, createdAt, updatedAt, url, commitOid);
    }
}
