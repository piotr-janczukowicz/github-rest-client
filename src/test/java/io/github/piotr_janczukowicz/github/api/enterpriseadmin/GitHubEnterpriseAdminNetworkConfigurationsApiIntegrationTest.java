package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkConfiguration;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkSettings;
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
class GitHubEnterpriseAdminNetworkConfigurationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminNetworkConfigurationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminNetworkConfigurationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminNetworkConfigurationsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminNetworkConfigurationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/network-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubEnterpriseNetworkConfigurationsPage.class,
                                "enterprise-network-configurations-page.json"))
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/network-configurations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubEnterpriseNetworkConfigurationsPage.class,
                        "enterprise-network-configurations-page.json")));

        final List<GitHubNetworkConfiguration> items = call(
                api -> api.listNetworkConfigurationsForEnterprise("enterprise").all());

        final List<GitHubNetworkConfiguration> once =
                EnterpriseAdminCatalogFixtures.enterpriseNetworkConfigurationsPage()
                        .networkConfigurations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/network-configurations", 2);
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/network-configurations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = call(api -> api.createNetworkConfigurationForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/network-configurations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/network-configurations",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/network-configurations", "Content-Type", "application/json");
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/network-configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminNetworkConfigurationsApi, Object> request =
                api -> api.createNetworkConfigurationForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/network-configurations");
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final Optional<GitHubNetworkConfiguration> result =
                call(api -> api.getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id"));

        assertThat(result).contains(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/network-configurations/network_configuration_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/network-configurations/network_configuration_id");
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubNetworkConfiguration> result =
                call(api -> api.getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/network-configurations/network_configuration_id");
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = call(api -> api.updateNetworkConfigurationForEnterprise(
                "enterprise",
                "network_configuration_id",
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/network-configurations/network_configuration_id");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminNetworkConfigurationsApi, Object> request =
                api -> api.updateNetworkConfigurationForEnterprise(
                        "enterprise",
                        "network_configuration_id",
                        EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/network-configurations/network_configuration_id");
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/network-configurations/network_configuration_id");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/network-configurations/network_configuration_id");
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminNetworkConfigurationsApi> request =
                api -> api.deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/network-configurations/network_configuration_id");
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/network-settings/network_settings_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkSettings.class, "network-settings.json")));

        final Optional<GitHubNetworkSettings> result =
                call(api -> api.getNetworkSettingsForEnterprise("enterprise", "network_settings_id"));

        assertThat(result).contains(CommonCatalogFixtures.networkSettings());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/network-settings/network_settings_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/network-settings/network_settings_id");
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/network-settings/network_settings_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubNetworkSettings> result =
                call(api -> api.getNetworkSettingsForEnterprise("enterprise", "network_settings_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/network-settings/network_settings_id");
    }
}
