package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubRepositoriesCustomPropertiesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubRepositoriesCustomPropertiesApi api() {
        return new GitHubRepositoriesCustomPropertiesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubRepositoriesCustomPropertiesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void customPropertiesForReposGetRepositoryValues_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCustomPropertyValue.class, "custom-property-value.json")
                                + "]"));

        final List<GitHubCustomPropertyValue> result =
                api().customPropertiesForReposGetRepositoryValues("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.customPropertyValue());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/properties/values");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposGetRepositoryValues_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubRepositoriesCustomPropertiesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.customPropertiesForReposGetRepositoryValues(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().customPropertiesForReposCreateOrUpdateRepositoryValues(
                        "owner",
                        "repo",
                        RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/properties/values");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"properties\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().customPropertiesForReposCreateOrUpdateRepositoryValues(
                        "owner",
                        "repo",
                        RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubRepositoriesCustomPropertiesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.customPropertiesForReposCreateOrUpdateRepositoryValues("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void customPropertiesForReposCreateOrUpdateRepositoryValues_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubRepositoriesCustomPropertiesApi api = api();
        final GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload payload =
                RepositoriesCatalogFixtures.customPropertiesForReposCreateOrUpdateRepositoryValuesPayload();

        final Throwable thrown = catchThrowable(
                () -> api.customPropertiesForReposCreateOrUpdateRepositoryValues(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
