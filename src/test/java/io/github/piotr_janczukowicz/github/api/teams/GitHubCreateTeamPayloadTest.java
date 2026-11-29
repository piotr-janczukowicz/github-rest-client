package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateTeamPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubCreateTeamPayloadBuilder builder = GitHubCreateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.createTeamPayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldCopyMaintainers_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateTeamPayload value = GitHubCreateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.createTeamPayload())
                .maintainers(source)
                .build();

        source.clear();

        assertThat(value.maintainers()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyRepoNames_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateTeamPayload value = GitHubCreateTeamPayloadBuilder.builder(
                        TeamsCatalogFixtures.createTeamPayload())
                .repoNames(source)
                .build();

        source.clear();

        assertThat(value.repoNames()).isEqualTo(List.of("item-0"));
    }
}
