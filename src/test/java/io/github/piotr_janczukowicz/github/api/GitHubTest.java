package io.github.piotr_janczukowicz.github.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.GitHubClients;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.client.authentication.AuthenticationProviders;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubTest {

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHub(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void accessors_shouldReturnTheSameApi_whenAskedTwice() {
        final GitHubCaller caller = GitHubApiTestClients.caller(HttpTransportMocks.mock());
        final GitHub target = new GitHub(caller);

        final List<Object> first = List.of(
                target.actions(),
                target.activity(),
                target.agentAutomations(),
                target.agents(),
                target.agentTasks(),
                target.announcementBanners(),
                target.apps(),
                target.billing(),
                target.branches(),
                target.campaigns(),
                target.checks(),
                target.classroom(),
                target.codeQuality(),
                target.codeScanning(),
                target.codeSecurity(),
                target.codesOfConduct(),
                target.codespaces(),
                target.collaborators(),
                target.commits(),
                target.copilot(),
                target.copilotSpaces(),
                target.credentials(),
                target.dependabot(),
                target.dependencyGraph(),
                target.deployKeys(),
                target.deployments(),
                target.emojis(),
                target.enterpriseAdmin(),
                target.enterpriseTeams(),
                target.generic(),
                target.gists(),
                target.gitDatabase(),
                target.gitignore(),
                target.interactions(),
                target.issues(),
                target.licenses(),
                target.markdown(),
                target.meta(),
                target.metrics(),
                target.migrations(),
                target.oauthAuthorizations(),
                target.organizations(),
                target.packages(),
                target.pages(),
                target.privateRegistries(),
                target.projects(),
                target.pullRequests(),
                target.rateLimit(),
                target.reactions(),
                target.releases(),
                target.repositories(),
                target.scim(),
                target.search(),
                target.secretScanning(),
                target.securityAdvisories(),
                target.teams(),
                target.users());
        final List<Object> second = List.of(
                target.actions(),
                target.activity(),
                target.agentAutomations(),
                target.agents(),
                target.agentTasks(),
                target.announcementBanners(),
                target.apps(),
                target.billing(),
                target.branches(),
                target.campaigns(),
                target.checks(),
                target.classroom(),
                target.codeQuality(),
                target.codeScanning(),
                target.codeSecurity(),
                target.codesOfConduct(),
                target.codespaces(),
                target.collaborators(),
                target.commits(),
                target.copilot(),
                target.copilotSpaces(),
                target.credentials(),
                target.dependabot(),
                target.dependencyGraph(),
                target.deployKeys(),
                target.deployments(),
                target.emojis(),
                target.enterpriseAdmin(),
                target.enterpriseTeams(),
                target.generic(),
                target.gists(),
                target.gitDatabase(),
                target.gitignore(),
                target.interactions(),
                target.issues(),
                target.licenses(),
                target.markdown(),
                target.meta(),
                target.metrics(),
                target.migrations(),
                target.oauthAuthorizations(),
                target.organizations(),
                target.packages(),
                target.pages(),
                target.privateRegistries(),
                target.projects(),
                target.pullRequests(),
                target.rateLimit(),
                target.reactions(),
                target.releases(),
                target.repositories(),
                target.scim(),
                target.search(),
                target.secretScanning(),
                target.securityAdvisories(),
                target.teams(),
                target.users());

        assertThat(second)
                .usingElementComparator((left, right) -> left == right ? 0 : 1)
                .containsExactlyElementsOf(first);
    }

    @Test
    void of_shouldCreateTheFacade_whenAClientIsGiven() {
        final GitHubClient client = GitHubClients.create(AuthenticationProviders.none(), "github-test/1.0");

        final GitHub created = GitHub.of(client);
        client.close();

        assertThat(created).isNotNull();
    }
}
