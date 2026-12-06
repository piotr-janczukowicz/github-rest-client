package io.github.piotr_janczukowicz.github.api.projects;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubProjectFieldSingleSelectOption(
        @Nullable String name,
        @Nullable GitHubProjectFieldSingleSelectColor color,
        @Nullable String description) {}
