package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubOrganizationsRulesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsRulesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsRulesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsRulesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsRulesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getOrgRulesets_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/rulesets",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/rulesets?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json") + "]"));

        final List<GitHubRepositoryRuleset> items =
                call(api -> api.getOrgRulesets("org").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.repositoryRuleset(), CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets", 2);
    }

    @Test
    void createOrgRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/rulesets",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result =
                call(api -> api.createOrgRuleset("org", OrganizationsCatalogFixtures.createOrgRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(POST, "/orgs/org/rulesets");
        HTTP.verifyBody(
                POST,
                "/orgs/org/rulesets",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createOrgRulesetPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/rulesets", "Content-Type", "application/json");
    }

    @Test
    void createOrgRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/rulesets", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsRulesApi, Object> request =
                api -> api.createOrgRuleset("org", OrganizationsCatalogFixtures.createOrgRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/rulesets");
    }

    @Test
    void getOrgRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final Optional<GitHubRepositoryRuleset> result = call(api -> api.getOrgRuleset("org", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void getOrgRuleset_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/rulesets/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRepositoryRuleset> result = call(api -> api.getOrgRuleset("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void updateOrgRuleset_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api ->
                api.updateOrgRuleset("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateOrgRulesetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/orgs/org/rulesets/3000000000");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/rulesets/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateOrgRulesetPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/rulesets/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateOrgRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsRulesApi, Object> request = api ->
                api.updateOrgRuleset("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateOrgRulesetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void updateOrgRulesetWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/rulesets/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRepositoryRuleset.class, "repository-ruleset.json")));

        final GitHubRepositoryRuleset result = call(api -> api.updateOrgRuleset("org", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.repositoryRuleset());
        HTTP.verifyRequested(PUT, "/orgs/org/rulesets/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void updateOrgRulesetWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsRulesApi, Object> request =
                api -> api.updateOrgRuleset("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void deleteOrgRuleset_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/rulesets/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteOrgRuleset("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/rulesets/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void deleteOrgRuleset_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/rulesets/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsRulesApi> request = api -> api.deleteOrgRuleset("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/rulesets/3000000000");
    }

    @Test
    void getOrgRulesetHistory_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/rulesets/3000000000/history",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/rulesets/3000000000/history?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRulesetVersion.class, "ruleset-version.json") + "]"));

        final List<GitHubRulesetVersion> items =
                call(api -> api.getOrgRulesetHistory("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.rulesetVersion(), CommonCatalogFixtures.rulesetVersion());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/3000000000/history", 2);
    }

    @Test
    void getOrgRulesetVersion_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/rulesets/3000000000/history/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRulesetVersionWithState.class, "ruleset-version-with-state.json")));

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getOrgRulesetVersion("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.rulesetVersionWithState());
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/3000000000/history/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/rulesets/3000000000/history/3000000000");
    }

    @Test
    void getOrgRulesetVersion_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/rulesets/3000000000/history/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRulesetVersionWithState> result =
                call(api -> api.getOrgRulesetVersion("org", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/rulesets/3000000000/history/3000000000");
    }
}
