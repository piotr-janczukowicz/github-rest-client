package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubAdvancedSecurityActiveCommittersRepositoryTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitHubAdvancedSecurityActiveCommittersRepositoryBuilder builder =
                GitHubAdvancedSecurityActiveCommittersRepositoryBuilder.builder(
                                CommonCatalogFixtures.advancedSecurityActiveCommittersRepository())
                        .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenAdvancedSecurityCommittersBreakdownIsNull() {
        final GitHubAdvancedSecurityActiveCommittersRepositoryBuilder builder =
                GitHubAdvancedSecurityActiveCommittersRepositoryBuilder.builder(
                                CommonCatalogFixtures.advancedSecurityActiveCommittersRepository())
                        .advancedSecurityCommittersBreakdown(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown)
                .isInstanceOf(NullPointerException.class)
                .hasMessageContaining("advancedSecurityCommittersBreakdown");
    }
}
