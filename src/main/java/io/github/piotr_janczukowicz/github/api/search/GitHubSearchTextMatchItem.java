package io.github.piotr_janczukowicz.github.api.search;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSearchTextMatchItem(
        @Nullable String objectUrl,
        @Nullable String objectType,
        @Nullable String property,
        @Nullable String fragment,
        @Nullable List<GitHubSearchTextMatch> matches) {}
