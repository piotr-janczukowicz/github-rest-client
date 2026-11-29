package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsMembersFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubOrganizationsMembersFilter filter = GitHubOrganizationsMembersFilterBuilder.builder()
                .filter(GitHubOrganizationMembersKind.TWO_FA_DISABLED)
                .role(GitHubOrganizationMembersListRole.ALL)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "2fa_disabled"), Map.entry("role", "all"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubOrganizationsMembersFilter filter = GitHubOrganizationsMembersFilterBuilder.builder()
                .filter(GitHubOrganizationMembersKind.TWO_FA_DISABLED)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("filter", "2fa_disabled"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubOrganizationsMembersFilter filter = GitHubOrganizationsMembersFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
