package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubGlobalHookWithoutSecretConfigBuilder {

    private String url;
    private String contentType;
    private String insecureSsl;

    private GitHubGlobalHookWithoutSecretConfigBuilder() {}

    public static GitHubGlobalHookWithoutSecretConfigBuilder builder() {
        return new GitHubGlobalHookWithoutSecretConfigBuilder();
    }

    public static GitHubGlobalHookWithoutSecretConfigBuilder builder(final GitHubGlobalHookWithoutSecretConfig from) {
        return new GitHubGlobalHookWithoutSecretConfigBuilder()
                .url(from.url())
                .contentType(from.contentType())
                .insecureSsl(from.insecureSsl());
    }

    public GitHubGlobalHookWithoutSecretConfigBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubGlobalHookWithoutSecretConfigBuilder contentType(final String contentType) {
        this.contentType = contentType;
        return this;
    }

    public GitHubGlobalHookWithoutSecretConfigBuilder insecureSsl(final String insecureSsl) {
        this.insecureSsl = insecureSsl;
        return this;
    }

    public GitHubGlobalHookWithoutSecretConfig build() {
        return new GitHubGlobalHookWithoutSecretConfig(url, contentType, insecureSsl);
    }
}
