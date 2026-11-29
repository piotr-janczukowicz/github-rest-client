package io.github.piotr_janczukowicz.github.api.billing;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetGithubAdvancedSecurityBillingOrgFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetGithubAdvancedSecurityBillingOrgFilter filter =
                GitHubGetGithubAdvancedSecurityBillingOrgFilterBuilder.builder()
                        .advancedSecurityProduct(GitHubGetAdvancedSecurityBillingOrgProduct.CODE_SECURITY)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("advanced_security_product", "code_security"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetGithubAdvancedSecurityBillingOrgFilter filter =
                GitHubGetGithubAdvancedSecurityBillingOrgFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
