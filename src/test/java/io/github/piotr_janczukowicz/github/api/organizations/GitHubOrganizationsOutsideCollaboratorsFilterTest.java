package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsOutsideCollaboratorsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubOrganizationsOutsideCollaboratorsFilter filter =
                GitHubOrganizationsOutsideCollaboratorsFilterBuilder.builder()
                        .filter(GitHubOrganizationOutsideCollaboratorsKind.TWO_FA_DISABLED)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "2fa_disabled"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubOrganizationsOutsideCollaboratorsFilter filter =
                GitHubOrganizationsOutsideCollaboratorsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
