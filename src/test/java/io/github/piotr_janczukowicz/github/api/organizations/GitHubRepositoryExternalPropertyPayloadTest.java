package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRepositoryExternalPropertyPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenRepositoryNameIsNull() {
        final GitHubRepositoryExternalPropertyPayloadBuilder builder =
                GitHubRepositoryExternalPropertyPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.repositoryExternalPropertyPayload())
                        .repositoryName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("repositoryName");
    }

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubRepositoryExternalPropertyPayloadBuilder builder =
                GitHubRepositoryExternalPropertyPayloadBuilder.builder(
                                OrganizationsCatalogFixtures.repositoryExternalPropertyPayload())
                        .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }
}
