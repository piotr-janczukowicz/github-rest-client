package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRepositoryRulesetBypassActor(
        @Nullable OptionalNull<Long> actorId,
        GitHubRepositoryRulesetBypassActorType actorType,
        @Nullable GitHubRepositoryRulesetBypassMode bypassMode) {
    public GitHubRepositoryRulesetBypassActor {
        requireNonNull(actorType, "actorType");
    }
}
