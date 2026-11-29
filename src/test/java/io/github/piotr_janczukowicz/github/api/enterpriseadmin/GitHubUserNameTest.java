package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUserNameTest {

    @Test
    void constructor_shouldRefuseNull_whenFamilyNameIsNull() {
        final GitHubUserNameBuilder builder = GitHubUserNameBuilder.builder(EnterpriseAdminCatalogFixtures.userName())
                .familyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("familyName");
    }

    @Test
    void constructor_shouldRefuseNull_whenGivenNameIsNull() {
        final GitHubUserNameBuilder builder = GitHubUserNameBuilder.builder(EnterpriseAdminCatalogFixtures.userName())
                .givenName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("givenName");
    }
}
