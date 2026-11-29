package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
public record GitHubGetGithubAdvancedSecurityBillingGheFilter(
        @Nullable GitHubAdvancedSecurityProduct advancedSecurityProduct) {
    public static GitHubGetGithubAdvancedSecurityBillingGheFilter empty() {
        return GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("advanced_security_product", advancedSecurityProduct, GitHubAdvancedSecurityProduct::value)
                .build();
    }
}
