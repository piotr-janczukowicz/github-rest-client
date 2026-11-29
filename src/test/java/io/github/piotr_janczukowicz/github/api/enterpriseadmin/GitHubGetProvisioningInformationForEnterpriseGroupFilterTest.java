package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetProvisioningInformationForEnterpriseGroupFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetProvisioningInformationForEnterpriseGroupFilter filter =
                GitHubGetProvisioningInformationForEnterpriseGroupFilterBuilder.builder()
                        .excludedAttributes("members")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("excludedAttributes", "members"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetProvisioningInformationForEnterpriseGroupFilter filter =
                GitHubGetProvisioningInformationForEnterpriseGroupFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
