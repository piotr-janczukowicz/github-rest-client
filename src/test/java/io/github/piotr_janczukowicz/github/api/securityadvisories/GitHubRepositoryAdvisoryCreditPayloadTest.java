package io.github.piotr_janczukowicz.github.api.securityadvisories;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryAdvisoryCreditPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubRepositoryAdvisoryCreditPayloadBuilder builder =
                GitHubRepositoryAdvisoryCreditPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload())
                        .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }

    @Test
    void constructor_shouldRefuseNull_whenTypeIsNull() {
        final GitHubRepositoryAdvisoryCreditPayloadBuilder builder =
                GitHubRepositoryAdvisoryCreditPayloadBuilder.builder(
                                SecurityAdvisoriesCatalogFixtures.repositoryAdvisoryCreditPayload())
                        .type(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("type");
    }
}
