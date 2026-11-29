package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSetInformationForProvisionedUserNameTest {

    @Test
    void constructor_shouldRefuseNull_whenGivenNameIsNull() {
        final GitHubSetInformationForProvisionedUserNameBuilder builder =
                GitHubSetInformationForProvisionedUserNameBuilder.builder(
                                ScimCatalogFixtures.setInformationForProvisionedUserName())
                        .givenName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("givenName");
    }

    @Test
    void constructor_shouldRefuseNull_whenFamilyNameIsNull() {
        final GitHubSetInformationForProvisionedUserNameBuilder builder =
                GitHubSetInformationForProvisionedUserNameBuilder.builder(
                                ScimCatalogFixtures.setInformationForProvisionedUserName())
                        .familyName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("familyName");
    }
}
