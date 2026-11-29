package io.github.piotr_janczukowicz.github.api.teams;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubExternalGroupTeamTest {

    @Test
    void constructor_shouldRefuseNull_whenTeamNameIsNull() {
        final GitHubExternalGroupTeamBuilder builder = GitHubExternalGroupTeamBuilder.builder(
                        TeamsCatalogFixtures.externalGroupTeam())
                .teamName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("teamName");
    }
}
