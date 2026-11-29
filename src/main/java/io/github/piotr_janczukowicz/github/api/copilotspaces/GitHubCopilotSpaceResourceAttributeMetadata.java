package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotSpaceResourceAttributeMetadata(
        @Nullable Long repositoryId,
        @Nullable String filePath,
        @Nullable String text,
        @Nullable String name,
        @Nullable Integer number,
        @Nullable Long copilotChatAttachmentId,
        @Nullable String mediaType,
        @Nullable String url,
        @Nullable Integer height,
        @Nullable Integer width) {}
