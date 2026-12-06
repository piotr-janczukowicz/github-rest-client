package io.github.piotr_janczukowicz.github.api.gitdatabase;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubCreateCommitCommitter(
        @Nullable String name,
        @Nullable String email,
        @Nullable Instant date) {}
