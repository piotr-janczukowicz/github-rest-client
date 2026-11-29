package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubCreateEnterpriseTokenInventoryExportPayload(
        @Nullable List<String> tokenTypes,
        @Nullable GitHubCreateEnterpriseTokenInventoryExportAuthorizationState authorizationState,
        @Nullable String owner,
        @Nullable String organization,
        @Nullable String application) {
    public GitHubCreateEnterpriseTokenInventoryExportPayload {
        tokenTypes = ListUtils.copy(tokenTypes);
    }
}
