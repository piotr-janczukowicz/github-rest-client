package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubReviewPatGrantRequestsInBulkPayload(
        @Nullable List<Long> patRequestIds,
        GitHubOrganizationPatGrantReviewAction action,
        @Nullable OptionalNull<String> reason) {
    public GitHubReviewPatGrantRequestsInBulkPayload {
        patRequestIds = ListUtils.copy(requireSizeBetween(patRequestIds, 1, 100, "patRequestIds"));
        requireNonNull(action, "action");
        if (reason != null) {
            requireMaxLength(reason.value(), 1024, "reason");
        }
    }
}
