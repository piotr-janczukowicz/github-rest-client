package io.github.piotr_janczukowicz.github.api.interactions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubInteractionLimitPullRequestBypassListTest {

    @Test
    void constructor_shouldRefuseNull_whenUsersIsNull() {
        final GitHubInteractionLimitPullRequestBypassListBuilder builder =
                GitHubInteractionLimitPullRequestBypassListBuilder.builder(
                                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList())
                        .users(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("users");
    }

    @Test
    void constructor_shouldCopyUsers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubInteractionLimitPullRequestBypassList value =
                GitHubInteractionLimitPullRequestBypassListBuilder.builder(
                                InteractionsCatalogFixtures.interactionLimitPullRequestBypassList())
                        .users(source)
                        .build();

        source.clear();

        assertThat(value.users()).isEqualTo(List.of("item-0"));
    }
}
