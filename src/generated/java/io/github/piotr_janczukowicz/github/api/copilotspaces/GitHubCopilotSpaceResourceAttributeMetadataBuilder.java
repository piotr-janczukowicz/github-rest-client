package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotSpaceResourceAttributeMetadataBuilder {

    private Long repositoryId;
    private String filePath;
    private String text;
    private String name;
    private Integer number;
    private Long copilotChatAttachmentId;
    private String mediaType;
    private String url;
    private Integer height;
    private Integer width;

    private GitHubCopilotSpaceResourceAttributeMetadataBuilder() {}

    public static GitHubCopilotSpaceResourceAttributeMetadataBuilder builder() {
        return new GitHubCopilotSpaceResourceAttributeMetadataBuilder();
    }

    public static GitHubCopilotSpaceResourceAttributeMetadataBuilder builder(final GitHubCopilotSpaceResourceAttributeMetadata from) {
        return new GitHubCopilotSpaceResourceAttributeMetadataBuilder()
                .repositoryId(from.repositoryId())
                .filePath(from.filePath())
                .text(from.text())
                .name(from.name())
                .number(from.number())
                .copilotChatAttachmentId(from.copilotChatAttachmentId())
                .mediaType(from.mediaType())
                .url(from.url())
                .height(from.height())
                .width(from.width());
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder copilotChatAttachmentId(final Long copilotChatAttachmentId) {
        this.copilotChatAttachmentId = copilotChatAttachmentId;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder mediaType(final String mediaType) {
        this.mediaType = mediaType;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder url(final String url) {
        this.url = url;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder height(final Integer height) {
        this.height = height;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadataBuilder width(final Integer width) {
        this.width = width;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeMetadata build() {
        return new GitHubCopilotSpaceResourceAttributeMetadata(repositoryId, filePath, text, name, number, copilotChatAttachmentId, mediaType, url, height, width);
    }
}
