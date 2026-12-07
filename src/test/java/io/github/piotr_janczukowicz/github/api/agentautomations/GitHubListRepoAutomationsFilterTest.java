package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListRepoAutomationsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListRepoAutomationsFilter filter = GitHubListRepoAutomationsFilterBuilder.builder()
                .type(GitHubAutomationListType.PERSONAL)
                .tagId("tag_id")
                .isTagMembershipIncluded(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("type", "personal"),
                        Map.entry("tag_id", "tag_id"),
                        Map.entry("is_tag_membership_included", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitHubListRepoAutomationsFilter filter = GitHubListRepoAutomationsFilterBuilder.builder()
                .type(GitHubAutomationListType.PERSONAL)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("type", "personal"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitHubListRepoAutomationsFilter filter = GitHubListRepoAutomationsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
