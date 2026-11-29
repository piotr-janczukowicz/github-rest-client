package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRevokeCredentialTypeForEnterprisePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCredentialTypeIsNull() {
        final GitHubRevokeCredentialTypeForEnterprisePayloadBuilder builder =
                GitHubRevokeCredentialTypeForEnterprisePayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.revokeCredentialTypeForEnterprisePayload())
                        .credentialType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("credentialType");
    }
}
