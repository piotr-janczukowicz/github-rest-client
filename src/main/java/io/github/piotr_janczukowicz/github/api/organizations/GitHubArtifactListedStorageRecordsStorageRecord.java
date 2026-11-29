package io.github.piotr_janczukowicz.github.api.organizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubArtifactListedStorageRecordsStorageRecord(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String digest,
        @Nullable String artifactUrl,
        @Nullable String registryUrl,
        @Nullable String repository,
        @Nullable String status,

        @Nullable Instant createdAt,

        @Nullable Instant updatedAt) {}
