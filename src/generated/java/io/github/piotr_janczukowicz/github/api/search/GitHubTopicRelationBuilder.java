package io.github.piotr_janczukowicz.github.api.search;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubTopicRelationBuilder {

    private Long id;
    private String name;
    private Long topicId;
    private String relationType;

    private GitHubTopicRelationBuilder() {}

    public static GitHubTopicRelationBuilder builder() {
        return new GitHubTopicRelationBuilder();
    }

    public static GitHubTopicRelationBuilder builder(final GitHubTopicRelation from) {
        return new GitHubTopicRelationBuilder()
                .id(from.id())
                .name(from.name())
                .topicId(from.topicId())
                .relationType(from.relationType());
    }

    public GitHubTopicRelationBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubTopicRelationBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubTopicRelationBuilder topicId(final Long topicId) {
        this.topicId = topicId;
        return this;
    }

    public GitHubTopicRelationBuilder relationType(final String relationType) {
        this.relationType = relationType;
        return this;
    }

    public GitHubTopicRelation build() {
        return new GitHubTopicRelation(id, name, topicId, relationType);
    }
}
