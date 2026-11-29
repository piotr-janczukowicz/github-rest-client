package io.github.piotr_janczukowicz.github.api.secretscanning;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubSecretScanningAlertsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubSecretScanningAlertsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubSecretScanningAlertsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAlertsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/secret-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/secret-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationSecretScanningAlert.class, "organization-secret-scanning-alert.json")
                        + "]"));

        final List<GitHubOrganizationSecretScanningAlert> items =
                call(api -> api.listAlertsForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.organizationSecretScanningAlert(),
                        SecretScanningCatalogFixtures.organizationSecretScanningAlert());
        HTTP.verifyRequested(GET, "/orgs/org/secret-scanning/alerts", 2);
    }

    @Test
    void listAlertsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json")
                                + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/secret-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubSecretScanningAlert.class, "secret-scanning-alert.json") + "]"));

        final List<GitHubSecretScanningAlert> items =
                call(api -> api.listAlertsForRepo("owner", "repo").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningAlert(),
                        SecretScanningCatalogFixtures.secretScanningAlert());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/alerts", 2);
    }

    @Test
    void getAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/alerts/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningAlertWithMetadata.class, "secret-scanning-alert-with-metadata.json")));

        final Optional<GitHubSecretScanningAlertWithMetadata> result =
                call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.secretScanningAlertWithMetadata());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000", "hide_secret");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000");
    }

    @Test
    void getAlert_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubSecretScanningAlertWithMetadata> result =
                call(api -> api.getAlert("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000");
    }

    @Test
    void updateAlert_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/secret-scanning/alerts/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningAlertWithMetadata.class, "secret-scanning-alert-with-metadata.json")));

        final GitHubSecretScanningAlertWithMetadata result = call(api -> api.updateAlert(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningAlertPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningAlertWithMetadata());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/secret-scanning/alerts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/secret-scanning/alerts/3000000000",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.updateSecretScanningAlertPayload()));
        HTTP.verifyHeader(
                PATCH, "/repos/owner/repo/secret-scanning/alerts/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateAlert_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/secret-scanning/alerts/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningAlertsApi, Object> request = api -> api.updateAlert(
                "owner", "repo", 3_000_000_000L, SecretScanningCatalogFixtures.updateSecretScanningAlertPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/secret-scanning/alerts/3000000000");
    }

    @Test
    void listLocationsForAlert_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/alerts/3000000000/locations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubSecretScanningLocation.class, "secret-scanning-location.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/secret-scanning/alerts/3000000000/locations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSecretScanningLocation.class, "secret-scanning-location.json")
                                + "]"));

        final List<GitHubSecretScanningLocation> items = call(api ->
                api.listLocationsForAlert("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.secretScanningLocation(),
                        SecretScanningCatalogFixtures.secretScanningLocation());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/alerts/3000000000/locations", 2);
    }

    @Test
    void createPushProtectionBypass_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/secret-scanning/push-protection-bypasses",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningPushProtectionBypass.class,
                        "secret-scanning-push-protection-bypass.json")));

        final GitHubSecretScanningPushProtectionBypass result = call(api -> api.createPushProtectionBypass(
                "owner", "repo", SecretScanningCatalogFixtures.createPushProtectionBypassPayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPushProtectionBypass());
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/push-protection-bypasses");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/secret-scanning/push-protection-bypasses",
                GitHubApiStubSupport.json(SecretScanningCatalogFixtures.createPushProtectionBypassPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/secret-scanning/push-protection-bypasses", "Content-Type", "application/json");
    }

    @Test
    void createPushProtectionBypass_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/secret-scanning/push-protection-bypasses", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningAlertsApi, Object> request = api -> api.createPushProtectionBypass(
                "owner", "repo", SecretScanningCatalogFixtures.createPushProtectionBypassPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/secret-scanning/push-protection-bypasses");
    }

    @Test
    void getScanHistory_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/secret-scanning/scan-history",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSecretScanningScanHistory.class, "secret-scanning-scan-history.json")));

        final GitHubSecretScanningScanHistory result = call(api -> api.getScanHistory("owner", "repo"));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningScanHistory());
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/scan-history");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/secret-scanning/scan-history");
    }

    @Test
    void getScanHistory_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/secret-scanning/scan-history", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningAlertsApi, Object> request = api -> api.getScanHistory("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/secret-scanning/scan-history");
    }

    @Test
    void listAlertsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationSecretScanningAlert.class,
                                        "organization-secret-scanning-alert.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/secret-scanning/alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationSecretScanningAlert.class, "organization-secret-scanning-alert.json")
                        + "]"));

        final List<GitHubOrganizationSecretScanningAlert> items =
                call(api -> api.listAlertsForEnterprise("enterprise").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.organizationSecretScanningAlert(),
                        SecretScanningCatalogFixtures.organizationSecretScanningAlert());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/alerts", 2);
    }

    @Test
    void listPublicMonitoringAlertsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/secret-scanning/public-monitoring-alerts?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")
                                + "]"));

        final List<GitHubPublicMonitoringAlert> items = call(
                api -> api.listPublicMonitoringAlertsForEnterprise("enterprise").all());

        assertThat(items)
                .containsExactly(
                        SecretScanningCatalogFixtures.publicMonitoringAlert(),
                        SecretScanningCatalogFixtures.publicMonitoringAlert());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts", 2);
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")));

        final Optional<GitHubPublicMonitoringAlert> result =
                call(api -> api.getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(SecretScanningCatalogFixtures.publicMonitoringAlert());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
    }

    @Test
    void getPublicMonitoringAlertForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubPublicMonitoringAlert> result =
                call(api -> api.getPublicMonitoringAlertForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubPublicMonitoringAlert.class, "public-monitoring-alert.json")));

        final GitHubPublicMonitoringAlert result = call(api -> api.updatePublicMonitoringAlertForEnterprise(
                "enterprise",
                3_000_000_000L,
                SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload()));

        assertThat(result).isEqualTo(SecretScanningCatalogFixtures.publicMonitoringAlert());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                GitHubApiStubSupport.json(
                        SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updatePublicMonitoringAlertForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubSecretScanningAlertsApi, Object> request =
                api -> api.updatePublicMonitoringAlertForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        SecretScanningCatalogFixtures.updatePublicMonitoringAlertForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/secret-scanning/public-monitoring-alerts/3000000000");
    }
}
