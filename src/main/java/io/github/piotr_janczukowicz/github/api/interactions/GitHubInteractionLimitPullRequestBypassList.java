package io.github.piotr_janczukowicz.github.api.interactions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
public record GitHubInteractionLimitPullRequestBypassList(List<String> users) {
    public GitHubInteractionLimitPullRequestBypassList {
        users = ListUtils.copyOf(users, "users");
    }
}
