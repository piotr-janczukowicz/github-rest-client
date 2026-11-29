package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubDetachConfigurationPayload(List<Long> selectedRepositoryIds) {
    public GitHubDetachConfigurationPayload {
        selectedRepositoryIds = ListUtils.copyOf(
                requireSizeBetween(selectedRepositoryIds, 1, 250, "selectedRepositoryIds"), "selectedRepositoryIds");
    }
}
