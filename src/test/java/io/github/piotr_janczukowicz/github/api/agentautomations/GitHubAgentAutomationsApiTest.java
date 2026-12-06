package io.github.piotr_janczukowicz.github.api.agentautomations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubDeliveryCursorRequest;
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
class GitHubAgentAutomationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAgentAutomationsApi api() {
        return new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAgentAutomationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listAutomations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listAutomations);

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAutomations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(otherFlavor::listAutomations);

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAutomations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json")
                                + "]"));

        final GitHubPage<GitHubListAutomationsItem> page = api().listAutomations();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AgentAutomationsCatalogFixtures.listAutomationsItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/automations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAutomations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json")
                                + "]"));

        final GitHubPage<GitHubListAutomationsItem> page =
                api().listAutomations(AgentAutomationsCatalogFixtures.listAutomationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AgentAutomationsCatalogFixtures.listAutomationsItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/automations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "personal");
        });
    }

    @Test
    void listAutomations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json")
                                + "]"));

        final GitHubPage<GitHubListAutomationsItem> page = api().listAutomations(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AgentAutomationsCatalogFixtures.listAutomationsItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/automations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAutomations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubListAutomationsItem.class, "list-automations-item.json")
                                + "]"));

        final GitHubPage<GitHubListAutomationsItem> page = api().listAutomations(
                        AgentAutomationsCatalogFixtures.listAutomationsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(AgentAutomationsCatalogFixtures.listAutomationsItem());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/automations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "personal");
        });
    }

    @Test
    void listAutomations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAutomations((GitHubListAutomationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAutomations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAutomations((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAutomations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAutomations(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoAutomations("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoAutomations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoAutomations("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoAutomations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json")));

        final GitHubPage<GitHubListRepoAutomationsAutomation> page = api().listRepoAutomations("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationsResponse()
                            .automations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/automations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoAutomations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json")));

        final GitHubPage<GitHubListRepoAutomationsAutomation> page =
                api().listRepoAutomations("owner", "repo", AgentAutomationsCatalogFixtures.listRepoAutomationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationsResponse()
                            .automations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/automations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("type", "personal");
        });
    }

    @Test
    void listRepoAutomations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json")));

        final GitHubPage<GitHubListRepoAutomationsAutomation> page =
                api().listRepoAutomations("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationsResponse()
                            .automations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/automations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoAutomations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationsResponse.class, "list-repo-automations-response.json")));

        final GitHubPage<GitHubListRepoAutomationsAutomation> page = api().listRepoAutomations(
                        "owner",
                        "repo",
                        AgentAutomationsCatalogFixtures.listRepoAutomationsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationsResponse()
                            .automations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /agents/repos/owner/repo/automations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("type", "personal");
        });
    }

    @Test
    void listRepoAutomations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAutomations("owner", "repo", (GitHubListRepoAutomationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAutomations("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoAutomations("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoAutomations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoAutomations(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepoAutomation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepoAutomation(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepoAutomation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepoAutomation(
                "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateRepoAutomationResponse.class, "create-repo-automation-response.json")));

        final GitHubCreateRepoAutomationResponse result = api().createRepoAutomation(
                        "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.createRepoAutomationResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /agents/repos/owner/repo/automations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepoAutomation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepoAutomation(
                        "owner", "repo", AgentAutomationsCatalogFixtures.createRepoAutomationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepoAutomation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepoAutomation("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepoAutomation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubCreateRepoAutomationPayload payload = AgentAutomationsCatalogFixtures.createRepoAutomationPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepoAutomation(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAvailableRepoAutomationTools_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAvailableRepoAutomationTools("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAvailableRepoAutomationTools_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAvailableRepoAutomationTools("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAvailableRepoAutomationTools_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListAvailableRepoAutomationToolsResponse.class,
                                "list-available-repo-automation-tools-response.json")));

        final GitHubListAvailableRepoAutomationToolsResponse result =
                api().listAvailableRepoAutomationTools("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(AgentAutomationsCatalogFixtures.listAvailableRepoAutomationToolsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/available-tools");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listAvailableRepoAutomationTools_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listAvailableRepoAutomationTools("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAvailableRepoAutomationTools_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAvailableRepoAutomationTools(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAvailableRepoAutomationTriggers_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAvailableRepoAutomationTriggers("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAvailableRepoAutomationTriggers_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listAvailableRepoAutomationTriggers("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAvailableRepoAutomationTriggers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubListAvailableRepoAutomationTriggersItem.class,
                                        "list-available-repo-automation-triggers-item.json")
                                + "]"));

        final List<GitHubListAvailableRepoAutomationTriggersItem> result =
                api().listAvailableRepoAutomationTriggers("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .containsExactly(AgentAutomationsCatalogFixtures.listAvailableRepoAutomationTriggersItem());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/available-triggers");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAvailableRepoAutomationTriggers_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAvailableRepoAutomationTriggers(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoAutomation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoAutomation("owner", "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoAutomation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoAutomation("owner", "repo", "automation_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetRepoAutomationResponse.class, "get-repo-automation-response.json")));

        final Optional<GitHubGetRepoAutomationResponse> result =
                api().getRepoAutomation("owner", "repo", "automation_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AgentAutomationsCatalogFixtures.getRepoAutomationResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoAutomation_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetRepoAutomationResponse> result =
                api().getRepoAutomation("owner", "repo", "automation_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoAutomation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoAutomation(value, "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void editRepoAutomation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.editRepoAutomation(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void editRepoAutomation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.editRepoAutomation(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void editRepoAutomation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEditRepoAutomationResponse.class, "edit-repo-automation-response.json")));

        final GitHubEditRepoAutomationResponse result = api().editRepoAutomation(
                        "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.editRepoAutomationResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /agents/repos/owner/repo/automations/automation_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void editRepoAutomation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().editRepoAutomation(
                        "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.editRepoAutomationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void editRepoAutomation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.editRepoAutomation("owner", "repo", "automation_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void editRepoAutomation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubEditRepoAutomationPayload payload = AgentAutomationsCatalogFixtures.editRepoAutomationPayload();

        final Throwable thrown = catchThrowable(() -> api.editRepoAutomation(value, "repo", "automation_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepoAutomation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteRepoAutomation("owner", "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteRepoAutomation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteRepoAutomation("owner", "repo", "automation_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteRepoAutomation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepoAutomation("owner", "repo", "automation_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /agents/repos/owner/repo/automations/automation_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepoAutomation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepoAutomation("owner", "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepoAutomation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepoAutomation(value, "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAutomationRevisions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listAutomationRevisions("owner", "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listAutomationRevisions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listAutomationRevisions("owner", "repo", "automation_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listAutomationRevisions_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListAutomationRevisionsResponse.class,
                                "list-automation-revisions-response.json")));

        final GitHubPage<GitHubListAutomationRevisionsRevision> page =
                api().listAutomationRevisions("owner", "repo", "automation_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse()
                            .revisions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/revisions");
        });
    }

    @Test
    void listAutomationRevisions_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListAutomationRevisionsResponse.class,
                                "list-automation-revisions-response.json")));

        final GitHubPage<GitHubListAutomationRevisionsRevision> page =
                api().listAutomationRevisions("owner", "repo", "automation_id", GitHubDeliveryCursorRequest.of("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listAutomationRevisionsResponse()
                            .revisions());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/revisions");
            softly.assertThat(request.uri()).hasParameter("cursor", "c");
        });
    }

    @Test
    void listAutomationRevisions_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listAutomationRevisions("owner", "repo", "automation_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAutomationRevisions_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown =
                catchThrowable(() -> api.listAutomationRevisions("owner", "repo", "automation_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAutomationRevisions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAutomationRevisions(value, "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAutomationRevision_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getAutomationRevision("owner", "repo", "automation_id", "revision_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAutomationRevision_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getAutomationRevision("owner", "repo", "automation_id", "revision_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAutomationRevision_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetAutomationRevisionResponse.class, "get-automation-revision-response.json")));

        final Optional<GitHubGetAutomationRevisionResponse> result =
                api().getAutomationRevision("owner", "repo", "automation_id", "revision_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(AgentAutomationsCatalogFixtures.getAutomationRevisionResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/revisions/revision_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAutomationRevision_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetAutomationRevisionResponse> result =
                api().getAutomationRevision("owner", "repo", "automation_id", "revision_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAutomationRevision_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getAutomationRevision(value, "repo", "automation_id", "revision_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomationTasks_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepoAutomationTasks("owner", "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoAutomationTasks_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listRepoAutomationTasks("owner", "repo", "automation_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoAutomationTasks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationTasksResponse.class,
                                "list-repo-automation-tasks-response.json")));

        final GitHubPage<GitHubListRepoAutomationTasksTask> page =
                api().listRepoAutomationTasks("owner", "repo", "automation_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse()
                            .tasks());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoAutomationTasks_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationTasksResponse.class,
                                "list-repo-automation-tasks-response.json")));

        final GitHubPage<GitHubListRepoAutomationTasksTask> page = api().listRepoAutomationTasks(
                        "owner",
                        "repo",
                        "automation_id",
                        AgentAutomationsCatalogFixtures.listRepoAutomationTasksFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse()
                            .tasks());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/tasks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listRepoAutomationTasks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationTasksResponse.class,
                                "list-repo-automation-tasks-response.json")));

        final GitHubPage<GitHubListRepoAutomationTasksTask> page =
                api().listRepoAutomationTasks("owner", "repo", "automation_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse()
                            .tasks());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoAutomationTasks_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListRepoAutomationTasksResponse.class,
                                "list-repo-automation-tasks-response.json")));

        final GitHubPage<GitHubListRepoAutomationTasksTask> page = api().listRepoAutomationTasks(
                        "owner",
                        "repo",
                        "automation_id",
                        AgentAutomationsCatalogFixtures.listRepoAutomationTasksFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentAutomationsCatalogFixtures.listRepoAutomationTasksResponse()
                            .tasks());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/automations/automation_id/tasks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "updated_at");
        });
    }

    @Test
    void listRepoAutomationTasks_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoAutomationTasks(
                "owner", "repo", "automation_id", (GitHubListRepoAutomationTasksFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomationTasks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listRepoAutomationTasks("owner", "repo", "automation_id", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoAutomationTasks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listRepoAutomationTasks("owner", "repo", "automation_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoAutomationTasks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoAutomationTasks(value, "repo", "automation_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepoAutomationTask_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepoAutomationTask(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepoAutomationTask_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentAutomationsApi otherFlavor =
                new GitHubAgentAutomationsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createRepoAutomationTask(
                "owner", "repo", "automation_id", AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepoAutomationTask_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateRepoAutomationTaskResponse.class,
                                "create-repo-automation-task-response.json")));

        final GitHubCreateRepoAutomationTaskResponse result = api().createRepoAutomationTask(
                        "owner",
                        "repo",
                        "automation_id",
                        AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(AgentAutomationsCatalogFixtures.createRepoAutomationTaskResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /agents/repos/owner/repo/automations/automation_id/tasks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"event\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepoAutomationTask_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepoAutomationTask(
                        "owner",
                        "repo",
                        "automation_id",
                        AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepoAutomationTask_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentAutomationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createRepoAutomationTask("owner", "repo", "automation_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepoAutomationTask_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentAutomationsApi api = api();
        final GitHubCreateRepoAutomationTaskPayload payload =
                AgentAutomationsCatalogFixtures.createRepoAutomationTaskPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createRepoAutomationTask(value, "repo", "automation_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
