package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueEventMilestoneTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubIssueEventMilestoneBuilder builder = GitHubIssueEventMilestoneBuilder.builder(
                        IssuesCatalogFixtures.issueEventMilestone())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }
}
