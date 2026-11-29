package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubProvisionAndInviteUserNameTest {

    @Test
    void constructor_shouldRefuseNull_whenGivenNameIsNull() {
        final GitHubProvisionAndInviteUserNameBuilder builder = GitHubProvisionAndInviteUserNameBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserName())
                .givenName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("givenName");
    }

    @Test
    void constructor_shouldRefuseNull_whenFamilyNameIsNull() {
        final GitHubProvisionAndInviteUserNameBuilder builder = GitHubProvisionAndInviteUserNameBuilder.builder(
                        ScimCatalogFixtures.provisionAndInviteUserName())
                .familyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("familyName");
    }
}
