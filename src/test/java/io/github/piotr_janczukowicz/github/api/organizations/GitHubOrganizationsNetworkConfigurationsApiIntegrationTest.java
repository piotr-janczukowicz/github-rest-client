package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubOrganizationsNetworkConfigurationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsNetworkConfigurationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsNetworkConfigurationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsNetworkConfigurationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsNetworkConfigurationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/settings/network-configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubNetworkConfigurationsPage.class, "network-configurations-page.json"))
                        .header("Link", "<" + base + "/orgs/org/settings/network-configurations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubNetworkConfigurationsPage.class, "network-configurations-page.json")));

        final List<GitHubNetworkConfiguration> items =
                call(api -> api.listNetworkConfigurationsForOrg("org").all());

        final List<GitHubNetworkConfiguration> once =
                OrganizationsCatalogFixtures.networkConfigurationsPage().networkConfigurations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/settings/network-configurations", 2);
    }

    @Test
    void createNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/settings/network-configurations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = call(api -> api.createNetworkConfigurationForOrg(
                "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(POST, "/orgs/org/settings/network-configurations");
        HTTP.verifyBody(
                POST,
                "/orgs/org/settings/network-configurations",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createNetworkConfigurationPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/settings/network-configurations", "Content-Type", "application/json");
    }

    @Test
    void createNetworkConfigurationForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/settings/network-configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsNetworkConfigurationsApi, Object> request =
                api -> api.createNetworkConfigurationForOrg(
                        "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/settings/network-configurations");
    }

    @Test
    void getNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final Optional<GitHubNetworkConfiguration> result =
                call(api -> api.getNetworkConfigurationForOrg("org", "network_configuration_id"));

        assertThat(result).contains(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/settings/network-configurations/network_configuration_id");
        HTTP.verifyAbsentBody(GET, "/orgs/org/settings/network-configurations/network_configuration_id");
    }

    @Test
    void getNetworkConfigurationForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubNetworkConfiguration> result =
                call(api -> api.getNetworkConfigurationForOrg("org", "network_configuration_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/settings/network-configurations/network_configuration_id");
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = call(api -> api.updateNetworkConfigurationForOrg(
                "org", "network_configuration_id", OrganizationsCatalogFixtures.updateNetworkConfigurationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
        HTTP.verifyRequested(PATCH, "/orgs/org/settings/network-configurations/network_configuration_id");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateNetworkConfigurationPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsNetworkConfigurationsApi, Object> request =
                api -> api.updateNetworkConfigurationForOrg(
                        "org",
                        "network_configuration_id",
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/settings/network-configurations/network_configuration_id");
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteNetworkConfigurationFromOrg("org", "network_configuration_id"));

        HTTP.verifyRequested(DELETE, "/orgs/org/settings/network-configurations/network_configuration_id");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/settings/network-configurations/network_configuration_id");
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/settings/network-configurations/network_configuration_id",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsNetworkConfigurationsApi> request =
                api -> api.deleteNetworkConfigurationFromOrg("org", "network_configuration_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/settings/network-configurations/network_configuration_id");
    }

    @Test
    void getNetworkSettingsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/settings/network-settings/network_settings_id",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubNetworkSettings.class, "network-settings.json")));

        final Optional<GitHubNetworkSettings> result =
                call(api -> api.getNetworkSettingsForOrg("org", "network_settings_id"));

        assertThat(result).contains(CommonCatalogFixtures.networkSettings());
        HTTP.verifyRequested(GET, "/orgs/org/settings/network-settings/network_settings_id");
        HTTP.verifyAbsentBody(GET, "/orgs/org/settings/network-settings/network_settings_id");
    }

    @Test
    void getNetworkSettingsForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/settings/network-settings/network_settings_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubNetworkSettings> result =
                call(api -> api.getNetworkSettingsForOrg("org", "network_settings_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/settings/network-settings/network_settings_id");
    }
}
