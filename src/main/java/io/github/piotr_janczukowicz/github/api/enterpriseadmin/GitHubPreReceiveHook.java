package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
public record GitHubPreReceiveHook(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String enforcement,
        @Nullable String script,
        @Nullable GitHubPreReceiveHookScriptRepository scriptRepository,
        @Nullable GitHubPreReceiveHookEnvironment environment,
        @Nullable Boolean allowDownstreamConfiguration) {}
