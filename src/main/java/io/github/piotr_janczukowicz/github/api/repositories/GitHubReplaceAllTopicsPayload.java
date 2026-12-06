package io.github.piotr_janczukowicz.github.api.repositories;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubReplaceAllTopicsPayload(List<String> names) {
    public GitHubReplaceAllTopicsPayload {
        names = ListUtils.copyOf(names, "names");
    }
}
