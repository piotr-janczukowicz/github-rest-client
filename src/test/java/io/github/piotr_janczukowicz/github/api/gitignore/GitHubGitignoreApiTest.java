package io.github.piotr_janczukowicz.github.api.gitignore;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
class GitHubGitignoreApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGitignoreApi api() {
        return new GitHubGitignoreApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGitignoreApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAllTemplates_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[\"x\"]"));

        final List<String> result = api().getAllTemplates();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly("x");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gitignore/templates");
        });
    }

    @Test
    void getTemplate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubGitignoreTemplate.class, "gitignore-template.json")));

        final Optional<GitHubGitignoreTemplate> result = api().getTemplate("name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GitignoreCatalogFixtures.gitignoreTemplate());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gitignore/templates/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getTemplate_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGitignoreTemplate> result = api().getTemplate("name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getTemplate_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitignoreApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getTemplate(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("name");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
