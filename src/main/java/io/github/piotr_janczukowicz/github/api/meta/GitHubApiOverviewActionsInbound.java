package io.github.piotr_janczukowicz.github.api.meta;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubApiOverviewActionsInbound(
        @Nullable List<String> fullDomains, @Nullable List<String> wildcardDomains) {}
