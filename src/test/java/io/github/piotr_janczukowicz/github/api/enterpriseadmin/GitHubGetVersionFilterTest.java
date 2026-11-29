package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGetVersionFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubGetVersionFilter filter = GitHubGetVersionFilterBuilder.builder()
                .uuid("uuid")
                .clusterRoles("cluster_roles")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("uuid", "uuid"), Map.entry("cluster_roles", "cluster_roles"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubGetVersionFilter filter =
                GitHubGetVersionFilterBuilder.builder().uuid("uuid").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("uuid", "uuid"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubGetVersionFilter filter = GitHubGetVersionFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
