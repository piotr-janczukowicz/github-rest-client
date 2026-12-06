package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDeploymentsProtectionRulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeploymentsProtectionRulesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeploymentsProtectionRulesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDeploymentsProtectionRulesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDeploymentsProtectionRulesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllDeploymentProtectionRules_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDeploymentProtectionRulesPage.class, "deployment-protection-rules-page.json")));

        final Optional<GitHubDeploymentProtectionRulesPage> result =
                call(api -> api.getAllDeploymentProtectionRules("owner", "repo", "environment_name"));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentProtectionRulesPage());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules");
    }

    @Test
    void getAllDeploymentProtectionRules_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubDeploymentProtectionRulesPage> result =
                call(api -> api.getAllDeploymentProtectionRules("owner", "repo", "environment_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules");
    }

    @Test
    void createDeploymentProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentProtectionRule.class, "deployment-protection-rule.json")));

        final GitHubDeploymentProtectionRule result = call(api -> api.createDeploymentProtectionRule(
                "owner",
                "repo",
                "environment_name",
                DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentProtectionRule());
        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/deployment_protection_rules");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDeploymentProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsProtectionRulesApi, Object> request =
                api -> api.createDeploymentProtectionRule(
                        "owner",
                        "repo",
                        "environment_name",
                        DeploymentsCatalogFixtures.createDeploymentProtectionRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/deployment_protection_rules");
    }

    @Test
    void listCustomDeploymentRuleIntegrations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules/apps",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubCustomDeploymentRuleIntegrationsPage.class,
                                "custom-deployment-rule-integrations-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/environments/environment_name/deployment_protection_rules/apps?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCustomDeploymentRuleIntegrationsPage.class,
                        "custom-deployment-rule-integrations-page.json")));

        final List<GitHubCustomDeploymentRuleApp> items =
                call(api -> api.listCustomDeploymentRuleIntegrations("owner", "repo", "environment_name")
                        .all());

        final List<GitHubCustomDeploymentRuleApp> once =
                DeploymentsCatalogFixtures.customDeploymentRuleIntegrationsPage()
                        .availableCustomDeploymentProtectionRuleIntegrations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/apps", 2);
    }

    @Test
    void getCustomDeploymentProtectionRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentProtectionRule.class, "deployment-protection-rule.json")));

        final Optional<GitHubDeploymentProtectionRule> result =
                call(api -> api.getCustomDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentProtectionRule());
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
    }

    @Test
    void getCustomDeploymentProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubDeploymentProtectionRule> result =
                call(api -> api.getCustomDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
    }

    @Test
    void disableDeploymentProtectionRule_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.disableDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
    }

    @Test
    void disableDeploymentProtectionRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDeploymentsProtectionRulesApi> request =
                api -> api.disableDeploymentProtectionRule("owner", "repo", "environment_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment_protection_rules/3000000000");
    }
}
