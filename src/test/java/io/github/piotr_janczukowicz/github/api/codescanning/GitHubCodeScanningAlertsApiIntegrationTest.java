package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitHubCodeScanningAlertsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodeScanningAlertsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodeScanningAlertsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodeScanningAlertsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodeScanningAlertsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAiScanEnablementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/code-scanning/ai-scan",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAiScanOrgSettings.class, "code-scanning-ai-scan-org-settings.json")));

        final GitHubCodeScanningAiScanOrgSettings result = call(api -> api.getAiScanEnablementForOrg("org"));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings());
        HTTP.verifyRequested(GET, "/orgs/org/code-scanning/ai-scan");
        HTTP.verifyAbsentBody(GET, "/orgs/org/code-scanning/ai-scan");
    }

    @Test
    void getAiScanEnablementForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/code-scanning/ai-scan", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.getAiScanEnablementForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/code-scanning/ai-scan");
    }

    @Test
    void updateAiScanEnablementForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/code-scanning/ai-scan",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAiScanOrgSettings.class, "code-scanning-ai-scan-org-settings.json")));

        final GitHubCodeScanningAiScanOrgSettings result = call(api -> api.updateAiScanEnablementForOrg(
                "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanOrgSettings());
        HTTP.verifyRequested(PATCH, "/orgs/org/code-scanning/ai-scan");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/code-scanning/ai-scan",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate()));
        HTTP.verifyHeader(PATCH, "/orgs/org/code-scanning/ai-scan", "Content-Type", "application/json");
    }

    @Test
    void updateAiScanEnablementForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/code-scanning/ai-scan", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.updateAiScanEnablementForOrg(
                "org", CodeScanningCatalogFixtures.codeScanningAiScanOrgEnablementUpdate());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/code-scanning/ai-scan");
    }

    @Test
    void listAlertsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/code-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/code-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningOrganizationAlertItems.class,
                                "code-scanning-organization-alert-items.json")
                        + "]"));

        final List<GitHubCodeScanningOrganizationAlertItems> items =
                call(api -> api.listAlertsForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems(),
                        CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
        HTTP.verifyRequested(GET, "/orgs/org/code-scanning/alerts", 2);
    }

    @Test
    void createAgenticAutofix_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/code-scanning/agentic-autofixes", GitHubApiStubSupport.noContent());

        run(api ->
                api.createAgenticAutofix("owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/agentic-autofixes");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/code-scanning/agentic-autofixes",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.createAgenticAutofixPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/code-scanning/agentic-autofixes", "Content-Type", "application/json");
    }

    @Test
    void createAgenticAutofix_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/code-scanning/agentic-autofixes", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeScanningAlertsApi> request = api ->
                api.createAgenticAutofix("owner", "repo", CodeScanningCatalogFixtures.createAgenticAutofixPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/agentic-autofixes");
    }

    @Test
    void getAiScanEnablement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/ai-scan",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAiScanEnablement.class, "code-scanning-ai-scan-enablement.json")));

        final GitHubCodeScanningAiScanEnablement result = call(api -> api.getAiScanEnablement("owner", "repo"));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanEnablement());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/ai-scan");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/ai-scan");
    }

    @Test
    void getAiScanEnablement_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/ai-scan", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.getAiScanEnablement("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/ai-scan");
    }

    @Test
    void updateAiScanEnablement_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/code-scanning/ai-scan",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAiScanEnablement.class, "code-scanning-ai-scan-enablement.json")));

        final GitHubCodeScanningAiScanEnablement result = call(api -> api.updateAiScanEnablement(
                "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAiScanEnablement());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/ai-scan");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-scanning/ai-scan",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/code-scanning/ai-scan", "Content-Type", "application/json");
    }

    @Test
    void updateAiScanEnablement_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/code-scanning/ai-scan", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.updateAiScanEnablement(
                "owner", "repo", CodeScanningCatalogFixtures.codeScanningAiScanEnablementUpdate());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/ai-scan");
    }

    @Test
    void listAlertsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/code-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCodeScanningAlertItems.class, "code-scanning-alert-items.json")
                                + "]"));

        final List<GitHubCodeScanningAlertItems> items =
                call(api -> api.listAlertsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningAlertItems(),
                        CodeScanningCatalogFixtures.codeScanningAlertItems());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts", 2);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeScanningAlert.class, "code-scanning-alert.json")));

        final Optional<GitHubCodeScanningAlert> result = call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAlert());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/alerts/3000000000");
    }

    @Test
    void getAlert_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/alerts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningAlert> result = call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts/3000000000");
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/code-scanning/alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeScanningAlert.class, "code-scanning-alert.json")));

        final GitHubCodeScanningAlert result = call(api ->
                api.updateAlert("owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.updateAlertPayload()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAlert());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/alerts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-scanning/alerts/3000000000",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.updateAlertPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/code-scanning/alerts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateAlert_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/code-scanning/alerts/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api ->
                api.updateAlert("owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.updateAlertPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/alerts/3000000000");
    }

    @Test
    void getAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeScanningAutofix.class, "code-scanning-autofix.json")));

        final Optional<GitHubCodeScanningAutofix> result = call(api -> api.getAutofix("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAutofix());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
    }

    @Test
    void getAutofix_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningAutofix> result = call(api -> api.getAutofix("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
    }

    @Test
    void createAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeScanningAutofix.class, "code-scanning-autofix.json")));

        final GitHubCodeScanningAutofix result = call(api -> api.createAutofix("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofix());
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
    }

    @Test
    void createAutofix_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request =
                api -> api.createAutofix("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix");
    }

    @Test
    void commitAutofix_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAutofixCommitsResponse.class,
                        "code-scanning-autofix-commits-response.json")));

        final GitHubCodeScanningAutofixCommitsResponse result = call(api -> api.commitAutofix(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.codeScanningAutofixCommits()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                "Content-Type",
                "application/json");
    }

    @Test
    void commitAutofix_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.commitAutofix(
                "owner", "repo", 3_000_000_000L, CodeScanningCatalogFixtures.codeScanningAutofixCommits());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
    }

    @Test
    void commitAutofixWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAutofixCommitsResponse.class,
                        "code-scanning-autofix-commits-response.json")));

        final GitHubCodeScanningAutofixCommitsResponse result =
                call(api -> api.commitAutofix("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAutofixCommitsResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
    }

    @Test
    void commitAutofixWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request =
                api -> api.commitAutofix("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/alerts/3000000000/autofix/commits");
    }

    @Test
    void listAlertInstances_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/alerts/3000000000/instances",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningAlertInstanceList.class,
                                        "code-scanning-alert-instance-list.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/code-scanning/alerts/3000000000/instances?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningAlertInstanceList.class, "code-scanning-alert-instance-list.json")
                        + "]"));

        final List<GitHubCodeScanningAlertInstanceList> items = call(
                api -> api.listAlertInstances("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningAlertInstanceList(),
                        CodeScanningCatalogFixtures.codeScanningAlertInstanceList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/alerts/3000000000/instances", 2);
    }

    @Test
    void listRecentAnalyses_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/analyses",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/code-scanning/analyses?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json") + "]"));

        final List<GitHubCodeScanningAnalysis> items =
                call(api -> api.listRecentAnalyses("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningAnalysis(),
                        CodeScanningCatalogFixtures.codeScanningAnalysis());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/analyses", 2);
    }

    @Test
    void getAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/analyses/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCodeScanningAnalysis.class, "code-scanning-analysis.json")));

        final Optional<GitHubCodeScanningAnalysis> result =
                call(api -> api.getAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningAnalysis());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
    }

    @Test
    void getAnalysis_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/analyses/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningAnalysis> result =
                call(api -> api.getAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
    }

    @Test
    void getAnalysisSarif_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/analyses/3000000000", GitHubApiStubSupport.okJson("echo hi"));

        final Optional<String> text = call(api -> api.getAnalysisSarif("owner", "repo", 3_000_000_000L));

        assertThat(text).contains("echo hi");
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
        HTTP.verifyHeader(
                GET, "/repos/owner/repo/code-scanning/analyses/3000000000", "Accept", "application/sarif+json");
    }

    @Test
    void getAnalysisSarif_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/analyses/3000000000", GitHubApiStubSupport.notFound());

        final Optional<String> result = call(api -> api.getAnalysisSarif("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/analyses/3000000000");
    }

    @Test
    void deleteAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/code-scanning/analyses/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningAnalysisDeletion.class, "code-scanning-analysis-deletion.json")));

        final GitHubCodeScanningAnalysisDeletion result =
                call(api -> api.deleteAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningAnalysisDeletion());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/code-scanning/analyses/3000000000");
        HTTP.verifyNoQueryParam(DELETE, "/repos/owner/repo/code-scanning/analyses/3000000000", "confirm_delete");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/code-scanning/analyses/3000000000");
    }

    @Test
    void deleteAnalysis_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/code-scanning/analyses/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request =
                api -> api.deleteAnalysis("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/code-scanning/analyses/3000000000");
    }

    @Test
    void listCodeqlDatabases_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/databases",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningCodeqlDatabase.class, "code-scanning-codeql-database.json")
                        + "]"));

        final List<GitHubCodeScanningCodeqlDatabase> result = call(api -> api.listCodeqlDatabases("owner", "repo"));

        assertThat(result).containsExactly(CodeScanningCatalogFixtures.codeScanningCodeqlDatabase());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/databases");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/codeql/databases");
    }

    @Test
    void getCodeqlDatabase_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/databases/language",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningCodeqlDatabase.class, "code-scanning-codeql-database.json")));

        final Optional<GitHubCodeScanningCodeqlDatabase> result =
                call(api -> api.getCodeqlDatabase("owner", "repo", "language"));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningCodeqlDatabase());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/databases/language");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/codeql/databases/language");
    }

    @Test
    void getCodeqlDatabase_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/codeql/databases/language", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningCodeqlDatabase> result =
                call(api -> api.getCodeqlDatabase("owner", "repo", "language"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/databases/language");
    }

    @Test
    void getCodeqlDatabaseZip_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/databases/language",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getCodeqlDatabaseZip("owner", "repo", "language", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/databases/language");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/codeql/databases/language");
        HTTP.verifyHeader(
                GET, "/repos/owner/repo/code-scanning/codeql/databases/language", "Accept", "application/zip");
    }

    @Test
    void getCodeqlDatabaseZip_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/databases/language",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getCodeqlDatabaseZip("owner", "repo", "language", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void deleteCodeqlDatabase_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/repos/owner/repo/code-scanning/codeql/databases/language", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCodeqlDatabase("owner", "repo", "language"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/code-scanning/codeql/databases/language");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/code-scanning/codeql/databases/language");
    }

    @Test
    void deleteCodeqlDatabase_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/code-scanning/codeql/databases/language", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeScanningAlertsApi> request =
                api -> api.deleteCodeqlDatabase("owner", "repo", "language");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/code-scanning/codeql/databases/language");
    }

    @Test
    void createVariantAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningVariantAnalysis.class, "code-scanning-variant-analysis.json")));

        final GitHubCodeScanningVariantAnalysis result = call(api ->
                api.createVariantAnalysis("owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningVariantAnalysis());
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/codeql/variant-analyses");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.createVariantAnalysisPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/code-scanning/codeql/variant-analyses", "Content-Type", "application/json");
    }

    @Test
    void createVariantAnalysis_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/code-scanning/codeql/variant-analyses", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api ->
                api.createVariantAnalysis("owner", "repo", CodeScanningCatalogFixtures.createVariantAnalysisPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/codeql/variant-analyses");
    }

    @Test
    void getVariantAnalysis_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningVariantAnalysis.class, "code-scanning-variant-analysis.json")));

        final Optional<GitHubCodeScanningVariantAnalysis> result =
                call(api -> api.getVariantAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningVariantAnalysis());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000");
    }

    @Test
    void getVariantAnalysis_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningVariantAnalysis> result =
                call(api -> api.getVariantAnalysis("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000");
    }

    @Test
    void getVariantAnalysisRepoTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningVariantAnalysisRepoTask.class,
                        "code-scanning-variant-analysis-repo-task.json")));

        final Optional<GitHubCodeScanningVariantAnalysisRepoTask> result =
                call(api -> api.getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name"));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningVariantAnalysisRepoTask());
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name");
        HTTP.verifyAbsentBody(
                GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name");
    }

    @Test
    void getVariantAnalysisRepoTask_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningVariantAnalysisRepoTask> result =
                call(api -> api.getVariantAnalysisRepoTask("owner", "repo", 3_000_000_000L, "repo_owner", "repo_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/code-scanning/codeql/variant-analyses/3000000000/repos/repo_owner/repo_name");
    }

    @Test
    void getDefaultSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/default-setup",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningDefaultSetup.class, "code-scanning-default-setup.json")));

        final GitHubCodeScanningDefaultSetup result = call(api -> api.getDefaultSetup("owner", "repo"));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningDefaultSetup());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/default-setup");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/default-setup");
    }

    @Test
    void getDefaultSetup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/default-setup", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api -> api.getDefaultSetup("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/default-setup");
    }

    @Test
    void updateDefaultSetup_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/code-scanning/default-setup",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningDefaultSetupUpdateResponse.class,
                        "code-scanning-default-setup-update-response.json")));

        final Optional<GitHubCodeScanningDefaultSetupUpdateResponse> result = call(api ->
                api.updateDefaultSetup("owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate()));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdateResponse());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/default-setup");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-scanning/default-setup",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/code-scanning/default-setup", "Content-Type", "application/json");
    }

    @Test
    void updateDefaultSetup_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/code-scanning/default-setup", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request = api ->
                api.updateDefaultSetup("owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/default-setup");
    }

    @Test
    void updateDefaultSetup_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/code-scanning/default-setup", GitHubApiStubSupport.noContent());

        final Optional<GitHubCodeScanningDefaultSetupUpdateResponse> result = call(api ->
                api.updateDefaultSetup("owner", "repo", CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/code-scanning/default-setup");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/code-scanning/default-setup",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.codeScanningDefaultSetupUpdate()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/code-scanning/default-setup", "Content-Type", "application/json");
    }

    @Test
    void uploadSarif_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/code-scanning/sarifs",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningSarifsReceipt.class, "code-scanning-sarifs-receipt.json")));

        final GitHubCodeScanningSarifsReceipt result =
                call(api -> api.uploadSarif("owner", "repo", CodeScanningCatalogFixtures.uploadSarifPayload()));

        assertThat(result).isEqualTo(CodeScanningCatalogFixtures.codeScanningSarifsReceipt());
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/sarifs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/code-scanning/sarifs",
                GitHubApiStubSupport.json(CodeScanningCatalogFixtures.uploadSarifPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/code-scanning/sarifs", "Content-Type", "application/json");
    }

    @Test
    void uploadSarif_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/code-scanning/sarifs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeScanningAlertsApi, Object> request =
                api -> api.uploadSarif("owner", "repo", CodeScanningCatalogFixtures.uploadSarifPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/code-scanning/sarifs");
    }

    @Test
    void getSarif_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-scanning/sarifs/sarif_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeScanningSarifsStatus.class, "code-scanning-sarifs-status.json")));

        final Optional<GitHubCodeScanningSarifsStatus> result = call(api -> api.getSarif("owner", "repo", "sarif_id"));

        assertThat(result).contains(CodeScanningCatalogFixtures.codeScanningSarifsStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/sarifs/sarif_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-scanning/sarifs/sarif_id");
    }

    @Test
    void getSarif_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-scanning/sarifs/sarif_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeScanningSarifsStatus> result = call(api -> api.getSarif("owner", "repo", "sarif_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-scanning/sarifs/sarif_id");
    }

    @Test
    void listAlertsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeScanningOrganizationAlertItems.class,
                                        "code-scanning-organization-alert-items.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/code-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeScanningOrganizationAlertItems.class,
                                "code-scanning-organization-alert-items.json")
                        + "]"));

        final List<GitHubCodeScanningOrganizationAlertItems> items =
                call(api -> api.listAlertsForEnterprise("enterprise").all());

        assertThat(items)
                .containsExactly(
                        CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems(),
                        CodeScanningCatalogFixtures.codeScanningOrganizationAlertItems());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-scanning/alerts", 2);
    }
}
