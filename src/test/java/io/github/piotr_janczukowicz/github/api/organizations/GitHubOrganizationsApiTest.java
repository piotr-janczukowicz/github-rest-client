package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubOrganizationsApiTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHubOrganizationsApi target = new GitHubOrganizationsApi(caller);

        final List<Object> first = List.of(
                target.organization(),
                target.apiInsights(),
                target.artifactMetadata(),
                target.attestations(),
                target.blocking(),
                target.bypassRequests(),
                target.customProperties(),
                target.customPropertiesForOrgs(),
                target.customRoles(),
                target.issueFields(),
                target.issueTypes(),
                target.members(),
                target.networkConfigurations(),
                target.organizationRoles(),
                target.outsideCollaborators(),
                target.personalAccessTokens(),
                target.ruleSuites(),
                target.rules(),
                target.securityManagers(),
                target.webhooks());
        final List<Object> second = List.of(
                target.organization(),
                target.apiInsights(),
                target.artifactMetadata(),
                target.attestations(),
                target.blocking(),
                target.bypassRequests(),
                target.customProperties(),
                target.customPropertiesForOrgs(),
                target.customRoles(),
                target.issueFields(),
                target.issueTypes(),
                target.members(),
                target.networkConfigurations(),
                target.organizationRoles(),
                target.outsideCollaborators(),
                target.personalAccessTokens(),
                target.ruleSuites(),
                target.rules(),
                target.securityManagers(),
                target.webhooks());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }
}
