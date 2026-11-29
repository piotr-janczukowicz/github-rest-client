package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubOidcCustomSub(
        List<String> includeClaimKeys, @Nullable Boolean useImmutableSubject) {
    public GitHubOidcCustomSub {
        requireNonNull(includeClaimKeys, "includeClaimKeys");
    }
}
