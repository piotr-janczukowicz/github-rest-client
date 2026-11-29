package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSelectedActions(
        @Nullable Boolean githubOwnedAllowed,
        @Nullable Boolean verifiedAllowed,
        @Nullable List<String> patternsAllowed) {
    public GitHubSelectedActions {
        patternsAllowed = ListUtils.copy(patternsAllowed);
    }
}
