package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubAttachConfigurationPayload(
        GitHubAttachConfigurationScope scope, @Nullable List<Long> selectedRepositoryIds) {
    public GitHubAttachConfigurationPayload {
        requireNonNull(scope, "scope");
        selectedRepositoryIds = ListUtils.copy(selectedRepositoryIds);
    }
}
