package io.github.piotr_janczukowicz.github.api.codescanning;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCodeScanningSarifsReceiptBuilder {

    private String id;
    private String url;

    private GitHubCodeScanningSarifsReceiptBuilder() {}

    public static GitHubCodeScanningSarifsReceiptBuilder builder() {
        return new GitHubCodeScanningSarifsReceiptBuilder();
    }

    public static GitHubCodeScanningSarifsReceiptBuilder builder(final GitHubCodeScanningSarifsReceipt from) {
        return new GitHubCodeScanningSarifsReceiptBuilder()
                .id(from.id())
                .url(from.url());
    }

    public GitHubCodeScanningSarifsReceiptBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitHubCodeScanningSarifsReceiptBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCodeScanningSarifsReceipt build() {
        return new GitHubCodeScanningSarifsReceipt(id, url);
    }
}
