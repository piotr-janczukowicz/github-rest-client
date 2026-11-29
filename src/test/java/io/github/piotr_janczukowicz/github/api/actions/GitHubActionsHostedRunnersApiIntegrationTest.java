package io.github.piotr_janczukowicz.github.api.actions;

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
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsHostedRunnersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsHostedRunnersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsHostedRunnersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsHostedRunnersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsHostedRunnersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listHostedRunnersForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubActionsHostedRunners.class, "actions-hosted-runners.json"))
                        .header("Link", "<" + base + "/orgs/org/actions/hosted-runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunners.class, "actions-hosted-runners.json")));

        final List<GitHubActionsHostedRunner> items =
                call(api -> api.listHostedRunnersForOrg("org").all());

        final List<GitHubActionsHostedRunner> once =
                ActionsCatalogFixtures.actionsHostedRunners().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners", 2);
    }

    @Test
    void createHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/actions/hosted-runners",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = call(
                api -> api.createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(POST, "/orgs/org/actions/hosted-runners");
        HTTP.verifyBody(
                POST,
                "/orgs/org/actions/hosted-runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createHostedRunnerForOrgPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/actions/hosted-runners", "Content-Type", "application/json");
    }

    @Test
    void createHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/actions/hosted-runners", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.createHostedRunnerForOrg("org", ActionsCatalogFixtures.createHostedRunnerForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/actions/hosted-runners");
    }

    @Test
    void listCustomImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsCustomImages.class, "actions-custom-images.json")));

        final GitHubActionsCustomImages result = call(api -> api.listCustomImagesForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImages());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/custom");
    }

    @Test
    void listCustomImagesForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/images/custom", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request = api -> api.listCustomImagesForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom");
    }

    @Test
    void getCustomImageForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerCustomImage.class, "actions-hosted-runner-custom-image.json")));

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                call(api -> api.getCustomImageForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImage());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void getCustomImageForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                call(api -> api.getCustomImageForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void deleteCustomImageFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomImageFromOrg("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void deleteCustomImageFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsHostedRunnersApi> request =
                api -> api.deleteCustomImageFromOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void listCustomImageVersionsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCustomImageVersions.class, "actions-custom-image-versions.json")));

        final GitHubActionsCustomImageVersions result =
                call(api -> api.listCustomImageVersionsForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImageVersions());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions");
    }

    @Test
    void listCustomImageVersionsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.listCustomImageVersionsForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions");
    }

    @Test
    void getCustomImageVersionForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerCustomImageVersion.class,
                        "actions-hosted-runner-custom-image-version.json")));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                call(api -> api.getCustomImageVersionForOrg("org", 3_000_000_000L, "version"));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void getCustomImageVersionForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                call(api -> api.getCustomImageVersionForOrg("org", 3_000_000_000L, "version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version"));

        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void deleteCustomImageVersionFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsHostedRunnersApi> request =
                api -> api.deleteCustomImageVersionFromOrg("org", 3_000_000_000L, "version");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/github-owned",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerImages.class, "actions-hosted-runner-images.json")));

        final GitHubActionsHostedRunnerImages result = call(api -> api.getHostedRunnersGithubOwnedImagesForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerImages());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/github-owned");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/github-owned");
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/images/github-owned", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersGithubOwnedImagesForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/github-owned");
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/images/partner",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerImages.class, "actions-hosted-runner-images.json")));

        final GitHubActionsHostedRunnerImages result = call(api -> api.getHostedRunnersPartnerImagesForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerImages());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/partner");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/images/partner");
    }

    @Test
    void getHostedRunnersPartnerImagesForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/images/partner", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersPartnerImagesForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/images/partner");
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/limits",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerLimits.class, "actions-hosted-runner-limits.json")));

        final GitHubActionsHostedRunnerLimits result = call(api -> api.getHostedRunnersLimitsForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerLimits());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/limits");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/limits");
    }

    @Test
    void getHostedRunnersLimitsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersLimitsForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/limits");
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/machine-sizes",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerMachineSpecs.class, "actions-hosted-runner-machine-specs.json")));

        final GitHubActionsHostedRunnerMachineSpecs result = call(api -> api.getHostedRunnersMachineSpecsForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerMachineSpecs());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/machine-sizes");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/machine-sizes");
    }

    @Test
    void getHostedRunnersMachineSpecsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/machine-sizes", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersMachineSpecsForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/machine-sizes");
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/platforms",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerPlatforms.class, "actions-hosted-runner-platforms.json")));

        final GitHubActionsHostedRunnerPlatforms result = call(api -> api.getHostedRunnersPlatformsForOrg("org"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerPlatforms());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/platforms");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/platforms");
    }

    @Test
    void getHostedRunnersPlatformsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/platforms", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersPlatformsForOrg("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/platforms");
    }

    @Test
    void getHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final Optional<GitHubActionsHostedRunner> result =
                call(api -> api.getHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/actions/hosted-runners/3000000000");
    }

    @Test
    void getHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunner> result =
                call(api -> api.getHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/actions/hosted-runners/3000000000");
    }

    @Test
    void updateHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = call(api -> api.updateHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(PATCH, "/orgs/org/actions/hosted-runners/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateHostedRunnerForOrgPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/actions/hosted-runners/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request = api -> api.updateHostedRunnerForOrg(
                "org", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/actions/hosted-runners/3000000000");
    }

    @Test
    void deleteHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = call(api -> api.deleteHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/actions/hosted-runners/3000000000");
    }

    @Test
    void deleteHostedRunnerForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.deleteHostedRunnerForOrg("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/actions/hosted-runners/3000000000");
    }

    @Test
    void listHostedRunnersForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubActionsHostedRunnersForEnterprise.class,
                                "actions-hosted-runners-for-enterprise.json"))
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/actions/hosted-runners?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnersForEnterprise.class, "actions-hosted-runners-for-enterprise.json")));

        final List<GitHubActionsHostedRunner> items =
                call(api -> api.listHostedRunnersForEnterprise("enterprise").all());

        final List<GitHubActionsHostedRunner> once =
                ActionsCatalogFixtures.actionsHostedRunnersForEnterprise().runners();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners", 2);
    }

    @Test
    void createHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/actions/hosted-runners",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = call(api -> api.createHostedRunnerForEnterprise(
                "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/hosted-runners");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/actions/hosted-runners",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/actions/hosted-runners", "Content-Type", "application/json");
    }

    @Test
    void createHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/actions/hosted-runners", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request = api -> api.createHostedRunnerForEnterprise(
                "enterprise", ActionsCatalogFixtures.createHostedRunnerForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/actions/hosted-runners");
    }

    @Test
    void listCustomImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCustomImagesForEnterprise.class, "actions-custom-images-for-enterprise.json")));

        final GitHubActionsCustomImagesForEnterprise result =
                call(api -> api.listCustomImagesForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImagesForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom");
    }

    @Test
    void listCustomImagesForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.listCustomImagesForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom");
    }

    @Test
    void getCustomImageForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerCustomImage.class, "actions-hosted-runner-custom-image.json")));

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                call(api -> api.getCustomImageForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImage());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void getCustomImageForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunnerCustomImage> result =
                call(api -> api.getCustomImageForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void deleteCustomImageFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsHostedRunnersApi> request =
                api -> api.deleteCustomImageFromEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000");
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsCustomImageVersionsForEnterprise.class,
                        "actions-custom-image-versions-for-enterprise.json")));

        final GitHubActionsCustomImageVersionsForEnterprise result =
                call(api -> api.listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsCustomImageVersionsForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions");
    }

    @Test
    void listCustomImageVersionsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.listCustomImageVersionsForEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions");
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerCustomImageVersion.class,
                        "actions-hosted-runner-custom-image-version.json")));

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                call(api -> api.getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version"));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunnerCustomImageVersion());
        HTTP.verifyRequested(
                GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
        HTTP.verifyAbsentBody(
                GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void getCustomImageVersionForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunnerCustomImageVersion> result =
                call(api -> api.getCustomImageVersionForEnterprise("enterprise", 3_000_000_000L, "version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version"));

        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
        HTTP.verifyAbsentBody(
                DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void deleteCustomImageVersionFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsHostedRunnersApi> request =
                api -> api.deleteCustomImageVersionFromEnterprise("enterprise", 3_000_000_000L, "version");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/actions/hosted-runners/images/custom/3000000000/versions/version");
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/github-owned",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsGitHubOwnedImagesForEnterprise.class,
                        "actions-git-hub-owned-images-for-enterprise.json")));

        final GitHubActionsGitHubOwnedImagesForEnterprise result =
                call(api -> api.getHostedRunnersGithubOwnedImagesForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsGitHubOwnedImagesForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/github-owned");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/images/github-owned");
    }

    @Test
    void getHostedRunnersGithubOwnedImagesForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/github-owned",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersGithubOwnedImagesForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/github-owned");
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/images/partner",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsPartnerImagesForEnterprise.class, "actions-partner-images-for-enterprise.json")));

        final GitHubActionsPartnerImagesForEnterprise result =
                call(api -> api.getHostedRunnersPartnerImagesForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsPartnerImagesForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/partner");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/images/partner");
    }

    @Test
    void getHostedRunnersPartnerImagesForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET, "/enterprises/enterprise/actions/hosted-runners/images/partner", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersPartnerImagesForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/images/partner");
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/limits",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerLimits.class, "actions-hosted-runner-limits.json")));

        final GitHubActionsHostedRunnerLimits result =
                call(api -> api.getHostedRunnersLimitsForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerLimits());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/limits");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/limits");
    }

    @Test
    void getHostedRunnersLimitsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/hosted-runners/limits", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersLimitsForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/limits");
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/machine-sizes",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerMachineSpecsForEnterprise.class,
                        "actions-hosted-runner-machine-specs-for-enterprise.json")));

        final GitHubActionsHostedRunnerMachineSpecsForEnterprise result =
                call(api -> api.getHostedRunnersMachineSpecsForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerMachineSpecsForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/machine-sizes");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/machine-sizes");
    }

    @Test
    void getHostedRunnersMachineSpecsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/hosted-runners/machine-sizes", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersMachineSpecsForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/machine-sizes");
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/platforms",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubActionsHostedRunnerPlatformsForEnterprise.class,
                        "actions-hosted-runner-platforms-for-enterprise.json")));

        final GitHubActionsHostedRunnerPlatformsForEnterprise result =
                call(api -> api.getHostedRunnersPlatformsForEnterprise("enterprise"));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunnerPlatformsForEnterprise());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/platforms");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/platforms");
    }

    @Test
    void getHostedRunnersPlatformsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/actions/hosted-runners/platforms", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.getHostedRunnersPlatformsForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/platforms");
    }

    @Test
    void getHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final Optional<GitHubActionsHostedRunner> result =
                call(api -> api.getHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/actions/hosted-runners/3000000000");
    }

    @Test
    void getHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubActionsHostedRunner> result =
                call(api -> api.getHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/actions/hosted-runners/3000000000");
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result = call(api -> api.updateHostedRunnerForEnterprise(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/hosted-runners/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload()));
        HTTP.verifyHeader(
                PATCH, "/enterprises/enterprise/actions/hosted-runners/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request = api -> api.updateHostedRunnerForEnterprise(
                "enterprise", 3_000_000_000L, ActionsCatalogFixtures.updateHostedRunnerForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/actions/hosted-runners/3000000000");
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/actions/hosted-runners/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubActionsHostedRunner.class, "actions-hosted-runner.json")));

        final GitHubActionsHostedRunner result =
                call(api -> api.deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.actionsHostedRunner());
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/hosted-runners/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/actions/hosted-runners/3000000000");
    }

    @Test
    void deleteHostedRunnerForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/actions/hosted-runners/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsHostedRunnersApi, Object> request =
                api -> api.deleteHostedRunnerForEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/actions/hosted-runners/3000000000");
    }
}
