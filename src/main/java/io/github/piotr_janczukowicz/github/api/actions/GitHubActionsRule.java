package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.github.api.GhesVersions;

@JsonSubTypes({
    @JsonSubTypes.Type(value = GitHubActionsRuleRestrictActionsActors.class, name = "restrict_actions_actors"),
    @JsonSubTypes.Type(value = GitHubActionsRuleRestrictActionEvents.class, name = "restrict_action_events"),
    @JsonSubTypes.Type(value = GitHubActionsRuleRequireLockfile.class, name = "require_lockfile")
})
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "type",
        visible = true,
        defaultImpl = GitHubActionsRuleUnknown.class)
@GhesVersions(since = "3.23")
public sealed interface GitHubActionsRule
        permits GitHubActionsRuleRestrictActionsActors,
                GitHubActionsRuleRestrictActionEvents,
                GitHubActionsRuleRequireLockfile,
                GitHubActionsRuleUnknown {}
