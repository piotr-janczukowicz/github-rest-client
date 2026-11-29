package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
class GitHubEnterpriseAdminCustomPropertiesForOrgsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminCustomPropertiesForOrgsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminCustomPropertiesForOrgsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminCustomPropertiesForOrgsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/org-properties/schema",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationCustomProperty.class, "organization-custom-property.json")
                        + "]"));

        final List<GitHubOrganizationCustomProperty> result =
                call(api -> api.customPropertiesForOrgsGetEnterpriseDefinitions("enterprise"));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/org-properties/schema");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/org-properties/schema");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/org-properties/schema",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationCustomProperty.class, "organization-custom-property.json")
                        + "]"));

        final List<GitHubOrganizationCustomProperty> result =
                call(api -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinitions(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/org-properties/schema");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/org-properties/schema",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseDefinitionsPayload()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/org-properties/schema", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomProperty.class, "organization-custom-property.json")));

        final Optional<GitHubOrganizationCustomProperty> result =
                call(api -> api.customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/org-properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/org-properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationCustomProperty> result =
                call(api -> api.customPropertiesForOrgsGetEnterpriseDefinition("enterprise", "custom_property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/org-properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomProperty.class, "organization-custom-property.json")));

        final GitHubOrganizationCustomProperty result =
                call(api -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.organizationCustomProperty());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/org-properties/schema/custom_property_name");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload()));
        HTTP.verifyHeader(
                PUT,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                "Content-Type",
                "application/json");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminCustomPropertiesForOrgsApi, Object> request =
                api -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseDefinition(
                        "enterprise",
                        "custom_property_name",
                        EnterpriseAdminCatalogFixtures.organizationCustomPropertyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/org-properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/org-properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/org-properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForOrgsDeleteEnterpriseDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/org-properties/schema/custom_property_name",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCustomPropertiesForOrgsApi> request =
                api -> api.customPropertiesForOrgsDeleteEnterpriseDefinition("enterprise", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/org-properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForOrgsGetEnterpriseValues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/org-properties/values",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrgPropertyValues.class, "enterprise-org-property-values.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base + "/enterprises/enterprise/org-properties/values?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubEnterpriseOrgPropertyValues.class, "enterprise-org-property-values.json")
                        + "]"));

        final List<GitHubEnterpriseOrgPropertyValues> items = call(api ->
                api.customPropertiesForOrgsGetEnterpriseValues("enterprise").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues(),
                        EnterpriseAdminCatalogFixtures.enterpriseOrgPropertyValues());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/org-properties/values", 2);
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/enterprises/enterprise/org-properties/values", GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload()));

        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/org-properties/values");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/org-properties/values",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload()));
        HTTP.verifyHeader(PATCH, "/enterprises/enterprise/org-properties/values", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateEnterpriseValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/enterprises/enterprise/org-properties/values", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminCustomPropertiesForOrgsApi> request =
                api -> api.customPropertiesForOrgsCreateOrUpdateEnterpriseValues(
                        "enterprise", EnterpriseAdminCatalogFixtures.createOrUpdateEnterpriseValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/enterprises/enterprise/org-properties/values");
    }
}
