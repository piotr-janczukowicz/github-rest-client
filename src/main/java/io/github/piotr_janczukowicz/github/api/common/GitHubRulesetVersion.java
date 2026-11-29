package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRulesetVersion(long versionId, GitHubRulesetVersionActor actor, Instant updatedAt) {
    public GitHubRulesetVersion {
        requireNonNull(actor, "actor");
        requireNonNull(updatedAt, "updatedAt");
    }
}
