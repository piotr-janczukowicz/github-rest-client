package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimEnterpriseGroupResponseTest {

    @Test
    void constructor_shouldRefuseNull_whenSchemasIsNull() {
        final GitHubScimEnterpriseGroupResponseBuilder builder = GitHubScimEnterpriseGroupResponseBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupResponse())
                .schemas(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("schemas");
    }
}
