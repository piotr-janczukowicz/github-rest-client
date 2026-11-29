package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubDeleteFilePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubDeleteFilePayloadBuilder builder = GitHubDeleteFilePayloadBuilder.builder(
                        RepositoriesCatalogFixtures.deleteFilePayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenShaIsNull() {
        final GitHubDeleteFilePayloadBuilder builder = GitHubDeleteFilePayloadBuilder.builder(
                        RepositoriesCatalogFixtures.deleteFilePayload())
                .sha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("sha");
    }
}
