package io.github.piotr_janczukowicz.github.api.repositories;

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
class GitHubRepositoriesCustomPropertiesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesCustomPropertiesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoriesCustomPropertiesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesCustomPropertiesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void customPropertiesForReposGetRepositoryValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/properties/values",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubCustomPropertyValue.class, "custom-property-value.json") + "]"));

        final List<GitHubCustomPropertyValue> result =
                call(api -> api.customPropertiesForReposGetRepositoryValues("owner", "repo"));

        assertThat(result).containsExactly(CommonCatalogFixtures.customPropertyValue());
        HTTP.verifyRequested(GET, "/repos/owner/repo/properties/values");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/properties/values");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(PATCH, "/repos/owner/repo/properties/values", GitHubApiStubSupport.noContent());

        run(api -> api.customPropertiesForReposCreateOrUpdateRepositoryValues(
                "owner",
                "repo",
                RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload()));

        HTTP.verifyRequested(PATCH, "/repos/owner/repo/properties/values");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/properties/values",
                GitHubApiStubSupport.json(
                        RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/properties/values", "Content-Type", "application/json");
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/properties/values", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesCustomPropertiesApi> request =
                api -> api.customPropertiesForReposCreateOrUpdateRepositoryValues(
                        "owner",
                        "repo",
                        RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/properties/values");
    }
}
