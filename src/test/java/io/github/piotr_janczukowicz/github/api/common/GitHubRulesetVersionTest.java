package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRulesetVersionTest {

    @Test
    void constructor_shouldRefuseNull_whenActorIsNull() {
        final GitHubRulesetVersionBuilder builder = GitHubRulesetVersionBuilder.builder(
                        CommonCatalogFixtures.rulesetVersion())
                .actor(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("actor");
    }

    @Test
    void constructor_shouldRefuseNull_whenUpdatedAtIsNull() {
        final GitHubRulesetVersionBuilder builder = GitHubRulesetVersionBuilder.builder(
                        CommonCatalogFixtures.rulesetVersion())
                .updatedAt(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("updatedAt");
    }
}
