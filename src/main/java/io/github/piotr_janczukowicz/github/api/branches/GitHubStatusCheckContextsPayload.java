package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubStatusCheckContextsPayload(List<String> contexts) {
    public GitHubStatusCheckContextsPayload {
        contexts = ListUtils.copyOf(contexts, "contexts");
    }
}
