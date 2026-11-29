package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateIssueFieldOptionTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateIssueFieldOptionBuilder builder = GitHubCreateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldOption())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenColorIsNull() {
        final GitHubCreateIssueFieldOptionBuilder builder = GitHubCreateIssueFieldOptionBuilder.builder(
                        OrganizationsCatalogFixtures.createIssueFieldOption())
                .color(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("color");
    }
}
