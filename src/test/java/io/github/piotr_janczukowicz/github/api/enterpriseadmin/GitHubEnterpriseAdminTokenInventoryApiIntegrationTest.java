package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminTokenInventoryApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminTokenInventoryApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminTokenInventoryApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEnterpriseTokenInventory_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/credentials",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubEnterpriseTokenInventoryItem.class,
                                        "enterprise-token-inventory-item.json")
                                + "]")
                        .header("Link", "<" + base + "/enterprises/enterprise/credentials?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubEnterpriseTokenInventoryItem.class, "enterprise-token-inventory-item.json")
                        + "]"));

        final List<GitHubEnterpriseTokenInventoryItem> items =
                call(api -> api.listEnterpriseTokenInventory("enterprise").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem(),
                        EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/credentials", 2);
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credentials/exports",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final GitHubEnterpriseTokenInventoryExport result = call(api -> api.createEnterpriseTokenInventoryExport(
                "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credentials/exports");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/credentials/exports",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/credentials/exports", "Content-Type", "application/json");
    }

    @Test
    void createEnterpriseTokenInventoryExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/credentials/exports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminTokenInventoryApi, Object> request =
                api -> api.createEnterpriseTokenInventoryExport(
                        "enterprise", EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credentials/exports");
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/credentials/exports",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final GitHubEnterpriseTokenInventoryExport result =
                call(api -> api.createEnterpriseTokenInventoryExport("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credentials/exports");
        HTTP.verifyAbsentBody(POST, "/enterprises/enterprise/credentials/exports");
    }

    @Test
    void createEnterpriseTokenInventoryExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/credentials/exports", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminTokenInventoryApi, Object> request =
                api -> api.createEnterpriseTokenInventoryExport("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/credentials/exports");
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/credentials/exports/export_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseTokenInventoryExport.class, "enterprise-token-inventory-export.json")));

        final Optional<GitHubEnterpriseTokenInventoryExport> result =
                call(api -> api.getEnterpriseTokenInventoryExport("enterprise", "export_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryExport());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/credentials/exports/export_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/credentials/exports/export_id");
    }

    @Test
    void getEnterpriseTokenInventoryExport_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/credentials/exports/export_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnterpriseTokenInventoryExport> result =
                call(api -> api.getEnterpriseTokenInventoryExport("enterprise", "export_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/credentials/exports/export_id");
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/enterprises/enterprise/credentials/exports/export_id", "https://github.example.test/files/1", 302);

        final Optional<URI> location =
                call(api -> api.getEnterpriseTokenInventoryExportLocation("enterprise", "export_id"));

        assertThat(location.map(URI::toString)).contains("https://github.example.test/files/1");
    }

    @Test
    void getEnterpriseTokenInventoryExportLocation_shouldReturnEmpty_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/credentials/exports/export_id", StubHttpServer.status(200));

        final Optional<URI> location =
                call(api -> api.getEnterpriseTokenInventoryExportLocation("enterprise", "export_id"));

        assertThat(location).isEmpty();
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/credentials/inventory_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseTokenInventoryItem.class, "enterprise-token-inventory-item.json")));

        final Optional<GitHubEnterpriseTokenInventoryItem> result =
                call(api -> api.getEnterpriseTokenInventoryItem("enterprise", "inventory_id"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.enterpriseTokenInventoryItem());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/credentials/inventory_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/credentials/inventory_id");
    }

    @Test
    void getEnterpriseTokenInventoryItem_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/credentials/inventory_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnterpriseTokenInventoryItem> result =
                call(api -> api.getEnterpriseTokenInventoryItem("enterprise", "inventory_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/credentials/inventory_id");
    }
}
