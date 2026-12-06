package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitHubCopilotSpaceResourceAttributeBuilder {

    private Long id;
    private GitHubCopilotSpaceResourceType resourceType;
    private Long copilotChatAttachmentId;
    private Instant createdAt;
    private Instant updatedAt;
    private GitHubCopilotSpaceResourceAttributeMetadata metadata;

    private GitHubCopilotSpaceResourceAttributeBuilder() {}

    public static GitHubCopilotSpaceResourceAttributeBuilder builder() {
        return new GitHubCopilotSpaceResourceAttributeBuilder();
    }

    public static GitHubCopilotSpaceResourceAttributeBuilder builder(final GitHubCopilotSpaceResourceAttribute from) {
        return new GitHubCopilotSpaceResourceAttributeBuilder()
                .id(from.id())
                .resourceType(from.resourceType())
                .copilotChatAttachmentId(from.copilotChatAttachmentId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .metadata(from.metadata());
    }

    public GitHubCopilotSpaceResourceAttributeBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeBuilder resourceType(final GitHubCopilotSpaceResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeBuilder copilotChatAttachmentId(final Long copilotChatAttachmentId) {
        this.copilotChatAttachmentId = copilotChatAttachmentId;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeBuilder metadata(final GitHubCopilotSpaceResourceAttributeMetadata metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubCopilotSpaceResourceAttribute build() {
        return new GitHubCopilotSpaceResourceAttribute(id, resourceType, copilotChatAttachmentId, createdAt, updatedAt, metadata);
    }
}
