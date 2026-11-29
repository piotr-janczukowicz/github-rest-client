package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubScimEnterpriseGroupMemberTest {

    @Test
    void constructor_shouldRefuseNull_whenValueIsNull() {
        final GitHubScimEnterpriseGroupMemberBuilder builder = GitHubScimEnterpriseGroupMemberBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember())
                .value(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("value");
    }

    @Test
    void constructor_shouldRefuseNull_whenDisplayNameIsNull() {
        final GitHubScimEnterpriseGroupMemberBuilder builder = GitHubScimEnterpriseGroupMemberBuilder.builder(
                        EnterpriseAdminCatalogFixtures.scimEnterpriseGroupMember())
                .displayName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("displayName");
    }
}
