package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubGlobalHookWithoutSecret(
        @Nullable String type,
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean active,
        @Nullable List<String> events,
        @Nullable GitHubGlobalHookWithoutSecretConfig config,

        @Nullable Instant updatedAt,

        @Nullable Instant createdAt,

        @Nullable String url,
        @Nullable String pingUrl) {}
