package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubFileCommitContentLinks(
        @Nullable String self,
        @Nullable String git,
        @Nullable String html) {}
