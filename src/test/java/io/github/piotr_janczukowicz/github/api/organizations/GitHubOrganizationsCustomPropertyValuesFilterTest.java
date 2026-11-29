package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsCustomPropertyValuesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubOrganizationsCustomPropertyValuesFilter filter =
                GitHubOrganizationsCustomPropertyValuesFilterBuilder.builder()
                        .repositoryQuery("repository_query")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("repository_query", "repository_query"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubOrganizationsCustomPropertyValuesFilter filter =
                GitHubOrganizationsCustomPropertyValuesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
