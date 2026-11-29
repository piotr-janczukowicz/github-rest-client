package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubPreReceiveHookEnvironment(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String imageUrl,
        @Nullable String url,
        @Nullable String htmlUrl,
        @Nullable Boolean defaultEnvironment,

        @Nullable Instant createdAt,

        @Nullable Integer hooksCount,
        @Nullable GitHubPreReceiveHookEnvironmentDownload download) {}
