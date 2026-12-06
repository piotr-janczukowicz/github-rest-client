package io.github.piotr_janczukowicz.github.api.actions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubActionsPolicyLinksBuilder {

    private GitHubActionsPolicyLink self;
    private GitHubActionsPolicyLink html;

    private GitHubActionsPolicyLinksBuilder() {}

    public static GitHubActionsPolicyLinksBuilder builder() {
        return new GitHubActionsPolicyLinksBuilder();
    }

    public static GitHubActionsPolicyLinksBuilder builder(final GitHubActionsPolicyLinks from) {
        return new GitHubActionsPolicyLinksBuilder()
                .self(from.self())
                .html(from.html());
    }

    public GitHubActionsPolicyLinksBuilder self(final GitHubActionsPolicyLink self) {
        this.self = self;
        return this;
    }

    public GitHubActionsPolicyLinksBuilder html(final GitHubActionsPolicyLink html) {
        this.html = html;
        return this;
    }

    public GitHubActionsPolicyLinks build() {
        return new GitHubActionsPolicyLinks(self, html);
    }
}
