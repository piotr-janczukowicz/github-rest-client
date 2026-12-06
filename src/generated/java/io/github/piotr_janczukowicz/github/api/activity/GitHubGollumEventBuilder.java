package io.github.piotr_janczukowicz.github.api.activity;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubGollumEventBuilder {

    private List<GitHubGollumEventPage> pages;

    private GitHubGollumEventBuilder() {}

    public static GitHubGollumEventBuilder builder() {
        return new GitHubGollumEventBuilder();
    }

    public static GitHubGollumEventBuilder builder(final GitHubGollumEvent from) {
        return new GitHubGollumEventBuilder()
                .pages(from.pages());
    }

    public GitHubGollumEventBuilder pages(final List<GitHubGollumEventPage> pages) {
        this.pages = pages;
        return this;
    }

    public GitHubGollumEvent build() {
        return new GitHubGollumEvent(pages);
    }
}
