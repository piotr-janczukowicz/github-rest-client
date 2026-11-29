package io.github.piotr_janczukowicz.github.api.codesecurity;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCodeSecurityApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCodeSecurityApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCodeSecurityApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCodeSecurityApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCodeSecurityApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getConfigurationsForEnterprise_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-security/configurations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/code-security/configurations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                        + "]"));

        final List<GitHubCodeSecurityConfiguration> items =
                call(api -> api.getConfigurationsForEnterprise("enterprise").all());

        assertThat(items)
                .containsExactly(
                        CodeSecurityCatalogFixtures.codeSecurityConfiguration(),
                        CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-security/configurations", 2);
    }

    @Test
    void createConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/code-security/configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result = call(api -> api.createConfigurationForEnterprise(
                "enterprise", CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload()));

        assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/code-security/configurations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/code-security/configurations",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/code-security/configurations", "Content-Type", "application/json");
    }

    @Test
    void createConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/code-security/configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request = api -> api.createConfigurationForEnterprise(
                "enterprise", CodeSecurityCatalogFixtures.createConfigurationForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/code-security/configurations");
    }

    @Test
    void getDefaultConfigurationsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-security/configurations/defaults",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityDefaultConfiguration.class,
                                "code-security-default-configuration.json")
                        + "]"));

        final List<GitHubCodeSecurityDefaultConfiguration> result =
                call(api -> api.getDefaultConfigurationsForEnterprise("enterprise"));

        assertThat(result).containsExactly(CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-security/configurations/defaults");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/code-security/configurations/defaults");
    }

    @Test
    void getSingleConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result =
                call(api -> api.getSingleConfigurationForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-security/configurations/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/code-security/configurations/3000000000");
    }

    @Test
    void getSingleConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeSecurityConfiguration> result =
                call(api -> api.getSingleConfigurationForEnterprise("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-security/configurations/3000000000");
    }

    @Test
    void updateEnterpriseConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result = call(api -> api.updateEnterpriseConfiguration(
                "enterprise", 3_000_000_000L, CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload()));

        assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code-security/configurations/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateEnterpriseConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request = api -> api.updateEnterpriseConfiguration(
                "enterprise", 3_000_000_000L, CodeSecurityCatalogFixtures.updateEnterpriseConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/code-security/configurations/3000000000");
    }

    @Test
    void deleteConfigurationForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteConfigurationForEnterprise("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/code-security/configurations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/code-security/configurations/3000000000");
    }

    @Test
    void deleteConfigurationForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/code-security/configurations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeSecurityApi> request =
                api -> api.deleteConfigurationForEnterprise("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/code-security/configurations/3000000000");
    }

    @Test
    void attachEnterpriseConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/code-security/configurations/3000000000/attach",
                GitHubApiStubSupport.noContent());

        run(api -> api.attachEnterpriseConfiguration(
                "enterprise", 3_000_000_000L, CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload()));

        HTTP.verifyRequested(POST, "/enterprises/enterprise/code-security/configurations/3000000000/attach");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/code-security/configurations/3000000000/attach",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/code-security/configurations/3000000000/attach",
                "Content-Type",
                "application/json");
    }

    @Test
    void attachEnterpriseConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/code-security/configurations/3000000000/attach",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeSecurityApi> request = api -> api.attachEnterpriseConfiguration(
                "enterprise", 3_000_000_000L, CodeSecurityCatalogFixtures.attachEnterpriseConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/code-security/configurations/3000000000/attach");
    }

    @Test
    void setConfigurationAsDefaultForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/code-security/configurations/3000000000/defaults",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetConfigurationAsDefaultForEnterpriseResponse.class,
                        "set-configuration-as-default-for-enterprise-response.json")));

        final GitHubSetConfigurationAsDefaultForEnterpriseResponse result =
                call(api -> api.setConfigurationAsDefaultForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload()));

        assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterpriseResponse());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/code-security/configurations/3000000000/defaults");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/code-security/configurations/3000000000/defaults",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/code-security/configurations/3000000000/defaults",
                "Content-Type",
                "application/json");
    }

    @Test
    void setConfigurationAsDefaultForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/code-security/configurations/3000000000/defaults",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request = api -> api.setConfigurationAsDefaultForEnterprise(
                "enterprise",
                3_000_000_000L,
                CodeSecurityCatalogFixtures.setConfigurationAsDefaultForEnterprisePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/code-security/configurations/3000000000/defaults");
    }

    @Test
    void getRepositoriesForEnterpriseConfiguration_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/code-security/configurations/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/code-security/configurations/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityConfigurationRepositories.class,
                                "code-security-configuration-repositories.json")
                        + "]"));

        final List<GitHubCodeSecurityConfigurationRepositories> items =
                call(api -> api.getRepositoriesForEnterpriseConfiguration("enterprise", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories(),
                        CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/code-security/configurations/3000000000/repositories", 2);
    }

    @Test
    void getConfigurationsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/code-security/configurations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/code-security/configurations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")
                        + "]"));

        final List<GitHubCodeSecurityConfiguration> items =
                call(api -> api.getConfigurationsForOrg("org").all());

        assertThat(items)
                .containsExactly(
                        CodeSecurityCatalogFixtures.codeSecurityConfiguration(),
                        CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/code-security/configurations", 2);
    }

    @Test
    void createConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/code-security/configurations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final GitHubCodeSecurityConfiguration result =
                call(api -> api.createConfiguration("org", CodeSecurityCatalogFixtures.createConfigurationPayload()));

        assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(POST, "/orgs/org/code-security/configurations");
        HTTP.verifyBody(
                POST,
                "/orgs/org/code-security/configurations",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.createConfigurationPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/code-security/configurations", "Content-Type", "application/json");
    }

    @Test
    void createConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/code-security/configurations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request =
                api -> api.createConfiguration("org", CodeSecurityCatalogFixtures.createConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/code-security/configurations");
    }

    @Test
    void getDefaultConfigurations_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/code-security/configurations/defaults",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityDefaultConfiguration.class,
                                "code-security-default-configuration.json")
                        + "]"));

        final List<GitHubCodeSecurityDefaultConfiguration> result = call(api -> api.getDefaultConfigurations("org"));

        assertThat(result).containsExactly(CodeSecurityCatalogFixtures.codeSecurityDefaultConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/code-security/configurations/defaults");
        HTTP.verifyAbsentBody(GET, "/orgs/org/code-security/configurations/defaults");
    }

    @Test
    void detachConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/code-security/configurations/detach", GitHubApiStubSupport.noContent());

        run(api -> api.detachConfiguration("org", CodeSecurityCatalogFixtures.detachConfigurationPayload()));

        HTTP.verifyRequested(DELETE, "/orgs/org/code-security/configurations/detach");
        HTTP.verifyBody(
                DELETE,
                "/orgs/org/code-security/configurations/detach",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.detachConfigurationPayload()));
        HTTP.verifyHeader(DELETE, "/orgs/org/code-security/configurations/detach", "Content-Type", "application/json");
    }

    @Test
    void detachConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/code-security/configurations/detach", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeSecurityApi> request =
                api -> api.detachConfiguration("org", CodeSecurityCatalogFixtures.detachConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/code-security/configurations/detach");
    }

    @Test
    void getConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/code-security/configurations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result =
                call(api -> api.getConfiguration("org", 3_000_000_000L));

        assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(GET, "/orgs/org/code-security/configurations/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/code-security/configurations/3000000000");
    }

    @Test
    void getConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/code-security/configurations/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCodeSecurityConfiguration> result =
                call(api -> api.getConfiguration("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/code-security/configurations/3000000000");
    }

    @Test
    void updateConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/code-security/configurations/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfiguration.class, "code-security-configuration.json")));

        final Optional<GitHubCodeSecurityConfiguration> result = call(api -> api.updateConfiguration(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload()));

        assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfiguration());
        HTTP.verifyRequested(PATCH, "/orgs/org/code-security/configurations/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/code-security/configurations/3000000000",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.updateConfigurationPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/code-security/configurations/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/code-security/configurations/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request = api -> api.updateConfiguration(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/code-security/configurations/3000000000");
    }

    @Test
    void updateConfiguration_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PATCH, "/orgs/org/code-security/configurations/3000000000", GitHubApiStubSupport.noContent());

        final Optional<GitHubCodeSecurityConfiguration> result = call(api -> api.updateConfiguration(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.updateConfigurationPayload()));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(PATCH, "/orgs/org/code-security/configurations/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/code-security/configurations/3000000000",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.updateConfigurationPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/code-security/configurations/3000000000", "Content-Type", "application/json");
    }

    @Test
    void deleteConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/code-security/configurations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteConfiguration("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/code-security/configurations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/code-security/configurations/3000000000");
    }

    @Test
    void deleteConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/code-security/configurations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeSecurityApi> request = api -> api.deleteConfiguration("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/code-security/configurations/3000000000");
    }

    @Test
    void attachConfiguration_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/code-security/configurations/3000000000/attach", GitHubApiStubSupport.noContent());

        run(api -> api.attachConfiguration(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.attachConfigurationPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/code-security/configurations/3000000000/attach");
        HTTP.verifyBody(
                POST,
                "/orgs/org/code-security/configurations/3000000000/attach",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.attachConfigurationPayload()));
        HTTP.verifyHeader(
                POST, "/orgs/org/code-security/configurations/3000000000/attach", "Content-Type", "application/json");
    }

    @Test
    void attachConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/code-security/configurations/3000000000/attach", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCodeSecurityApi> request = api -> api.attachConfiguration(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.attachConfigurationPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/code-security/configurations/3000000000/attach");
    }

    @Test
    void setConfigurationAsDefault_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/code-security/configurations/3000000000/defaults",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetConfigurationAsDefaultResponse.class, "set-configuration-as-default-response.json")));

        final GitHubSetConfigurationAsDefaultResponse result = call(api -> api.setConfigurationAsDefault(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload()));

        assertThat(result).isEqualTo(CodeSecurityCatalogFixtures.setConfigurationAsDefaultResponse());
        HTTP.verifyRequested(PUT, "/orgs/org/code-security/configurations/3000000000/defaults");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/code-security/configurations/3000000000/defaults",
                GitHubApiStubSupport.json(CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/code-security/configurations/3000000000/defaults", "Content-Type", "application/json");
    }

    @Test
    void setConfigurationAsDefault_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/code-security/configurations/3000000000/defaults", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request = api -> api.setConfigurationAsDefault(
                "org", 3_000_000_000L, CodeSecurityCatalogFixtures.setConfigurationAsDefaultPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/code-security/configurations/3000000000/defaults");
    }

    @Test
    void getRepositoriesForConfiguration_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/code-security/configurations/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCodeSecurityConfigurationRepositories.class,
                                        "code-security-configuration-repositories.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/code-security/configurations/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubCodeSecurityConfigurationRepositories.class,
                                "code-security-configuration-repositories.json")
                        + "]"));

        final List<GitHubCodeSecurityConfigurationRepositories> items = call(api ->
                api.getRepositoriesForConfiguration("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories(),
                        CodeSecurityCatalogFixtures.codeSecurityConfigurationRepositories());
        HTTP.verifyRequested(GET, "/orgs/org/code-security/configurations/3000000000/repositories", 2);
    }

    @Test
    void getConfigurationForRepository_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/code-security-configuration",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubCodeSecurityConfigurationForRepository.class,
                        "code-security-configuration-for-repository.json")));

        final Optional<GitHubCodeSecurityConfigurationForRepository> result =
                call(api -> api.getConfigurationForRepository("owner", "repo"));

        assertThat(result).contains(CodeSecurityCatalogFixtures.codeSecurityConfigurationForRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-security-configuration");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-security-configuration");
    }

    @Test
    void getConfigurationForRepository_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/code-security-configuration", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCodeSecurityApi, Object> request =
                api -> api.getConfigurationForRepository("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-security-configuration");
    }

    @Test
    void getConfigurationForRepository_shouldReturnEmpty_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/code-security-configuration", GitHubApiStubSupport.noContent());

        final Optional<GitHubCodeSecurityConfigurationForRepository> result =
                call(api -> api.getConfigurationForRepository("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/code-security-configuration");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/code-security-configuration");
    }
}
