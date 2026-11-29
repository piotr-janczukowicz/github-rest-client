package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetGithubAdvancedSecurityBillingGheFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetGithubAdvancedSecurityBillingGheFilter filter =
                GitHubGetGithubAdvancedSecurityBillingGheFilterBuilder.builder()
                        .advancedSecurityProduct(GitHubAdvancedSecurityProduct.CODE_SECURITY)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("advanced_security_product", "code_security"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetGithubAdvancedSecurityBillingGheFilter filter =
                GitHubGetGithubAdvancedSecurityBillingGheFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
