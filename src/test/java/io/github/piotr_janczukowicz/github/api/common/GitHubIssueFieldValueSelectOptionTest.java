package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubIssueFieldValueSelectOptionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubIssueFieldValueSelectOptionBuilder builder = GitHubIssueFieldValueSelectOptionBuilder.builder(
                        CommonCatalogFixtures.issueFieldValueSelectOption())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitHubIssueFieldValueSelectOptionBuilder builder = GitHubIssueFieldValueSelectOptionBuilder.builder(
                        CommonCatalogFixtures.issueFieldValueSelectOption())
                .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }
}
