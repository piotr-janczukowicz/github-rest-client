package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubSearchTextMatchBuilder {

    private String text;
    private List<Integer> indices;

    private GitHubSearchTextMatchBuilder() {}

    public static GitHubSearchTextMatchBuilder builder() {
        return new GitHubSearchTextMatchBuilder();
    }

    public static GitHubSearchTextMatchBuilder builder(final GitHubSearchTextMatch from) {
        return new GitHubSearchTextMatchBuilder()
                .text(from.text())
                .indices(from.indices());
    }

    public GitHubSearchTextMatchBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubSearchTextMatchBuilder indices(final List<Integer> indices) {
        this.indices = indices;
        return this;
    }

    public GitHubSearchTextMatch build() {
        return new GitHubSearchTextMatch(text, indices);
    }
}
