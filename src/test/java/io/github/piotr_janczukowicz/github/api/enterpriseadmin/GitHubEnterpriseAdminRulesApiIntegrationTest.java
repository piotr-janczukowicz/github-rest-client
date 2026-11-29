package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubRepositoryRuleset;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersion;
import io.github.piotr_janczukowicz.github.api.common.GitHubRulesetVersionWithState;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminRulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminRulesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminRulesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminRulesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminRulesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void createEnterpriseRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/rulesets",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.createEnterpriseRuleset(
                "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/rulesets");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/rulesets",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/rulesets", "Content-Type", "application/json");
    }

    @Test
    void createEnterpriseRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/rulesets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRulesApi, Object> request = api -> api.createEnterpriseRuleset(
                "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/rulesets");
    }

    @Test
    void getEnterpriseRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final Optional<GitHubRepositoryRuleset> result =
                call(api -> api.getEnterpriseRuleset("enterprise", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/rulesets/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void getEnterpriseRuleset_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/rulesets/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryRuleset> result =
                call(api -> api.getEnterpriseRuleset("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void updateEnterpriseRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.updateEnterpriseRuleset(
                "enterprise", 3_000_000_000L, EnterpriseAdminCatalogFixtures.updateEnterpriseRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/rulesets/3000000000");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/rulesets/3000000000",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateEnterpriseRulesetPayload()));
        HTTP.verifyHeader(PUT, "/enterprises/enterprise/rulesets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateEnterpriseRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRulesApi, Object> request = api -> api.updateEnterpriseRuleset(
                "enterprise", 3_000_000_000L, EnterpriseAdminCatalogFixtures.updateEnterpriseRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void updateEnterpriseRulesetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.updateEnterpriseRuleset("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/rulesets/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void updateEnterpriseRulesetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminRulesApi, Object> request =
                api -> api.updateEnterpriseRuleset("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void deleteEnterpriseRuleset_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/rulesets/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteEnterpriseRuleset("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/rulesets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void deleteEnterpriseRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminRulesApi> request =
                api -> api.deleteEnterpriseRuleset("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/rulesets/3000000000");
    }

    @Test
    void getEnterpriseRulesetHistory_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/rulesets/3000000000/history",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/rulesets/3000000000/history?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]"));

        final List<GitHubRulesetVersion> items = call(api ->
                api.getEnterpriseRulesetHistory("enterprise", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.rulesetVersion(), CommonCatalogFixtures.rulesetVersion());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/rulesets/3000000000/history", 2);
    }

    @Test
    void getEnterpriseRulesetVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/rulesets/3000000000/history/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRulesetVersionWithState.class, "ruleset-version-with-state.json")));

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getEnterpriseRulesetVersion("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.rulesetVersionWithState());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/rulesets/3000000000/history/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/rulesets/3000000000/history/3000000000");
    }

    @Test
    void getEnterpriseRulesetVersion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/enterprises/enterprise/rulesets/3000000000/history/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getEnterpriseRulesetVersion("enterprise", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/rulesets/3000000000/history/3000000000");
    }
}
