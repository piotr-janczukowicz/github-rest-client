package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubAdvancedSecurityActiveCommittersRepository(
        String name,
        int advancedSecurityCommitters,
        List<GitHubAdvancedSecurityActiveCommittersUser> advancedSecurityCommittersBreakdown) {
    public GitHubAdvancedSecurityActiveCommittersRepository {
        requireNonNull(name, "name");
        requireNonNull(advancedSecurityCommittersBreakdown, "advancedSecurityCommittersBreakdown");
    }
}
