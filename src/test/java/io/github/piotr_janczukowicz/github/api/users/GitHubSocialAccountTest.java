package io.github.piotr_janczukowicz.github.api.users;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSocialAccountTest {

    @Test
    void constructor_shouldRefuseNull_whenProviderIsNull() {
        final GitHubSocialAccountBuilder builder = GitHubSocialAccountBuilder.builder(
                        UsersCatalogFixtures.socialAccount())
                .provider(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("provider");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitHubSocialAccountBuilder builder = GitHubSocialAccountBuilder.builder(
                        UsersCatalogFixtures.socialAccount())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }
}
