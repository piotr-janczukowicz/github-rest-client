package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubEnterpriseAdminApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubEnterpriseAdminApi target = new GitHubEnterpriseAdminApi(caller);

        final List<Object> first = List.of(
                target.scim(),
                target.enterpriseRoles(),
                target.organizationInstallations(),
                target.auditLog(),
                target.customPropertiesForOrgs(),
                target.licensing(),
                target.ldap(),
                target.manageGhes(),
                target.liveMigrations(),
                target.globalWebhooks(),
                target.users(),
                target.preReceiveEnvironments(),
                target.preReceiveHooks(),
                target.orgPreReceiveHooks(),
                target.repoPreReceiveHooks(),
                target.orgs(),
                target.announcement(),
                target.aiControls(),
                target.credentialAuthorizations(),
                target.networkConfigurations(),
                target.adminStats(),
                target.enterprises(),
                target.bypassRequests(),
                target.codeSecurityAndAnalysis(),
                target.customProperties(),
                target.rules(),
                target.securityAdvisories(),
                target.tokenInventory());
        final List<Object> second = List.of(
                target.scim(),
                target.enterpriseRoles(),
                target.organizationInstallations(),
                target.auditLog(),
                target.customPropertiesForOrgs(),
                target.licensing(),
                target.ldap(),
                target.manageGhes(),
                target.liveMigrations(),
                target.globalWebhooks(),
                target.users(),
                target.preReceiveEnvironments(),
                target.preReceiveHooks(),
                target.orgPreReceiveHooks(),
                target.repoPreReceiveHooks(),
                target.orgs(),
                target.announcement(),
                target.aiControls(),
                target.credentialAuthorizations(),
                target.networkConfigurations(),
                target.adminStats(),
                target.enterprises(),
                target.bypassRequests(),
                target.codeSecurityAndAnalysis(),
                target.customProperties(),
                target.rules(),
                target.securityAdvisories(),
                target.tokenInventory());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
