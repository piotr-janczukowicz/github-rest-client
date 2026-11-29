package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomProperty;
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
class GitHubEnterpriseAdminCustomPropertiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminCustomPropertiesApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminCustomPropertiesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/properties/schema",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetEnterpriseDefinitions("enterprise"));

        assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/properties/schema");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/properties/schema");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/properties/schema",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinitions(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/properties/schema");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/properties/schema",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.customPropertiesCreateOrUpdateEnterpriseDefinitionsPayload()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/properties/schema", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result = call(api ->
                api.customPropertiesForReposPromoteDefinitionToEnterprise("enterprise", "org", "custom_property_name"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(
                PUT, "/enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote");
        HTTP.verifyAbsentBody(
                PUT, "/enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote");
    }

    @Test
    void customPropertiesForReposPromoteDefinitionToEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCustomPropertiesApi, Object> request = api ->
                api.customPropertiesForReposPromoteDefinitionToEnterprise("enterprise", "org", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/enterprises/enterprise/properties/schema/organizations/org/custom_property_name/promote");
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final Optional<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(result).contains(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposGetEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound()
            throws Exception {
        HTTP.stub(
                GET, "/enterprises/enterprise/properties/schema/custom_property_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result = call(api -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/properties/schema/custom_property_name");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                GitHubApiStubSupport.json(CommonCatalogFixtures.customPropertySetPayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/enterprises/enterprise/properties/schema/custom_property_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCustomPropertiesApi, Object> request =
                api -> api.customPropertiesForReposCreateOrUpdateEnterpriseDefinition(
                        "enterprise", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposDeleteEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/properties/schema/custom_property_name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCustomPropertiesApi> request =
                api -> api.customPropertiesForReposDeleteEnterpriseDefinition("enterprise", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/properties/schema/custom_property_name");
    }
}
