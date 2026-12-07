package io.github.piotr_janczukowicz.github.api.agentautomations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteRepoAutomationTagFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenExpectedTagVersionIsNull() {
        final GitHubDeleteRepoAutomationTagFilterBuilder builder = GitHubDeleteRepoAutomationTagFilterBuilder.builder(
                        GitHubDeleteRepoAutomationTagFilterBuilder.builder()
                                .expectedTagVersion("expected_tag_version")
                                .build())
                .expectedTagVersion(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("expectedTagVersion");
    }

    @Test
    void constructor_shouldRefuseBlank_whenExpectedTagVersionIsBlank() {
        final GitHubDeleteRepoAutomationTagFilterBuilder builder = GitHubDeleteRepoAutomationTagFilterBuilder.builder(
                        GitHubDeleteRepoAutomationTagFilterBuilder.builder()
                                .expectedTagVersion("expected_tag_version")
                                .build())
                .expectedTagVersion(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("expectedTagVersion");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubDeleteRepoAutomationTagFilter filter = GitHubDeleteRepoAutomationTagFilterBuilder.builder()
                .expectedTagVersion("expected_tag_version")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("expected_tag_version", "expected_tag_version"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubDeleteRepoAutomationTagFilter filter =
                GitHubDeleteRepoAutomationTagFilter.of("expected_tag_version");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("expected_tag_version", "expected_tag_version"));
    }
}
