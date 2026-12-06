package io.github.piotr_janczukowicz.github.api.actions;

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
class GitHubActionsVariablesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsVariablesApi api() {
        return new GitHubActionsVariablesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsVariablesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationActionsVariables.class, "organization-actions-variables.json")));

        final GitHubPage<GitHubOrganizationActionsVariable> page = api().listOrgVariables("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.organizationActionsVariables()
                            .variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listOrgVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationActionsVariables.class, "organization-actions-variables.json")));

        final GitHubPage<GitHubOrganizationActionsVariable> page =
                api().listOrgVariables("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(ActionsCatalogFixtures.organizationActionsVariables()
                            .variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgVariables("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsVariablesApi api = api();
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgVariables(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createOrgVariable("org", ActionsCatalogFixtures.createOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/actions/variables");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createOrgVariable("org", ActionsCatalogFixtures.createOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createOrgVariable("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubCreateOrgVariablePayload payload = ActionsCatalogFixtures.createOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.createOrgVariable(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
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
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/actions/variables/name");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateOrgVariable("org", "name", ActionsCatalogFixtures.updateOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/actions/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateOrgVariable("org", "name", ActionsCatalogFixtures.updateOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubUpdateOrgVariablePayload payload = ActionsCatalogFixtures.updateOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgVariable(value, "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteOrgVariable("org", "name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/actions/variables/name");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json")));

        final GitHubPage<GitHubMinimalRepository> page = api().listSelectedReposForOrgVariable("org", "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.selectedRepositories().repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/variables/name/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSelectedReposForOrgVariable_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubSelectedRepositories.class, "selected-repositories.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listSelectedReposForOrgVariable("org", "name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.selectedRepositories().repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/actions/variables/name/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSelectedReposForOrgVariable_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSelectedReposForOrgVariable_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsVariablesApi api = api();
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSelectedReposForOrgVariable(value, "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setSelectedReposForOrgVariable(
                        "org", "name", ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/variables/name/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setSelectedReposForOrgVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setSelectedReposForOrgVariable(
                        "org", "name", ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setSelectedReposForOrgVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgVariable("org", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setSelectedReposForOrgVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubSetSelectedReposForOrgVariablePayload payload =
                ActionsCatalogFixtures.setSelectedReposForOrgVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.setSelectedReposForOrgVariable(value, "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addSelectedRepoToOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addSelectedRepoToOrgVariable("org", "name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/actions/variables/name/repositories/3000000000");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.addSelectedRepoToOrgVariable(value, "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSelectedRepoFromOrgVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSelectedRepoFromOrgVariable("org", "name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/actions/variables/name/repositories/3000000000");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeSelectedRepoFromOrgVariable(value, "name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoOrganizationVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page = api().listRepoOrganizationVariables("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/organization-variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listRepoOrganizationVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listRepoOrganizationVariables("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/organization-variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoOrganizationVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoOrganizationVariables("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoOrganizationVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsVariablesApi api = api();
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoOrganizationVariables(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page = api().listRepoVariables("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listRepoVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listRepoVariables("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoVariables("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsVariablesApi api = api();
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoVariables(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createRepoVariable("owner", "repo", ActionsCatalogFixtures.createRepoVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/actions/variables");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepoVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createRepoVariable("owner", "repo", ActionsCatalogFixtures.createRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepoVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepoVariable("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubCreateRepoVariablePayload payload = ActionsCatalogFixtures.createRepoVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.createRepoVariable(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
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
                    .isEqualTo("GET /repos/owner/repo/actions/variables/name");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepoVariable(value, "repo", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateRepoVariable("owner", "repo", "name", ActionsCatalogFixtures.updateRepoVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/actions/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepoVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateRepoVariable("owner", "repo", "name", ActionsCatalogFixtures.updateRepoVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepoVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepoVariable("owner", "repo", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepoVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubUpdateRepoVariablePayload payload = ActionsCatalogFixtures.updateRepoVariablePayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepoVariable(value, "repo", "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRepoVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRepoVariable("owner", "repo", "name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/actions/variables/name");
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
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRepoVariable(value, "repo", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnvironmentVariables_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listEnvironmentVariables("owner", "repo", "environment_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/variables");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
        });
    }

    @Test
    void listEnvironmentVariables_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubActionsVariables.class, "actions-variables.json")));

        final GitHubPage<GitHubActionsVariable> page =
                api().listEnvironmentVariables("owner", "repo", "environment_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.actionsVariables().variables());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/variables");
            softly.assertThat(request.uri()).hasParameter("per_page", "30");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listEnvironmentVariables_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listEnvironmentVariables("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnvironmentVariables_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listEnvironmentVariables("owner", "repo", "environment_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnvironmentVariables_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnvironmentVariables(value, "repo", "environment_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().createEnvironmentVariable(
                        "owner", "repo", "environment_name", ActionsCatalogFixtures.createEnvironmentVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/environments/environment_name/variables");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createEnvironmentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createEnvironmentVariable(
                        "owner",
                        "repo",
                        "environment_name",
                        ActionsCatalogFixtures.createEnvironmentVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createEnvironmentVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createEnvironmentVariable("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createEnvironmentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubCreateEnvironmentVariablePayload payload =
                ActionsCatalogFixtures.createEnvironmentVariablePayload();

        final Throwable thrown =
                catchThrowable(() -> api.createEnvironmentVariable(value, "repo", "environment_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnvironmentVariable_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubActionsVariable.class, "actions-variable.json")));

        final Optional<GitHubActionsVariable> result =
                api().getEnvironmentVariable("owner", "repo", "environment_name", "name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.actionsVariable());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnvironmentVariable_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubActionsVariable> result =
                api().getEnvironmentVariable("owner", "repo", "environment_name", "name");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnvironmentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getEnvironmentVariable(value, "repo", "environment_name", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().updateEnvironmentVariable(
                        "owner",
                        "repo",
                        "environment_name",
                        "name",
                        ActionsCatalogFixtures.updateEnvironmentVariablePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/environments/environment_name/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnvironmentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnvironmentVariable(
                        "owner",
                        "repo",
                        "environment_name",
                        "name",
                        ActionsCatalogFixtures.updateEnvironmentVariablePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnvironmentVariable_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnvironmentVariable("owner", "repo", "environment_name", "name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnvironmentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();
        final GitHubUpdateEnvironmentVariablePayload payload =
                ActionsCatalogFixtures.updateEnvironmentVariablePayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnvironmentVariable(value, "repo", "environment_name", "name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteEnvironmentVariable_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteEnvironmentVariable("owner", "repo", "environment_name", "name");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/environments/environment_name/variables/name");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteEnvironmentVariable_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteEnvironmentVariable("owner", "repo", "environment_name", "name"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteEnvironmentVariable_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsVariablesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteEnvironmentVariable(value, "repo", "environment_name", "name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
