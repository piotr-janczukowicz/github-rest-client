package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubFileCommitResultVerification(
        @Nullable Boolean verified,
        @Nullable String reason,
        @Nullable String signature,
        @Nullable String payload,

        @Nullable Instant verifiedAt) {}
