package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.Map;

@Generated
public final class GitHubCopilotSpaceResourceBuilder {

    private long id;
    private GitHubCopilotSpaceResourceType resourceType;
    private Long copilotChatAttachmentId;
    private Map<String, Object> metadata;
    private Instant createdAt;
    private Instant updatedAt;

    private GitHubCopilotSpaceResourceBuilder() {}

    public static GitHubCopilotSpaceResourceBuilder builder() {
        return new GitHubCopilotSpaceResourceBuilder();
    }

    public static GitHubCopilotSpaceResourceBuilder builder(final GitHubCopilotSpaceResource from) {
        return new GitHubCopilotSpaceResourceBuilder()
                .id(from.id())
                .resourceType(from.resourceType())
                .copilotChatAttachmentId(from.copilotChatAttachmentId())
                .metadata(from.metadata())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitHubCopilotSpaceResourceBuilder id(final long id) {
        this.id = id;
        return this;
    }

    public GitHubCopilotSpaceResourceBuilder resourceType(final GitHubCopilotSpaceResourceType resourceType) {
        this.resourceType = resourceType;
        return this;
    }

    public GitHubCopilotSpaceResourceBuilder copilotChatAttachmentId(final Long copilotChatAttachmentId) {
        this.copilotChatAttachmentId = copilotChatAttachmentId;
        return this;
    }

    public GitHubCopilotSpaceResourceBuilder metadata(final Map<String, Object> metadata) {
        this.metadata = metadata;
        return this;
    }

    public GitHubCopilotSpaceResourceBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitHubCopilotSpaceResourceBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitHubCopilotSpaceResource build() {
        return new GitHubCopilotSpaceResource(id, resourceType, copilotChatAttachmentId, metadata, createdAt, updatedAt);
    }
}
