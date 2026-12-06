package io.github.piotr_janczukowicz.github.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitHubProjectFieldBuilder {

    private long id;
    private Long issueFieldId;
    private String nodeId;
    private String projectUrl;
    private String name;
    private GitHubProjectFieldDataType dataType;
    private List<GitHubProjectSingleSelectOption> options;
    private GitHubProjectFieldConfiguration configuration;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubProjectFieldBuilder() {}

    public static GitHubProjectFieldBuilder builder() {
        return new GitHubProjectFieldBuilder();
    }

    public static GitHubProjectFieldBuilder builder(final GitHubProjectField from) {
        return new GitHubProjectFieldBuilder()
                .id(from.id())
                .issueFieldId(from.issueFieldId())
                .nodeId(from.nodeId())
                .projectUrl(from.projectUrl())
                .name(from.name())
                .dataType(from.dataType())
                .options(from.options())
                .configuration(from.configuration())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubProjectFieldBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubProjectFieldBuilder issueFieldId(final Long issueFieldId) {
        this.issueFieldId = issueFieldId;
        return this;
    }

    public GitHubProjectFieldBuilder nodeId(final String nodeId) {
        this.nodeId = nodeId;
        return this;
    }

    public GitHubProjectFieldBuilder projectUrl(final String projectUrl) {
        this.projectUrl = projectUrl;
        return this;
    }

    public GitHubProjectFieldBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubProjectFieldBuilder dataType(final GitHubProjectFieldDataType dataType) {
        this.dataType = dataType;
        return this;
    }

    public GitHubProjectFieldBuilder options(final List<GitHubProjectSingleSelectOption> options) {
        this.options = options;
        return this;
    }

    public GitHubProjectFieldBuilder configuration(final GitHubProjectFieldConfiguration configuration) {
        this.configuration = configuration;
        return this;
    }

    public GitHubProjectFieldBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubProjectFieldBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubProjectField build() {
        return new GitHubProjectField(id, issueFieldId, nodeId, projectUrl, name, dataType, options, configuration, createdAt, updatedAt);
    }
}
