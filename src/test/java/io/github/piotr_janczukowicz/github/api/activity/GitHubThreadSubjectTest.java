package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubThreadSubjectTest {

    @Test
    void constructor_shouldRefuseNull_whenTitleIsNull() {
        final GitHubThreadSubjectBuilder builder = GitHubThreadSubjectBuilder.builder(
                        ActivityCatalogFixtures.threadSubject())
                .title(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("title");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubThreadSubjectBuilder builder = GitHubThreadSubjectBuilder.builder(
                        ActivityCatalogFixtures.threadSubject())
                .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
