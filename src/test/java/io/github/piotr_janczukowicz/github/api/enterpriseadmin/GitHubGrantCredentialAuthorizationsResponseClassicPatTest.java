package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubGrantCredentialAuthorizationsResponseClassicPatTest {

    @Test
    void constructor_shouldRefuseNull_whenCredentialTypeIsNull() {
        final GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder builder =
                GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat())
                        .credentialType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("credentialType");
    }

    @Test
    void constructor_shouldRefuseNull_whenOrganizationsIsNull() {
        final GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder builder =
                GitHubGrantCredentialAuthorizationsResponseClassicPatBuilder.builder(
                                EnterpriseAdminCatalogFixtures.grantCredentialAuthorizationsResponseClassicPat())
                        .organizations(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizations");
    }
}
