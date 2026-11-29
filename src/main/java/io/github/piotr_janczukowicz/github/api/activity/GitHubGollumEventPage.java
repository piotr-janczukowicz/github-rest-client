package io.github.piotr_janczukowicz.github.api.activity;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubGollumEventPage(
        @Nullable String pageName,
        @Nullable String title,
        @Nullable String summary,
        @Nullable String action,
        @Nullable String sha,
        @Nullable String htmlUrl) {}
