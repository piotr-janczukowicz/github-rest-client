package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubStatusCheckPolicy(
        String url,
        boolean strict,
        List<String> contexts,
        List<GitHubStatusCheckPolicyCheck> checks,
        String contextsUrl) {
    public GitHubStatusCheckPolicy {
        requireNonNull(url, "url");
        requireNonNull(contexts, "contexts");
        requireNonNull(checks, "checks");
        requireNonNull(contextsUrl, "contextsUrl");
    }
}
