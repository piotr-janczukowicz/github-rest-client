package io.github.piotr_janczukowicz.github.api.licenses;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubLicenseContentLinksBuilder {

    private String git;
    private String html;
    private String self;

    private GitHubLicenseContentLinksBuilder() {}

    public static GitHubLicenseContentLinksBuilder builder() {
        return new GitHubLicenseContentLinksBuilder();
    }

    public static GitHubLicenseContentLinksBuilder builder(final GitHubLicenseContentLinks from) {
        return new GitHubLicenseContentLinksBuilder()
                .git(from.git())
                .html(from.html())
                .self(from.self());
    }

    public GitHubLicenseContentLinksBuilder git(final String git) {
        this.git = git;
        return this;
    }

    public GitHubLicenseContentLinksBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitHubLicenseContentLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitHubLicenseContentLinks build() {
        return new GitHubLicenseContentLinks(git, html, self);
    }
}
