package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseOrgPropertyValuesTest {

    @Test
    void constructor_shouldRefuseNull_whenOrganizationLoginIsNull() {
        final GitHubEnterpriseOrgPropertyValuesBuilder builder = GitHubEnterpriseOrgPropertyValuesBuilder.builder(
                        EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues())
                .organizationLogin(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("organizationLogin");
    }

    @Test
    void constructor_shouldRefuseNull_whenPropertiesIsNull() {
        final GitHubEnterpriseOrgPropertyValuesBuilder builder = GitHubEnterpriseOrgPropertyValuesBuilder.builder(
                        EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues())
                .properties(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("properties");
    }
}
