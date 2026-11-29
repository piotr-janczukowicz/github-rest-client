package io.github.piotr_janczukowicz.github.api.branches;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateStatusCheckProtectionPayload(
        @Nullable Boolean strict,
        @Deprecated @Nullable List<String> contexts,
        @Nullable List<GitHubUpdateBranchProtectionRequiredStatusCheck> checks) {
    public GitHubUpdateStatusCheckProtectionPayload {
        contexts = ListUtils.copy(contexts);
        checks = ListUtils.copy(checks);
    }
}
