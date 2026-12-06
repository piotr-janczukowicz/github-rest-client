package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitHubCreateProjectViewPayloadBuilder {

    private String name;
    private GitHubProjectViewLayout layout;
    private String filter;
    private List<Long> visibleFields;
    private List<GitHubProjectViewSort> sortBy;
    private List<Long> groupBy;
    private List<Long> verticalGroupBy;

    private GitHubCreateProjectViewPayloadBuilder() {}

    public static GitHubCreateProjectViewPayloadBuilder builder() {
        return new GitHubCreateProjectViewPayloadBuilder();
    }

    public static GitHubCreateProjectViewPayloadBuilder builder(final GitHubCreateProjectViewPayload from) {
        return new GitHubCreateProjectViewPayloadBuilder()
                .name(from.name())
                .layout(from.layout())
                .filter(from.filter())
                .visibleFields(from.visibleFields())
                .sortBy(from.sortBy())
                .groupBy(from.groupBy())
                .verticalGroupBy(from.verticalGroupBy());
    }

    public GitHubCreateProjectViewPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder layout(final GitHubProjectViewLayout layout) {
        this.layout = layout;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder visibleFields(final List<Long> visibleFields) {
        this.visibleFields = visibleFields;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder sortBy(final List<GitHubProjectViewSort> sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder groupBy(final List<Long> groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public GitHubCreateProjectViewPayloadBuilder verticalGroupBy(final List<Long> verticalGroupBy) {
        this.verticalGroupBy = verticalGroupBy;
        return this;
    }

    public GitHubCreateProjectViewPayload build() {
        return new GitHubCreateProjectViewPayload(name, layout, filter, visibleFields, sortBy, groupBy, verticalGroupBy);
    }
}
