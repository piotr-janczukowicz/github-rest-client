package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOidcCustomSubTest {

    @Test
    void constructor_shouldRefuseNull_whenIncludeClaimKeysIsNull() {
        final GitHubOidcCustomSubBuilder builder = GitHubOidcCustomSubBuilder.builder(
                        ActionsCatalogFixtures.oidcCustomSub())
                .includeClaimKeys(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("includeClaimKeys");
    }
}
