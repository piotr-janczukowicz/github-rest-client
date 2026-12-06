package io.github.piotr_janczukowicz.github.api.codesofconduct;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCodeOfConduct;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCodesOfConductApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCodesOfConductApi api() {
        return new GitHubCodesOfConductApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCodesOfConductApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllCodesOfConduct_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCodeOfConduct.class, "code-of-conduct.json") + "]"));

        final List<GitHubCodeOfConduct> result = api().getAllCodesOfConduct();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(CommonCatalogFixtures.codeOfConduct());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /codes_of_conduct");
        });
    }

    @Test
    void getConductCode_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCodeOfConduct.class, "code-of-conduct.json")));

        final Optional<GitHubCodeOfConduct> result = api().getConductCode("key");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.codeOfConduct());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /codes_of_conduct/key");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getConductCode_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCodeOfConduct> result = api().getConductCode("key");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getConductCode_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCodesOfConductApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getConductCode(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("key");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
