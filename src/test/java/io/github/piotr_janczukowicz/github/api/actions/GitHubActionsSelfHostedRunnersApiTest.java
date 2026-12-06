package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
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
class GitHubActionsSelfHostedRunnersApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsSelfHostedRunnersApi api() {
        return new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsSelfHostedRunnersApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page =
                api().listSelfHostedRunnersForOrg("org", ActionsCatalogFixtures.listSelfHostedRunnersForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForOrg(
                        "org",
                        ActionsCatalogFixtures.listSelfHostedRunnersForOrgFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSelfHostedRunnersForOrg("org", (GitHubListSelfHostedRunnersForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnersForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForOrg("org", "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForOrg("org", "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerVersionDeprecation.class, "runner-version-deprecation.json")));

        final Optional<GitHubRunnerVersionDeprecation> result =
                api().getRunnerVersionDeprecationForOrg("org", "version");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runners/deprecations/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRunnerVersionDeprecationForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerVersionDeprecation> result =
                api().getRunnerVersionDeprecationForOrg("org", "version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRunnerVersionDeprecationForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRunnerVersionDeprecationForOrg(value, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRunnerApplicationsForOrg_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = api().listRunnerApplicationsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners/downloads");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRunnerApplicationsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRunnerApplicationsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void generateRunnerJitconfigForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerJitConfig.class, "runner-jit-config.json")));

        final GitHubRunnerJitConfig result = api().generateRunnerJitconfigForOrg(
                        "org", ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfig());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/actions/runners/generate-jitconfig");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void generateRunnerJitconfigForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().generateRunnerJitconfigForOrg(
                        "org", ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void generateRunnerJitconfigForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void generateRunnerJitconfigForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubGenerateRunnerJitconfigForOrgPayload payload =
                ActionsCatalogFixtures.generateRunnerJitconfigForOrgPayload();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRegistrationTokenForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRegistrationTokenForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/actions/runners/registration-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRegistrationTokenForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRegistrationTokenForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRegistrationTokenForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRegistrationTokenForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRemoveTokenForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRemoveTokenForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/actions/runners/remove-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRemoveTokenForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRemoveTokenForOrg("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRemoveTokenForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRemoveTokenForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnerForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnerForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSelfHostedRunnerFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSelfHostedRunnerFromOrg("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSelfHostedRunnerFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteSelfHostedRunnerFromOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSelfHostedRunnerFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSelfHostedRunnerFromOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLabelsForSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final Optional<GitHubRunnerLabels> result = api().listLabelsForSelfHostedRunnerForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listLabelsForSelfHostedRunnerForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerLabels> result = api().listLabelsForSelfHostedRunnerForOrg("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLabelsForSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listLabelsForSelfHostedRunnerForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = api().addCustomLabelsToSelfHostedRunnerForOrg(
                        "org", 3_000_000_000L, ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCustomLabelsToSelfHostedRunnerForOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addCustomLabelsToSelfHostedRunnerForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCustomLabelsToSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubAddCustomLabelsToSelfHostedRunnerForOrgPayload payload =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addCustomLabelsToSelfHostedRunnerForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = api().setCustomLabelsForSelfHostedRunnerForOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCustomLabelsForSelfHostedRunnerForOrg(
                        "org",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setCustomLabelsForSelfHostedRunnerForOrg("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCustomLabelsForSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubSetCustomLabelsForSelfHostedRunnerForOrgPayload payload =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setCustomLabelsForSelfHostedRunnerForOrg(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = api().removeAllCustomLabelsFromSelfHostedRunnerForOrg("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeAllCustomLabelsFromSelfHostedRunnerForOrg("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAllCustomLabelsFromSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeAllCustomLabelsFromSelfHostedRunnerForOrg(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                api().removeCustomLabelFromSelfHostedRunnerForOrg("org", 3_000_000_000L, "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/runners/3000000000/labels/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeCustomLabelFromSelfHostedRunnerForOrg("org", 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCustomLabelFromSelfHostedRunnerForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeCustomLabelFromSelfHostedRunnerForOrg(value, 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForRepo(
                        "owner", "repo", ActionsCatalogFixtures.listSelfHostedRunnersForRepoFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page =
                api().listSelfHostedRunnersForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunners.class, "runners.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForRepo(
                        "owner",
                        "repo",
                        ActionsCatalogFixtures.listSelfHostedRunnersForRepoFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.runners().runners());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listSelfHostedRunnersForRepo("owner", "repo", (GitHubListSelfHostedRunnersForRepoFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnersForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForRepo("owner", "repo", "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForRepo("owner", "repo", "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubRunnerVersionDeprecation.class, "runner-version-deprecation.json")));

        final Optional<GitHubRunnerVersionDeprecation> result =
                api().getRunnerVersionDeprecationForRepo("owner", "repo", "version");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runners/deprecations/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRunnerVersionDeprecationForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerVersionDeprecation> result =
                api().getRunnerVersionDeprecationForRepo("owner", "repo", "version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRunnerVersionDeprecationForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRunnerVersionDeprecationForRepo(value, "repo", "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRunnerApplicationsForRepo_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = api().listRunnerApplicationsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runners/downloads");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRunnerApplicationsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRunnerApplicationsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void generateRunnerJitconfigForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerJitConfig.class, "runner-jit-config.json")));

        final GitHubRunnerJitConfig result = api().generateRunnerJitconfigForRepo(
                        "owner", "repo", ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfig());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runners/generate-jitconfig");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void generateRunnerJitconfigForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().generateRunnerJitconfigForRepo(
                        "owner", "repo", ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void generateRunnerJitconfigForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForRepo("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void generateRunnerJitconfigForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubGenerateRunnerJitconfigForRepoPayload payload =
                ActionsCatalogFixtures.generateRunnerJitconfigForRepoPayload();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForRepo(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRegistrationTokenForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRegistrationTokenForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runners/registration-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRegistrationTokenForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRegistrationTokenForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRegistrationTokenForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRegistrationTokenForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRemoveTokenForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRemoveTokenForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runners/remove-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRemoveTokenForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRemoveTokenForRepo("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRemoveTokenForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRemoveTokenForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnerForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSelfHostedRunnerFromRepo_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSelfHostedRunnerFromRepo("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSelfHostedRunnerFromRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteSelfHostedRunnerFromRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSelfHostedRunnerFromRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteSelfHostedRunnerFromRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLabelsForSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final Optional<GitHubRunnerLabels> result =
                api().listLabelsForSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listLabelsForSelfHostedRunnerForRepo_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerLabels> result =
                api().listLabelsForSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLabelsForSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listLabelsForSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = api().addCustomLabelsToSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCustomLabelsToSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.addCustomLabelsToSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCustomLabelsToSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubAddCustomLabelsToSelfHostedRunnerForRepoPayload payload =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForRepoPayload();

        final Throwable thrown = catchThrowable(
                () -> api.addCustomLabelsToSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result = api().setCustomLabelsForSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCustomLabelsForSelfHostedRunnerForRepo(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.setCustomLabelsForSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCustomLabelsForSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubSetCustomLabelsForSelfHostedRunnerForRepoPayload payload =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForRepoPayload();

        final Throwable thrown = catchThrowable(
                () -> api.setCustomLabelsForSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                api().removeAllCustomLabelsFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForRepo_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeAllCustomLabelsFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAllCustomLabelsFromSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeAllCustomLabelsFromSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForRepo_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunnerLabels.class, "runner-labels.json")));

        final GitHubRunnerLabels result =
                api().removeCustomLabelFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabels());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/runners/3000000000/labels/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForRepo_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeCustomLabelFromSelfHostedRunnerForRepo("owner", "repo", 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCustomLabelFromSelfHostedRunnerForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeCustomLabelFromSelfHostedRunnerForRepo(value, "repo", 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelfHostedRunnersForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelfHostedRunnersForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnersForEnterprise().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForEnterprise(
                        "enterprise", ActionsCatalogFixtures.listSelfHostedRunnersForEnterpriseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnersForEnterprise().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page =
                api().listSelfHostedRunnersForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnersForEnterprise().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubRunnersForEnterprise.class, "runners-for-enterprise.json")));

        final GitHubPage<GitHubRunner> page = api().listSelfHostedRunnersForEnterprise(
                        "enterprise",
                        ActionsCatalogFixtures.listSelfHostedRunnersForEnterpriseFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.runnersForEnterprise().runners());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("name", "name");
        });
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForEnterprise(
                "enterprise", (GitHubListSelfHostedRunnersForEnterpriseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listSelfHostedRunnersForEnterprise("enterprise", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelfHostedRunnersForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelfHostedRunnersForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelfHostedRunnersForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForEnterprise("enterprise", "version"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getRunnerVersionDeprecationForEnterprise("enterprise", "version"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerVersionDeprecationForEnterprise.class,
                                "runner-version-deprecation-for-enterprise.json")));

        final Optional<GitHubRunnerVersionDeprecationForEnterprise> result =
                api().getRunnerVersionDeprecationForEnterprise("enterprise", "version");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerVersionDeprecationForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners/deprecations/version");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRunnerVersionDeprecationForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerVersionDeprecationForEnterprise> result =
                api().getRunnerVersionDeprecationForEnterprise("enterprise", "version");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRunnerVersionDeprecationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRunnerVersionDeprecationForEnterprise(value, "version"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRunnerApplicationsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRunnerApplicationsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRunnerApplicationsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRunnerApplicationsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRunnerApplicationsForEnterprise_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubRunnerApplication.class, "runner-application.json") + "]"));

        final List<GitHubRunnerApplication> result = api().listRunnerApplicationsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(ActionsCatalogFixtures.runnerApplication());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners/downloads");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRunnerApplicationsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRunnerApplicationsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.generateRunnerJitconfigForEnterprise(
                "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.generateRunnerJitconfigForEnterprise(
                "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerJitConfigForEnterprise.class, "runner-jit-config-for-enterprise.json")));

        final GitHubRunnerJitConfigForEnterprise result = api().generateRunnerJitconfigForEnterprise(
                        "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerJitConfigForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/runners/generate-jitconfig");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().generateRunnerJitconfigForEnterprise(
                        "enterprise", ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void generateRunnerJitconfigForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void generateRunnerJitconfigForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubGenerateRunnerJitconfigForEnterprisePayload payload =
                ActionsCatalogFixtures.generateRunnerJitconfigForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.generateRunnerJitconfigForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRegistrationTokenForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRegistrationTokenForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRegistrationTokenForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/runners/registration-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRegistrationTokenForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRegistrationTokenForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRegistrationTokenForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRegistrationTokenForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRemoveTokenForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRemoveTokenForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRemoveTokenForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRemoveTokenForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRemoveTokenForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubAuthenticationToken.class, "authentication-token.json")));

        final GitHubAuthenticationToken result = api().createRemoveTokenForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.authenticationToken());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/runners/remove-token");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void createRemoveTokenForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRemoveTokenForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRemoveTokenForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRemoveTokenForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubRunner.class, "runner.json")));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runner());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSelfHostedRunnerForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunner> result = api().getSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSelfHostedRunnerForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/runners/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteSelfHostedRunnerFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteSelfHostedRunnerFromEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteSelfHostedRunnerFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteSelfHostedRunnerFromEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final Optional<GitHubRunnerLabelsForEnterprise> result =
                api().listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.runnerLabelsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listLabelsForSelfHostedRunnerForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubRunnerLabelsForEnterprise> result =
                api().listLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listLabelsForSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listLabelsForSelfHostedRunnerForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCustomLabelsToSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addCustomLabelsToSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result = api().addCustomLabelsToSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addCustomLabelsToSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.addCustomLabelsToSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addCustomLabelsToSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubAddCustomLabelsToSelfHostedRunnerForEnterprisePayload payload =
                ActionsCatalogFixtures.addCustomLabelsToSelfHostedRunnerForEnterprisePayload();

        final Throwable thrown = catchThrowable(
                () -> api.addCustomLabelsToSelfHostedRunnerForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCustomLabelsForSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCustomLabelsForSelfHostedRunnerForEnterprise(
                "enterprise",
                3_000_000_000L,
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result = api().setCustomLabelsForSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"labels\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCustomLabelsForSelfHostedRunnerForEnterprise(
                        "enterprise",
                        3_000_000_000L,
                        ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.setCustomLabelsForSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCustomLabelsForSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();
        final GitHubSetCustomLabelsForSelfHostedRunnerForEnterprisePayload payload =
                ActionsCatalogFixtures.setCustomLabelsForSelfHostedRunnerForEnterprisePayload();

        final Throwable thrown = catchThrowable(
                () -> api.setCustomLabelsForSelfHostedRunnerForEnterprise(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result =
                api().removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/runners/3000000000/labels");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeAllCustomLabelsFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeAllCustomLabelsFromSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeAllCustomLabelsFromSelfHostedRunnerForEnterprise(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi otherFlavor =
                new GitHubActionsSelfHostedRunnersApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldReturnTheResource_whenResponseIsOk()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRunnerLabelsForEnterprise.class, "runner-labels-for-enterprise.json")));

        final GitHubRunnerLabelsForEnterprise result =
                api().removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.runnerLabelsForEnterprise());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/actions/runners/3000000000/labels/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().removeCustomLabelFromSelfHostedRunnerForEnterprise("enterprise", 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeCustomLabelFromSelfHostedRunnerForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubActionsSelfHostedRunnersApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeCustomLabelFromSelfHostedRunnerForEnterprise(value, 3_000_000_000L, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
