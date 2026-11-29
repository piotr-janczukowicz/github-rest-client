package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrgDependabotSecretsPageTest {

    @Test
    void constructor_shouldRefuseNull_whenSecretsIsNull() {
        final GitHubOrgDependabotSecretsPageBuilder builder = GitHubOrgDependabotSecretsPageBuilder.builder(
                        DependabotCatalogFixtures.orgDependabotSecretsPage())
                .secrets(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("secrets");
    }
}
