package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubTransferPayload(
        String newOwner, @Nullable String newName, @Nullable List<Long> teamIds) {
    public GitHubTransferPayload {
        requireNonNull(newOwner, "newOwner");
        teamIds = ListUtils.copy(teamIds);
    }
}
