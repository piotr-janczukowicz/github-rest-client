package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubActionsCacheList(int totalCount, List<GitHubActionsCache> actionsCaches) {
    public GitHubActionsCacheList {
        requireNonNull(actionsCaches, "actionsCaches");
    }
}
