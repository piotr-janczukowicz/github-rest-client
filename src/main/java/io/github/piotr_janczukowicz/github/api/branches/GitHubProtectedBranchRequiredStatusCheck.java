package io.github.piotr_janczukowicz.github.api.branches;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitHubProtectedBranchRequiredStatusCheck(
        @Nullable String url,
        @Nullable String enforcementLevel,
        List<String> contexts,
        List<GitHubStatusCheckPolicyCheck> checks,
        @Nullable String contextsUrl,
        @Nullable Boolean strict) {
    public GitHubProtectedBranchRequiredStatusCheck {
        requireNonNull(contexts, "contexts");
        requireNonNull(checks, "checks");
    }
}
