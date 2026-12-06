package io.github.piotr_janczukowicz.github.api.agents;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubActionsVariable;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationActionsVariable;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubAgentsVariablesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubAgentsVariablesApi api() {
        return new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubAgentsVariablesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgVariables_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgVariables("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrgVariables_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrgVariables("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrgVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubOrgActionsVariablesPage.class, "org-actions-variables-page.json")));

        final GitHubPage<GitHubOrganizationActionsVariable> page = api().listOrgVariables("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentsCatalogFixtures.orgActionsVariablesPage().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/agents/variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listOrgVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubOrgActionsVariablesPage.class, "org-actions-variables-page.json")));

        final GitHubPage<GitHubOrganizationActionsVariable> page =
                api().listOrgVariables("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentsCatalogFixtures.orgActionsVariablesPage().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/agents/variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgVariables("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgVariables("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgVariables(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/agents/variables");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createOrgVariable("org", AgentsCatalogFixtures.createOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrgVariable("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubCreateOrgVariablePayload payload = AgentsCatalogFixtures.createOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.createOrgVariable(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgVariable("org", "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrgVariable("org", "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrgVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationActionsVariable.class, "organization-actions-variable.json")));

        final Optional<GitHubOrganizationActionsVariable> result = api().getOrgVariable("org", "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.organizationActionsVariable());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgVariable_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationActionsVariable> result = api().getOrgVariable("org", "name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateOrgVariable("org", "name", AgentsCatalogFixtures.updateOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubUpdateOrgVariablePayload payload = AgentsCatalogFixtures.updateOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgVariable(value, "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteOrgVariable("org", "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteOrgVariable("org", "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOrgVariable("org", "name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteOrgVariable("org", "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelectedReposForOrgVariable("org", "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSelectedReposForOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSelectedReposForOrgVariable("org", "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgVariableSelectedRepositoriesPage.class,
                                "org-variable-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page = api().listSelectedReposForOrgVariable("org", "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentsCatalogFixtures.orgVariableSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/agents/variables/name/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrgVariableSelectedRepositoriesPage.class,
                                "org-variable-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listSelectedReposForOrgVariable("org", "name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentsCatalogFixtures.orgVariableSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/agents/variables/name/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedReposForOrgVariable_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgVariable_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgVariable("org", "name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSelectedReposForOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelectedReposForOrgVariable(
                "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setSelectedReposForOrgVariable(
                "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setSelectedReposForOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedReposForOrgVariable(
                        "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/agents/variables/name/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedReposForOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedReposForOrgVariable(
                        "org", "name", AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedReposForOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubSetSelectedReposForOrgVariablePayload payload =
                AgentsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgVariable(value, "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/agents/variables/name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addSelectedRepoToOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addSelectedRepoToOrgVariable(value, "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/agents/variables/name/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSelectedRepoFromOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeSelectedRepoFromOrgVariable(value, "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoOrganizationVariables_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoOrganizationVariables("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoOrganizationVariables_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoOrganizationVariables("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoOrganizationVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepoOrganizationVariablesPage.class, "repo-organization-variables-page.json")));

        final GitHubPage<GitHubActionsVariable> page = api().listRepoOrganizationVariables("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentsCatalogFixtures.repoOrganizationVariablesPage()
                            .variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/agents/organization-variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listRepoOrganizationVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepoOrganizationVariablesPage.class, "repo-organization-variables-page.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listRepoOrganizationVariables("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(AgentsCatalogFixtures.repoOrganizationVariablesPage()
                            .variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/agents/organization-variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoOrganizationVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoOrganizationVariables("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoOrganizationVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoOrganizationVariables("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoOrganizationVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoOrganizationVariables(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoVariables_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoVariables("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoVariables_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoVariables("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsVariablesPage.class, "actions-variables-page.json")));

        final GitHubPage<GitHubActionsVariable> page = api().listRepoVariables("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentsCatalogFixtures.actionsVariablesPage().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/agents/variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listRepoVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubActionsVariablesPage.class, "actions-variables-page.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listRepoVariables("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            AgentsCatalogFixtures.actionsVariablesPage().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/agents/variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoVariables("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoVariables("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoVariables(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepoVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createRepoVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/agents/variables");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepoVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createRepoVariable("owner", "repo", AgentsCatalogFixtures.createRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepoVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepoVariable("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubCreateRepoVariablePayload payload = AgentsCatalogFixtures.createRepoVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.createRepoVariable(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepoVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoVariable("owner", "repo", "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepoVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepoVariable("owner", "repo", "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepoVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsVariable.class, "actions-variable.json")));

        final Optional<GitHubActionsVariable> result = api().getRepoVariable("owner", "repo", "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.actionsVariable());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepoVariable_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsVariable> result = api().getRepoVariable("owner", "repo", "name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoVariable(value, "repo", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepoVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepoVariable(
                "owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepoVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepoVariable(
                "owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepoVariable("owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepoVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateRepoVariable("owner", "repo", "name", AgentsCatalogFixtures.updateRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepoVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepoVariable("owner", "repo", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();
        final GitHubUpdateRepoVariablePayload payload = AgentsCatalogFixtures.updateRepoVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepoVariable(value, "repo", "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepoVariable_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteRepoVariable("owner", "repo", "name"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteRepoVariable_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubAgentsVariablesApi otherFlavor =
                new GitHubAgentsVariablesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteRepoVariable("owner", "repo", "name"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepoVariable("owner", "repo", "name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/agents/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRepoVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRepoVariable("owner", "repo", "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubAgentsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepoVariable(value, "repo", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
