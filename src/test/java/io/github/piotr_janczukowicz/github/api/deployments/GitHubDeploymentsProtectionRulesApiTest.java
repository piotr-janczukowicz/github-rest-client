package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDeploymentsProtectionRulesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDeploymentsProtectionRulesApi api() {
        return new GitHubDeploymentsProtectionRulesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentsProtectionRulesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllDeploymentProtectionRules_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDeploymentProtectionRulesPage.class, "deployment-protection-rules-page.json")));

        final Optional<GitHubDeploymentProtectionRulesPage> result =
                api().getAllDeploymentProtectionRules("owner", "repo", "environment_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deploymentProtectionRulesPage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/deployment_protection_rules");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAllDeploymentProtectionRules_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDeploymentProtectionRulesPage> result =
                api().getAllDeploymentProtectionRules("owner", "repo", "environment_name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAllDeploymentProtectionRules_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getAllDeploymentProtectionRules(value, "repo", "environment_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDeploymentProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDeploymentProtectionRule.class, "deployment-protection-rule.json")));

        final GitHubDeploymentProtectionRule result = api().createDeploymentProtectionRule(
                        "owner",
                        "repo",
                        "environment_name",
                        DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentProtectionRule());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/environments/environment_name/deployment_protection_rules");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"integration_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDeploymentProtectionRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDeploymentProtectionRule(
                        "owner",
                        "repo",
                        "environment_name",
                        DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDeploymentProtectionRule_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentProtectionRule("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDeploymentProtectionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();
        final GitHubCreateDeploymentProtectionRulePayload payload =
                DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentProtectionRule(value, "repo", "environment_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomDeploymentRuleIntegrations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCustomDeploymentRuleIntegrationsPage.class,
                                "custom-deployment-rule-integrations-page.json")));

        final GitHubPage<GitHubCustomDeploymentRuleApp> page =
                api().listCustomDeploymentRuleIntegrations("owner", "repo", "environment_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.customDeploymentRuleIntegrationsPage()
                            .availableCustomDeploymentProtectionRuleIntegrations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/deployment_protection_rules/apps");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCustomDeploymentRuleIntegrations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCustomDeploymentRuleIntegrationsPage.class,
                                "custom-deployment-rule-integrations-page.json")));

        final GitHubPage<GitHubCustomDeploymentRuleApp> page = api().listCustomDeploymentRuleIntegrations(
                        "owner", "repo", "environment_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.customDeploymentRuleIntegrationsPage()
                            .availableCustomDeploymentProtectionRuleIntegrations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/deployment_protection_rules/apps");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCustomDeploymentRuleIntegrations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listCustomDeploymentRuleIntegrations("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCustomDeploymentRuleIntegrations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.listCustomDeploymentRuleIntegrations("owner", "repo", "environment_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomDeploymentRuleIntegrations_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCustomDeploymentRuleIntegrations(value, "repo", "environment_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomDeploymentProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDeploymentProtectionRule.class, "deployment-protection-rule.json")));

        final Optional<GitHubDeploymentProtectionRule> result =
                api().getCustomDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deploymentProtectionRule());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomDeploymentProtectionRule_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDeploymentProtectionRule> result =
                api().getCustomDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomDeploymentProtectionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.getCustomDeploymentProtectionRule(value, "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableDeploymentProtectionRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableDeploymentProtectionRule_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().disableDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableDeploymentProtectionRule_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsProtectionRulesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.disableDeploymentProtectionRule(value, "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
