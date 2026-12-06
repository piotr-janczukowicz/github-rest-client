package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubProjectViewBuilder {

    private long id;
    private int number;
    private String name;
    private GitHubProjectViewLayout layout;
    private String nodeId;
    private String projectUrl;
    private String htmlUrl;
    private GitHubSimpleUser creator;
    private Instant createdAt;
    private Instant updatedAt;
    private String filter;
    private List<Long> visibleFields;
    private List<GitHubProjectViewSort> sortBy;
    private List<Long> groupBy;
    private List<Long> verticalGroupBy;

    private GitHubProjectViewBuilder() {}

    public static GitHubProjectViewBuilder builder() {
        return new GitHubProjectViewBuilder();
    }

    public static GitHubProjectViewBuilder builder(final GitHubProjectView from) {
        return new GitHubProjectViewBuilder()
                .id(from.id())
                .number(from.number())
                .name(from.name())
                .layout(from.layout())
                .nodeId(from.nodeId())
                .projectUrl(from.projectUrl())
                .htmlUrl(from.htmlUrl())
                .creator(from.creator())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .filter(from.filter())
                .visibleFields(from.visibleFields())
                .sortBy(from.sortBy())
                .groupBy(from.groupBy())
                .verticalGroupBy(from.verticalGroupBy());
    }

    public GitHubProjectViewBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectViewBuilder number(final int number) {
        this.number = number;
        return this;
    }

    public GitHubProjectViewBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubProjectViewBuilder layout(final GitHubProjectViewLayout layout) {
        this.layout = layout;
        return this;
    }

    public GitHubProjectViewBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectViewBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubProjectViewBuilder htmlUrl(final String htmlUrl) {
        this.htmlUrl = htmlUrl;
        return this;
    }

    public GitHubProjectViewBuilder creator(final GitHubSimpleUser creator) {
        this.creator = creator;
        return this;
    }

    public GitHubProjectViewBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectViewBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectViewBuilder filter(final String filter) {
        this.filter = filter;
        return this;
    }

    public GitHubProjectViewBuilder visibleFields(final List<Long> visibleFields) {
        this.visibleFields = visibleFields;
        return this;
    }

    public GitHubProjectViewBuilder sortBy(final List<GitHubProjectViewSort> sortBy) {
        this.sortBy = sortBy;
        return this;
    }

    public GitHubProjectViewBuilder groupBy(final List<Long> groupBy) {
        this.groupBy = groupBy;
        return this;
    }

    public GitHubProjectViewBuilder verticalGroupBy(final List<Long> verticalGroupBy) {
        this.verticalGroupBy = verticalGroupBy;
        return this;
    }

    public GitHubProjectView build() {
        return new GitHubProjectView(id, number, name, layout, nodeId, projectUrl, htmlUrl, creator, createdAt, updatedAt, filter, visibleFields, sortBy, groupBy, verticalGroupBy);
    }
}
