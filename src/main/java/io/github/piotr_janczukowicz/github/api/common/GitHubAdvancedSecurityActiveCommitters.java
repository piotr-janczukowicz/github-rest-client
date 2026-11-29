package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubAdvancedSecurityActiveCommitters(
        @Nullable Integer totalAdvancedSecurityCommitters,
        @Nullable Integer totalCount,
        @Nullable Integer maximumAdvancedSecurityCommitters,
        @Nullable Integer purchasedAdvancedSecurityCommitters,
        List<GitHubAdvancedSecurityActiveCommittersRepository> repositories) {
    public GitHubAdvancedSecurityActiveCommitters {
        requireNonNull(repositories, "repositories");
    }
}
