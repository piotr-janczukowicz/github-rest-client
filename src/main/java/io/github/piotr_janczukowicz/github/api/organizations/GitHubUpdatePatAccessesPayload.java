package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdatePatAccessesPayload(GitHubOrganizationPatAccessUpdateAction action, List<Long> patIds) {
    public GitHubUpdatePatAccessesPayload {
        requireNonNull(action, "action");
        patIds = ListUtils.copyOf(requireSizeBetween(patIds, 1, 100, "patIds"), "patIds");
    }
}
