package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubSetSelfHostedRunnersInGroupForOrgPayload(List<Long> runners) {
    public GitHubSetSelfHostedRunnersInGroupForOrgPayload {
        runners = ListUtils.copyOf(runners, "runners");
    }
}
