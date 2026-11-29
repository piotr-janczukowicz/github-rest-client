package io.github.piotr_janczukowicz.github.api.issues;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetIssueFieldValueTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubSetIssueFieldValueBuilder builder = GitHubSetIssueFieldValueBuilder.builder(
                        IssuesCatalogFixtures.setIssueFieldValue())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
