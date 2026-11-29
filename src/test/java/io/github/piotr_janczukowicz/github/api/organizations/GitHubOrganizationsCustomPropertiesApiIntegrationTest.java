package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubOrganizationsCustomPropertiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsCustomPropertiesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void externalPropertiesForReposGetOrganizationAppInstallations_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/properties/installations",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationExternalPropertyInstallation.class,
                                "organization-external-property-installation.json")
                        + "]"));

        final List<GitHubOrganizationExternalPropertyInstallation> result =
                call(api -> api.externalPropertiesForReposGetOrganizationAppInstallations("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.organizationExternalPropertyInstallation());
        HTTP.verifyRequested(GET, "/orgs/org/properties/installations");
        HTTP.verifyAbsentBody(GET, "/orgs/org/properties/installations");
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/properties/installations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationExternalPropertyInstallation.class,
                        "organization-external-property-installation.json")));

        final GitHubOrganizationExternalPropertyInstallation result =
                call(api -> api.externalPropertiesForReposRegisterOrganizationAppInstallation(
                        "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationExternalPropertyInstallation());
        HTTP.verifyRequested(POST, "/orgs/org/properties/installations");
        HTTP.verifyBody(
                POST,
                "/orgs/org/properties/installations",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/properties/installations", "Content-Type", "application/json");
    }

    @Test
    void externalPropertiesForReposRegisterOrganizationAppInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/properties/installations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomPropertiesApi, Object> request =
                api -> api.externalPropertiesForReposRegisterOrganizationAppInstallation(
                        "org", OrganizationsCatalogFixtures.externalPropertiesRegisterInstallationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/properties/installations");
    }

    @Test
    void externalPropertiesForReposGetOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/properties/installations/schema",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubExternalProperty.class, "external-property.json") + "]"));

        final List<GitHubExternalProperty> result =
                call(api -> api.externalPropertiesForReposGetOrganizationDefinitions("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.externalProperty());
        HTTP.verifyRequested(GET, "/orgs/org/properties/installations/schema");
        HTTP.verifyAbsentBody(GET, "/orgs/org/properties/installations/schema");
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/orgs/org/properties/installations/values", GitHubApiStubSupport.noContent());

        run(api -> api.externalPropertiesForReposCreateOrUpdateOrganizationValues(
                "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/properties/installations/values");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/properties/installations/values",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/properties/installations/values", "Content-Type", "application/json");
    }

    @Test
    void externalPropertiesForReposCreateOrUpdateOrganizationValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/properties/installations/values", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request =
                api -> api.externalPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdateValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/properties/installations/values");
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldSendTheRequest_whenResponseIsNoContent()
                    throws Exception {
        HTTP.stub(PATCH, "/orgs/org/properties/installations/values/property_name", GitHubApiStubSupport.noContent());

        run(api -> api.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                "org",
                "property_name",
                OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/properties/installations/values/property_name");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/properties/installations/values/property_name",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/properties/installations/values/property_name", "Content-Type", "application/json");
    }

    @Test
    void
            externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/properties/installations/values/property_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request =
                api -> api.externalPropertiesForReposCreateOrUpdateValuesForOrganizationProperty(
                        "org",
                        "property_name",
                        OrganizationsCatalogFixtures.externalPropertiesCreateOrUpdatePropertyValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/properties/installations/values/property_name");
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(DELETE, "/orgs/org/properties/installations/values/property_name", GitHubApiStubSupport.noContent());

        run(api -> api.externalPropertiesForReposDeleteOrganizationValues("org", "property_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/properties/installations/values/property_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/properties/installations/values/property_name");
    }

    @Test
    void externalPropertiesForReposDeleteOrganizationValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/properties/installations/values/property_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request =
                api -> api.externalPropertiesForReposDeleteOrganizationValues("org", "property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/properties/installations/values/property_name");
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/properties/schema",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetOrganizationDefinitions("org"));

        assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(GET, "/orgs/org/properties/schema");
        HTTP.verifyAbsentBody(GET, "/orgs/org/properties/schema");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinitions_shouldReturnTheItems_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/properties/schema",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCustomProperty.class, "custom-property.json") + "]"));

        final List<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinitions(
                        "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(PATCH, "/orgs/org/properties/schema");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/properties/schema",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createOrUpdateOrganizationDefinitionsPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/properties/schema", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinition_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final Optional<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetOrganizationDefinition("org", "custom_property_name"));

        assertThat(result).contains(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(GET, "/orgs/org/properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(GET, "/orgs/org/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposGetOrganizationDefinition_shouldAnswerNotFound_whenResponseIsNotFound()
            throws Exception {
        HTTP.stub(GET, "/orgs/org/properties/schema/custom_property_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubCustomProperty> result =
                call(api -> api.customPropertiesForReposGetOrganizationDefinition("org", "custom_property_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/properties/schema/custom_property_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCustomProperty.class, "custom-property.json")));

        final GitHubCustomProperty result =
                call(api -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinition(
                        "org", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.customProperty());
        HTTP.verifyRequested(PUT, "/orgs/org/properties/schema/custom_property_name");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/properties/schema/custom_property_name",
                GitHubApiStubSupport.json(CommonCatalogFixtures.customPropertySetPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/properties/schema/custom_property_name", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/properties/schema/custom_property_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomPropertiesApi, Object> request =
                api -> api.customPropertiesForReposCreateOrUpdateOrganizationDefinition(
                        "org", "custom_property_name", CommonCatalogFixtures.customPropertySetPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposDeleteOrganizationDefinition_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(DELETE, "/orgs/org/properties/schema/custom_property_name", GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForReposDeleteOrganizationDefinition("org", "custom_property_name"));

        HTTP.verifyRequested(DELETE, "/orgs/org/properties/schema/custom_property_name");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposDeleteOrganizationDefinition_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/properties/schema/custom_property_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request =
                api -> api.customPropertiesForReposDeleteOrganizationDefinition("org", "custom_property_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/properties/schema/custom_property_name");
    }

    @Test
    void customPropertiesForReposGetOrganizationValues_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/properties/values",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/properties/values?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrgRepoCustomPropertyValues.class, "org-repo-custom-property-values.json")
                        + "]"));

        final List<GitHubOrgRepoCustomPropertyValues> items = call(
                api -> api.customPropertiesForReposGetOrganizationValues("org").all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.orgRepoCustomPropertyValues(),
                        OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
        HTTP.verifyRequested(GET, "/orgs/org/properties/values", 2);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/orgs/org/properties/values", GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForReposCreateOrUpdateOrganizationValues(
                "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload()));

        HTTP.verifyRequested(PATCH, "/orgs/org/properties/values");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/properties/values",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/properties/values", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateOrganizationValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/properties/values", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesApi> request =
                api -> api.customPropertiesForReposCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.createOrUpdateOrganizationValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/properties/values");
    }
}
