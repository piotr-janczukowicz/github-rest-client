package io.github.piotr_janczukowicz.github.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateFileContentsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitHubCreateOrUpdateFileContentsPayloadBuilder builder =
                GitHubCreateOrUpdateFileContentsPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload())
                        .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldRefuseNull_whenContentIsNull() {
        final GitHubCreateOrUpdateFileContentsPayloadBuilder builder =
                GitHubCreateOrUpdateFileContentsPayloadBuilder.builder(
                                RepositoriesCatalogFixtures.createOrUpdateFileContentsPayload())
                        .content(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("content");
    }
}
