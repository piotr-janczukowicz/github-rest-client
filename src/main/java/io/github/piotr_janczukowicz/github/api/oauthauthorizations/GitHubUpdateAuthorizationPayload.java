package io.github.piotr_janczukowicz.github.api.oauthauthorizations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHES)
@RecordBuilder
@Deprecated
public record GitHubUpdateAuthorizationPayload(
        @Nullable OptionalNull<List<String>> scopes,
        @Nullable List<String> addScopes,
        @Nullable List<String> removeScopes,
        @Nullable String note,
        @Nullable String noteUrl,
        @Nullable String fingerprint) {
    public GitHubUpdateAuthorizationPayload {
        if (scopes != null && scopes.value() != null) {
            scopes = OptionalNull.of(ListUtils.copyOf(scopes.value(), "scopes"));
        }
        addScopes = ListUtils.copy(addScopes);
        removeScopes = ListUtils.copy(removeScopes);
    }
}
