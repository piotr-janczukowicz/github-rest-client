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
                target.stats(),
                target.aiControls(),
                target.announcement(),
                target.auditLog(),
                target.bypassRequests(),
                target.codeSecurityAndAnalysis(),
                target.credentialAuthorizations(),
                target.customProperties(),
                target.customPropertiesForOrgs(),
                target.enterpriseRoles(),
                target.enterprises(),
                target.globalWebhooks(),
                target.ldap(),
                target.licensing(),
                target.liveMigrations(),
                target.manageGhes(),
                target.networkConfigurations(),
                target.orgPreReceiveHooks(),
                target.organizationInstallations(),
                target.orgs(),
                target.preReceiveEnvironments(),
                target.preReceiveHooks(),
                target.repoPreReceiveHooks(),
                target.rules(),
                target.scim(),
                target.securityAdvisories(),
                target.tokenInventory(),
                target.users());
        final List<Object> second = List.of(
                target.stats(),
                target.aiControls(),
                target.announcement(),
                target.auditLog(),
                target.bypassRequests(),
                target.codeSecurityAndAnalysis(),
                target.credentialAuthorizations(),
                target.customProperties(),
                target.customPropertiesForOrgs(),
                target.enterpriseRoles(),
                target.enterprises(),
                target.globalWebhooks(),
                target.ldap(),
                target.licensing(),
                target.liveMigrations(),
                target.manageGhes(),
                target.networkConfigurations(),
                target.orgPreReceiveHooks(),
                target.organizationInstallations(),
                target.orgs(),
                target.preReceiveEnvironments(),
                target.preReceiveHooks(),
                target.repoPreReceiveHooks(),
                target.rules(),
                target.scim(),
                target.securityAdvisories(),
                target.tokenInventory(),
                target.users());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
