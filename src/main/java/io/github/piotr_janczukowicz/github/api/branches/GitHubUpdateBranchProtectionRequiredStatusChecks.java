package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateBranchProtectionRequiredStatusChecks(
        boolean strict,
        @Deprecated List<String> contexts,
        @Nullable List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks) {
    public GitHubUpdateBranchProtectionRequiredStatusChecks {
        contexts = ListUtils.copyOf(contexts, "contexts");
        checks = ListUtils.copy(checks);
    }
}
