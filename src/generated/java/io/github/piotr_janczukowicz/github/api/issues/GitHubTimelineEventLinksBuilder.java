package io.github.piotr_janczukowicz.github.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubLink;

@Generated
public final class GitHubTimelineEventLinksBuilder {

    private GitHubLink html;
    private GitHubLink pullRequest;

    private GitHubTimelineEventLinksBuilder() {}

    public static GitHubTimelineEventLinksBuilder builder() {
        return new GitHubTimelineEventLinksBuilder();
    }

    public static GitHubTimelineEventLinksBuilder builder(final GitHubTimelineEventLinks from) {
        return new GitHubTimelineEventLinksBuilder()
                .html(from.html())
                .pullRequest(from.pullRequest());
    }

    public GitHubTimelineEventLinksBuilder html(final GitHubLink html) {
        this.html = html;
        return this;
    }

    public GitHubTimelineEventLinksBuilder pullRequest(final GitHubLink pullRequest) {
        this.pullRequest = pullRequest;
        return this;
    }

    public GitHubTimelineEventLinks build() {
        return new GitHubTimelineEventLinks(html, pullRequest);
    }
}
