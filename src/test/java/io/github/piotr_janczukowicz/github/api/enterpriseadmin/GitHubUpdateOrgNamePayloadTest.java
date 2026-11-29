package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubUpdateOrgNamePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenLoginIsNull() {
        final GitHubUpdateOrgNamePayloadBuilder builder = GitHubUpdateOrgNamePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.updateOrgNamePayload())
                .login(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("login");
    }
}
