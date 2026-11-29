package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOidcCustomPropertyInclusionTest {

    @Test
    void constructor_shouldRefuseNull_whenCustomPropertyNameIsNull() {
        final GitHubOidcCustomPropertyInclusionBuilder builder = GitHubOidcCustomPropertyInclusionBuilder.builder(
                        ActionsCatalogFixtures.oidcCustomPropertyInclusion())
                .customPropertyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("customPropertyName");
    }

    @Test
    void constructor_shouldRefuseNull_whenInclusionSourceIsNull() {
        final GitHubOidcCustomPropertyInclusionBuilder builder = GitHubOidcCustomPropertyInclusionBuilder.builder(
                        ActionsCatalogFixtures.oidcCustomPropertyInclusion())
                .inclusionSource(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("inclusionSource");
    }
}
