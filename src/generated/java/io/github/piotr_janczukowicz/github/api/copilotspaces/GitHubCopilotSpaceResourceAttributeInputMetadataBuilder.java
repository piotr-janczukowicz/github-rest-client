package io.github.piotr_janczukowicz.github.api.copilotspaces;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitHubCopilotSpaceResourceAttributeInputMetadataBuilder {

    private Long repositoryId;
    private String filePath;
    private String text;
    private String name;
    private Integer number;

    private GitHubCopilotSpaceResourceAttributeInputMetadataBuilder() {}

    public static GitHubCopilotSpaceResourceAttributeInputMetadataBuilder builder() {
        return new GitHubCopilotSpaceResourceAttributeInputMetadataBuilder();
    }

    public static GitHubCopilotSpaceResourceAttributeInputMetadataBuilder builder(final GitHubCopilotSpaceResourceAttributeInputMetadata from) {
        return new GitHubCopilotSpaceResourceAttributeInputMetadataBuilder()
                .repositoryId(from.repositoryId())
                .filePath(from.filePath())
                .text(from.text())
                .name(from.name())
                .number(from.number());
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadataBuilder repositoryId(final Long repositoryId) {
        this.repositoryId = repositoryId;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadataBuilder filePath(final String filePath) {
        this.filePath = filePath;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadataBuilder text(final String text) {
        this.text = text;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadataBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadataBuilder number(final Integer number) {
        this.number = number;
        return this;
    }

    public GitHubCopilotSpaceResourceAttributeInputMetadata build() {
        return new GitHubCopilotSpaceResourceAttributeInputMetadata(repositoryId, filePath, text, name, number);
    }
}
