package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
class GitHubActionsSelfHostedRunnersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsSelfHostedRunnersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsSelfHostedRunnersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsSelfHostedRunnersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsSelfHostedRunnersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunners.class, "runners.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunners.class, "runners.json")));

        final List<GitHubRunner> items =
                call(api -> api.listSelfHostedRunnersForOrg("org").all());

        final List<GitHubRunner> once = ActionsCatalogFixtures.runners().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners", 2);
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/runners/deprecations/version",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerVersionDeprecation.class, "runner-version-deprecation.json")));

        final Optional<GitHubRunnerVersionDeprecation> result =
                call(api -> api.getRunnerVersionDeprecationForOrg("org", "version"));

        assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecation());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/deprecations/version");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/runners/deprecations/version");
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/runners/deprecations/version", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerVersionDeprecation> result =
                call(api -> api.getRunnerVersionDeprecationForOrg("org", "version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/deprecations/version");
    }

    @Test
    void listRunnerApplicationsForOrg_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/runners/downloads",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = call(api -> api.listRunnerApplicationsForOrg("org"));

        assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/downloads");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/runners/downloads");
    }

    @Test
    void generateRunnerJitconfigForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerJitConfig.class, "runner-jit-config.json")));

        final GitHubRunnerJitConfig result = call(api -> api.generateRunnerJitconfigForOrg(
                "org", ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfig());
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/generate-jitconfig");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/runners/generate-jitconfig", "Content-Type", "application/json");
    }

    @Test
    void generateRunnerJitconfigForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/runners/generate-jitconfig", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request = api ->
                api.generateRunnerJitconfigForOrg("org", ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/generate-jitconfig");
    }

    @Test
    void createRegistrationTokenForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/runners/registration-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRegistrationTokenForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/registration-token");
        HTTP.verifyAbsentBody(POST, "/orgs/org/actions/runners/registration-token");
    }

    @Test
    void createRegistrationTokenForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/runners/registration-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.createRegistrationTokenForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/registration-token");
    }

    @Test
    void createRemoveTokenForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/runners/remove-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRemoveTokenForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/remove-token");
        HTTP.verifyAbsentBody(POST, "/orgs/org/actions/runners/remove-token");
    }

    @Test
    void createRemoveTokenForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/runners/remove-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request = api -> api.createRemoveTokenForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/remove-token");
    }

    @Test
    void getSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/runners/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result = call(api -> api.getSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runner());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/runners/3000000000");
    }

    @Test
    void getSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/runners/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunner> result = call(api -> api.getSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/actions/runners/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSelfHostedRunnerFromOrg("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/runners/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnersApi> request =
                api -> api.deleteSelfHostedRunnerFromOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000");
    }

    @Test
    void listLabelsForSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final Optional<GitHubRunnerLabels> result =
                call(api -> api.listLabelsForSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void listLabelsForSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerLabels> result =
                call(api -> api.listLabelsForSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = call(api -> api.addCustomLabelsToSelfHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.addCustomLabelsToSelfHostedRunnerForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = call(api -> api.setCustomLabelsForSelfHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.setCustomLabelsForSelfHostedRunnerForOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                call(api -> api.removeAllCustomLabelsFromSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeAllCustomLabelsFromSelfHostedRunnerForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000/labels");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/runners/3000000000/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                call(api -> api.removeCustomLabelFromSelfHostedRunnerForOrg("org", 3_000_000_000L, "name"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/runners/3000000000/labels/name");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/runners/3000000000/labels/name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeCustomLabelFromSelfHostedRunnerForOrg("org", 3_000_000_000L, "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/runners/3000000000/labels/name");
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunners.class, "runners.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunners.class, "runners.json")));

        final List<GitHubRunner> items =
                call(api -> api.listSelfHostedRunnersForRepo("owner", "repo").all());

        final List<GitHubRunner> once = ActionsCatalogFixtures.runners().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners", 2);
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runners/deprecations/version",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerVersionDeprecation.class, "runner-version-deprecation.json")));

        final Optional<GitHubRunnerVersionDeprecation> result =
                call(api -> api.getRunnerVersionDeprecationForRepo("owner", "repo", "version"));

        assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecation());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/deprecations/version");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runners/deprecations/version");
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/runners/deprecations/version", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerVersionDeprecation> result =
                call(api -> api.getRunnerVersionDeprecationForRepo("owner", "repo", "version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/deprecations/version");
    }

    @Test
    void listRunnerApplicationsForRepo_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runners/downloads",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = call(api -> api.listRunnerApplicationsForRepo("owner", "repo"));

        assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/downloads");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runners/downloads");
    }

    @Test
    void generateRunnerJitconfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnerJitConfig.class, "runner-jit-config.json")));

        final GitHubRunnerJitConfig result = call(api -> api.generateRunnerJitconfigForRepo(
                "owner", "repo", ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfig());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/generate-jitconfig");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/actions/runners/generate-jitconfig", "Content-Type", "application/json");
    }

    @Test
    void generateRunnerJitconfigForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runners/generate-jitconfig", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request = api -> api.generateRunnerJitconfigForRepo(
                "owner", "repo", ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/generate-jitconfig");
    }

    @Test
    void createRegistrationTokenForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runners/registration-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRegistrationTokenForRepo("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/registration-token");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runners/registration-token");
    }

    @Test
    void createRegistrationTokenForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runners/registration-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.createRegistrationTokenForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/registration-token");
    }

    @Test
    void createRemoveTokenForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runners/remove-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRemoveTokenForRepo("owner", "repo"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/remove-token");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runners/remove-token");
    }

    @Test
    void createRemoveTokenForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runners/remove-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.createRemoveTokenForRepo("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/remove-token");
    }

    @Test
    void getSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runners/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result =
                call(api -> api.getSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runner());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runners/3000000000");
    }

    @Test
    void getSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/runners/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunner> result =
                call(api -> api.getSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runners/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSelfHostedRunnerFromRepo("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runners/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnersApi> request =
                api -> api.deleteSelfHostedRunnerFromRepo("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000");
    }

    @Test
    void listLabelsForSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final Optional<GitHubRunnerLabels> result =
                call(api -> api.listLabelsForSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void listLabelsForSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerLabels> result =
                call(api -> api.listLabelsForSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = call(api -> api.addCustomLabelsToSelfHostedRunnerForRepo(
                "owner",
                "repo",
                3_000_000_000L,
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.addCustomLabelsToSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = call(api -> api.setCustomLabelsForSelfHostedRunnerForRepo(
                "owner",
                "repo",
                3_000_000_000L,
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload()));
        HTTP.verifyHeader(
                PUT, "/repos/owner/repo/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.setCustomLabelsForSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                call(api -> api.removeAllCustomLabelsFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeAllCustomLabelsFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/actions/runners/3000000000/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                call(api -> api.removeCustomLabelFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, "name"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels/name");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForRepo_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels/name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeCustomLabelFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runners/3000000000/labels/name");
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runners",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json"))
                        .header("Link", "<" + base + "/enterprises/enterprise/actions/runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json")));

        final List<GitHubRunner> items =
                call(api -> api.listSelfHostedRunnersForEnterprise("enterprise").all());

        final List<GitHubRunner> once =
                ActionsCatalogFixtures.runnersForEnterprise().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners", 2);
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runners/deprecations/version",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerVersionDeprecationForEnterprise.class,
                        "runner-version-deprecation-for-enterprise.json")));

        final Optional<GitHubRunnerVersionDeprecationForEnterprise> result =
                call(api -> api.getRunnerVersionDeprecationForEnterprise("enterprise", "version"));

        assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecationForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/deprecations/version");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/runners/deprecations/version");
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/runners/deprecations/version", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerVersionDeprecationForEnterprise> result =
                call(api -> api.getRunnerVersionDeprecationForEnterprise("enterprise", "version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/deprecations/version");
    }

    @Test
    void listRunnerApplicationsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runners/downloads",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = call(api -> api.listRunnerApplicationsForEnterprise("enterprise"));

        assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/downloads");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/runners/downloads");
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerJitConfigForEnterprise.class, "runner-jit-config-for-enterprise.json")));

        final GitHubRunnerJitConfigForEnterprise result = call(api -> api.generateRunnerJitconfigForEnterprise(
                "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfigForEnterprise());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/generate-jitconfig");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/runners/generate-jitconfig",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/actions/runners/generate-jitconfig", "Content-Type", "application/json");
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/runners/generate-jitconfig", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.generateRunnerJitconfigForEnterprise(
                        "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/generate-jitconfig");
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/runners/registration-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRegistrationTokenForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/registration-token");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/actions/runners/registration-token");
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/runners/registration-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.createRegistrationTokenForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/registration-token");
    }

    @Test
    void createRemoveTokenForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/runners/remove-token",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = call(api -> api.createRemoveTokenForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/remove-token");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/actions/runners/remove-token");
    }

    @Test
    void createRemoveTokenForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/runners/remove-token", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.createRemoveTokenForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/remove-token");
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runners/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result =
                call(api -> api.getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runner());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/runners/3000000000");
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/runners/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunner> result =
                call(api -> api.getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/runners/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/runners/3000000000");
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/runners/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsSelfHostedRunnersApi> request =
                api -> api.deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000");
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final Optional<GitHubRunnerLabelsForEnterprise> result =
                call(api -> api.listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.runnerLabelsForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());

        final Optional<GitHubRunnerLabelsForEnterprise> result =
                call(api -> api.listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result = call(api -> api.addCustomLabelsToSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.addCustomLabelsToSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result = call(api -> api.setCustomLabelsForSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runners/3000000000/labels");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.json(
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/actions/runners/3000000000/labels", "Content-Type", "application/json");
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.setCustomLabelsForSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runners/3000000000/labels",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result =
                call(api -> api.removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runners/3000000000/labels/name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result = call(
                api -> api.removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels/name");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels/name");
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/runners/3000000000/labels/name",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsSelfHostedRunnersApi, Object> request =
                api -> api.removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/runners/3000000000/labels/name");
    }
}
