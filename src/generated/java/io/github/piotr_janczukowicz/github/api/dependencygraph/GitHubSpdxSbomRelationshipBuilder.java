package io.github.piotr_janczukowicz.github.api.dependencygraph;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubSpdxSbomRelationshipBuilder {

    private String relationshipType;
    private String spdxElementId;
    private String relatedSpdxElement;

    private GitHubSpdxSbomRelationshipBuilder() {}

    public static GitHubSpdxSbomRelationshipBuilder builder() {
        return new GitHubSpdxSbomRelationshipBuilder();
    }

    public static GitHubSpdxSbomRelationshipBuilder builder(final GitHubSpdxSbomRelationship from) {
        return new GitHubSpdxSbomRelationshipBuilder()
                .relationshipType(from.relationshipType())
                .spdxElementId(from.spdxElementId())
                .relatedSpdxElement(from.relatedSpdxElement());
    }

    public GitHubSpdxSbomRelationshipBuilder relationshipType(final String relationshipType) {
        this.relationshipType = relationshipType;
        return this;
    }

    public GitHubSpdxSbomRelationshipBuilder spdxElementId(final String spdxElementId) {
        this.spdxElementId = spdxElementId;
        return this;
    }

    public GitHubSpdxSbomRelationshipBuilder relatedSpdxElement(final String relatedSpdxElement) {
        this.relatedSpdxElement = relatedSpdxElement;
        return this;
    }

    public GitHubSpdxSbomRelationship build() {
        return new GitHubSpdxSbomRelationship(relationshipType, spdxElementId, relatedSpdxElement);
    }
}
