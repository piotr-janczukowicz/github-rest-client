package io.github.piotr_janczukowicz.github.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubUserContext(List<GitHubUserContextItem> contexts) {
    public GitHubUserContext {
        requireNonNull(contexts, "contexts");
    }
}
