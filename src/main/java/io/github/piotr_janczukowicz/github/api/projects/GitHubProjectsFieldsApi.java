package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitHubProjectsFieldsApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_FIELDS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/fields");
    private static final PathTemplate GET_FIELD_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/fields/{field_id}");
    private static final PathTemplate LIST_FIELDS_FOR_USER =
            PathTemplate.of("/users/{username}/projectsV2/{project_number}/fields");
    private static final PathTemplate GET_FIELD_FOR_USER =
            PathTemplate.of("/users/{username}/projectsV2/{project_number}/fields/{field_id}");
    private static final JsonType<List<GitHubProjectField>> PROJECT_FIELD_LIST_TYPE =
            JsonTypes.listOf(GitHubProjectField.class);
    private static final GitHubListSpec<GitHubProjectField> PROJECT_FIELD_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, PROJECT_FIELD_LIST_TYPE);

    public GitHubProjectsFieldsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List fields for org ({@code GET /orgs/{org}/projectsV2/{project_number}/fields}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectField> listFieldsForOrg(final String org, final long projectNumber)
            throws IOException {
        return listFieldsForOrg(org, projectNumber, GitHubPageRequest.byCursor());
    }

    /**
     * List fields for org ({@code GET /orgs/{org}/projectsV2/{project_number}/fields}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectField> listFieldsForOrg(
            final String org, final long projectNumber, final GitHubPageRequest request) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return pageList(LIST_FIELDS_FOR_ORG, Map.of(), request, PROJECT_FIELD_CURSOR_SPEC, org, projectNumber);
    }

    /**
     * Add field for org ({@code POST /orgs/{org}/projectsV2/{project_number}/fields}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProjectField addFieldForOrg(
            final String org, final long projectNumber, final GitHubAddProjectFieldPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_FIELDS_FOR_ORG, org, projectNumber), payload), GitHubProjectField.class);
    }

    /**
     * Get field for org ({@code GET /orgs/{org}/projectsV2/{project_number}/fields/{field_id}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param fieldId the field_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectField> getFieldForOrg(final String org, final long projectNumber, final long fieldId)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_FIELD_FOR_ORG, org, projectNumber, fieldId), GitHubProjectField.class);
    }

    /**
     * List fields for user ({@code GET /users/{username}/projectsV2/{project_number}/fields}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectField> listFieldsForUser(final String username, final long projectNumber)
            throws IOException {
        return listFieldsForUser(username, projectNumber, GitHubPageRequest.byCursor());
    }

    /**
     * List fields for user ({@code GET /users/{username}/projectsV2/{project_number}/fields}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectField> listFieldsForUser(
            final String username, final long projectNumber, final GitHubPageRequest request) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, "request");
        return pageList(LIST_FIELDS_FOR_USER, Map.of(), request, PROJECT_FIELD_CURSOR_SPEC, username, projectNumber);
    }

    /**
     * Add field for user ({@code POST /users/{username}/projectsV2/{project_number}/fields}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProjectField addFieldForUser(
            final String username, final long projectNumber, final GitHubAddFieldForUserPayload payload)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(LIST_FIELDS_FOR_USER, username, projectNumber), payload), GitHubProjectField.class);
    }

    /**
     * Get field for user ({@code GET /users/{username}/projectsV2/{project_number}/fields/{field_id}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param fieldId the field_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectField> getFieldForUser(
            final String username, final long projectNumber, final long fieldId) throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET_FIELD_FOR_USER, username, projectNumber, fieldId), GitHubProjectField.class);
    }
}
