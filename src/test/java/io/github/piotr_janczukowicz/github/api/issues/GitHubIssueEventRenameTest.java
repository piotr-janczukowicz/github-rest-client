package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueEventRenameTest {

    @Test
    void constructor_shouldRefuseNull_whenFromIsNull() {
        final GitHubIssueEventRenameBuilder builder = GitHubIssueEventRenameBuilder.builder(
                        IssuesCatalogFixtures.issueEventRename())
                .from(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("from");
    }

    @Test
    void constructor_shouldRefuseNull_whenToIsNull() {
        final GitHubIssueEventRenameBuilder builder = GitHubIssueEventRenameBuilder.builder(
                        IssuesCatalogFixtures.issueEventRename())
                .to(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("to");
    }
}
