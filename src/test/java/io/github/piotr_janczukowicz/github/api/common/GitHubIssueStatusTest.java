package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueStatusTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubIssueStatusBuilder builder = GitHubIssueStatusBuilder.builder(CommonCatalogFixtures.issueStatus())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenCategoryIsNull() {
        final GitHubIssueStatusBuilder builder = GitHubIssueStatusBuilder.builder(CommonCatalogFixtures.issueStatus())
                .category(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("category");
    }
}
