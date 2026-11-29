package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueReferenceIssueTypeTest {

    @Test
    void constructor_shouldRefuseNull_whenNodeIdIsNull() {
        final GitHubIssueReferenceIssueTypeBuilder builder = GitHubIssueReferenceIssueTypeBuilder.builder(
                        IssuesCatalogFixtures.issueReferenceIssueType())
                .nodeId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("nodeId");
    }

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubIssueReferenceIssueTypeBuilder builder = GitHubIssueReferenceIssueTypeBuilder.builder(
                        IssuesCatalogFixtures.issueReferenceIssueType())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }
}
