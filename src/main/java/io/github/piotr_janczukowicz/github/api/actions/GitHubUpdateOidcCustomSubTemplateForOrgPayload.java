package io.github.piotr_janczukowicz.github.api.actions;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubUpdateOidcCustomSubTemplateForOrgPayload(
        @Nullable List<String> includeClaimKeys, @Nullable Boolean useImmutableSubject) {
    public GitHubUpdateOidcCustomSubTemplateForOrgPayload {
        includeClaimKeys = ListUtils.copy(includeClaimKeys);
    }
}
