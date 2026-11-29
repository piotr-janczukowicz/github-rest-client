package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSimpleCommitPersonTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubSimpleCommitPersonBuilder builder = GitHubSimpleCommitPersonBuilder.builder(
                        CommonCatalogFixtures.simpleCommitPerson())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenEmailIsNull() {
        final GitHubSimpleCommitPersonBuilder builder = GitHubSimpleCommitPersonBuilder.builder(
                        CommonCatalogFixtures.simpleCommitPerson())
                .email(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("email");
    }
}
