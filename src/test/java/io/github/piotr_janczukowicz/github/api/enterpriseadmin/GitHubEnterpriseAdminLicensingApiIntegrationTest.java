package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAdvancedSecurityActiveCommitters;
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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitHubEnterpriseAdminLicensingApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminLicensingApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminLicensingApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminLicensingApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminLicensingApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getConsumedLicenses_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/consumed-licenses",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetConsumedLicenses.class, "get-consumed-licenses.json")));

        final GitHubGetConsumedLicenses result = call(api -> api.getConsumedLicenses("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getConsumedLicenses());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/consumed-licenses");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/consumed-licenses", "per_page");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/consumed-licenses", "page");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/consumed-licenses");
    }

    @Test
    void getConsumedLicenses_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/consumed-licenses", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request =
                api -> api.getConsumedLicenses("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/consumed-licenses");
    }

    @Test
    void getLicenseSyncStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/license-sync-status",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetLicenseSyncStatus.class, "get-license-sync-status.json")));

        final GitHubGetLicenseSyncStatus result = call(api -> api.getLicenseSyncStatus("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getLicenseSyncStatus());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/license-sync-status");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/license-sync-status");
    }

    @Test
    void getLicenseSyncStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/license-sync-status", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request =
                api -> api.getLicenseSyncStatus("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/license-sync-status");
    }

    @Test
    void downloadServerLicense_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/server-licenses/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadServerLicense("enterprise", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/server-licenses/download");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/server-licenses/download");
        HTTP.verifyHeader(
                GET,
                "/enterprises/enterprise/server-licenses/download",
                "Accept",
                "application/octet-stream, */*;q=0.1");
    }

    @Test
    void downloadServerLicense_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/server-licenses/download",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.downloadServerLicense("enterprise", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void getGithubAdvancedSecurityBillingGhe_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/settings/billing/advanced-security",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubAdvancedSecurityActiveCommitters.class, "advanced-security-active-committers.json")));

        final GitHubAdvancedSecurityActiveCommitters result =
                call(api -> api.getGithubAdvancedSecurityBillingGhe("enterprise"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.advancedSecurityActiveCommitters());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/advanced-security");
        HTTP.verifyNoQueryParam(
                GET, "/enterprises/enterprise/settings/billing/advanced-security", "advanced_security_product");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/advanced-security", "per_page");
        HTTP.verifyNoQueryParam(GET, "/enterprises/enterprise/settings/billing/advanced-security", "page");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/settings/billing/advanced-security");
    }

    @Test
    void getGithubAdvancedSecurityBillingGhe_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/settings/billing/advanced-security", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request =
                api -> api.getGithubAdvancedSecurityBillingGhe("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/settings/billing/advanced-security");
    }

    @Test
    void listVss_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/visual-studio-subscriptions",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubVisualStudioSubscriptionsPage.class, "visual-studio-subscriptions-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/visual-studio-subscriptions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubVisualStudioSubscriptionsPage.class, "visual-studio-subscriptions-page.json")));

        final List<GitHubVisualStudioSubscriptionAssignment> items =
                call(api -> api.listVss("enterprise").all());

        final List<GitHubVisualStudioSubscriptionAssignment> once =
                EnterpriseAdminCatalogFixtures.visualStudioSubscriptionsPage().visualStudioSubscriptions();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/visual-studio-subscriptions", 2);
    }

    @Test
    void updateVssManualMatch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubVisualStudioSubscriptionAssignment.class, "visual-studio-subscription-assignment.json")));

        final GitHubVisualStudioSubscriptionAssignment result = call(api -> api.updateVssManualMatch(
                "enterprise",
                "visual_studio_subscription_id",
                EnterpriseAdminCatalogFixtures.updateVssManualMatchPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.visualStudioSubscriptionAssignment());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateVssManualMatchPayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateVssManualMatch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request = api -> api.updateVssManualMatch(
                "enterprise",
                "visual_studio_subscription_id",
                EnterpriseAdminCatalogFixtures.updateVssManualMatchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id");
    }

    @Test
    void deleteVssManualMatch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubVisualStudioSubscriptionAssignment.class, "visual-studio-subscription-assignment.json")));

        final GitHubVisualStudioSubscriptionAssignment result =
                call(api -> api.deleteVssManualMatch("enterprise", "visual_studio_subscription_id"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.visualStudioSubscriptionAssignment());
        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id");
        HTTP.verifyAbsentBody(
                DELETE, "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id");
    }

    @Test
    void deleteVssManualMatch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request =
                api -> api.deleteVssManualMatch("enterprise", "visual_studio_subscription_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/enterprises/enterprise/visual-studio-subscriptions/visual_studio_subscription_id");
    }

    @Test
    void getLicenseInformation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprise/settings/license",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubLicenseInfo.class, "license-info.json")));

        final GitHubLicenseInfo result = call(GitHubEnterpriseAdminLicensingApi::getLicenseInformation);

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.licenseInfo());
        HTTP.verifyRequested(GET, "/enterprise/settings/license");
        HTTP.verifyAbsentBody(GET, "/enterprise/settings/license");
    }

    @Test
    void getLicenseInformation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprise/settings/license", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLicensingApi, Object> request =
                GitHubEnterpriseAdminLicensingApi::getLicenseInformation;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprise/settings/license");
    }
}
