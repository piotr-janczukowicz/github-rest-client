package io.github.piotr_janczukowicz.github.api.meta;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubApiOverviewDomains(
        @Nullable List<String> website,
        @Nullable List<String> codespaces,
        @Nullable List<String> copilot,
        @Nullable List<String> packages,
        @Nullable List<String> storage,
        @Nullable List<String> actions,
        @Nullable GitHubApiOverviewActionsInbound actionsInbound,
        @Nullable GitHubApiOverviewArtifactAttestations artifactAttestations) {}
