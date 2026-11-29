package io.github.piotr_janczukowicz.github.api.billing;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
@RecordBuilder
public record GitHubGetGithubAdvancedSecurityBillingOrgFilter(
        @Nullable GitHubGetAdvancedSecurityBillingOrgProduct advancedSecurityProduct) {
    public static GitHubGetGithubAdvancedSecurityBillingOrgFilter empty() {
        return GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value(
                        "advanced_security_product",
                        advancedSecurityProduct,
                        GitHubGetAdvancedSecurityBillingOrgProduct::value)
                .build();
    }
}
