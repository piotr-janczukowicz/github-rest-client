package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalGroupsGroupTest {

    @Test
    void constructor_shouldRefuseNull_whenGroupNameIsNull() {
        final GitHubExternalGroupsGroupBuilder builder = GitHubExternalGroupsGroupBuilder.builder(
                        TeamsCatalogFixtures.externalGroupsGroup())
                .groupName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("groupName");
    }

    @Test
    void constructor_shouldRefuseNull_whenUpdatedAtIsNull() {
        final GitHubExternalGroupsGroupBuilder builder = GitHubExternalGroupsGroupBuilder.builder(
                        TeamsCatalogFixtures.externalGroupsGroup())
                .updatedAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("updatedAt");
    }
}
