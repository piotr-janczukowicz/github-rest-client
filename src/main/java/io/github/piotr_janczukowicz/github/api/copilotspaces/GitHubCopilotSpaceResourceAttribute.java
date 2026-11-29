package io.github.piotr_janczukowicz.github.api.copilotspaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubCopilotSpaceResourceAttribute(
        @Nullable Long id,
        @Nullable GitHubCopilotSpaceResourceType resourceType,
        @Nullable Long copilotChatAttachmentId,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable GitHubCopilotSpaceResourceAttributeMetadata metadata) {}
