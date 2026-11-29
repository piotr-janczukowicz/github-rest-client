package io.github.piotr_janczukowicz.github.api.activity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMemberEventTest {

    @Test
    void constructor_shouldRefuseNull_whenActionIsNull() {
        final GitHubMemberEventBuilder builder = GitHubMemberEventBuilder.builder(ActivityCatalogFixtures.memberEvent())
                .action(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("action");
    }

    @Test
    void constructor_shouldRefuseNull_whenMemberIsNull() {
        final GitHubMemberEventBuilder builder = GitHubMemberEventBuilder.builder(ActivityCatalogFixtures.memberEvent())
                .member(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("member");
    }
}
