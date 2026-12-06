package io.github.piotr_janczukowicz.github.api.branches;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubBranchWithProtectionLinksBuilder {

    private String html;
    private String self;

    private GitHubBranchWithProtectionLinksBuilder() {}

    public static GitHubBranchWithProtectionLinksBuilder builder() {
        return new GitHubBranchWithProtectionLinksBuilder();
    }

    public static GitHubBranchWithProtectionLinksBuilder builder(final GitHubBranchWithProtectionLinks from) {
        return new GitHubBranchWithProtectionLinksBuilder()
                .html(from.html())
                .self(from.self());
    }

    public GitHubBranchWithProtectionLinksBuilder html(final String html) {
        this.html = html;
        return this;
    }

    public GitHubBranchWithProtectionLinksBuilder self(final String self) {
        this.self = self;
        return this;
    }

    public GitHubBranchWithProtectionLinks build() {
        return new GitHubBranchWithProtectionLinks(html, self);
    }
}
