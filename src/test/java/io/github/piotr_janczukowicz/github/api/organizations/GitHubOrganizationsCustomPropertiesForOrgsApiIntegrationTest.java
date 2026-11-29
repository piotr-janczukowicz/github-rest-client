package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsCustomPropertiesForOrgsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsCustomPropertiesForOrgsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsCustomPropertiesForOrgsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsCustomPropertiesForOrgsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsCustomPropertiesForOrgsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void customPropertiesForOrgsGetOrganizationValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/organizations/org/org-properties/values",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubCustomPropertyValue.class, "custom-property-value.json") + "]"));

        final List<GitHubCustomPropertyValue> result =
                call(api -> api.customPropertiesForOrgsGetOrganizationValues("org"));

        assertThat(result).containsExactly(CommonCatalogFixtures.customPropertyValue());
        HTTP.verifyRequested(GET, "/organizations/org/org-properties/values");
        HTTP.verifyAbsentBody(GET, "/organizations/org/org-properties/values");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/organizations/org/org-properties/values", GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload()));

        HTTP.verifyRequested(PATCH, "/organizations/org/org-properties/values");
        HTTP.verifyBody(
                PATCH,
                "/organizations/org/org-properties/values",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload()));
        HTTP.verifyHeader(PATCH, "/organizations/org/org-properties/values", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForOrgsCreateOrUpdateOrganizationValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/organizations/org/org-properties/values", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomPropertiesForOrgsApi> request =
                api -> api.customPropertiesForOrgsCreateOrUpdateOrganizationValues(
                        "org", OrganizationsCatalogFixtures.customPropertiesForOrgsCreateOrUpdateValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/organizations/org/org-properties/values");
    }
}
