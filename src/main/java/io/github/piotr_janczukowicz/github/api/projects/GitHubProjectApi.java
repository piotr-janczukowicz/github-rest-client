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
import java.util.Optional;

public final class GitHubProjectApi extends GitHubResourceApi {
    private static final PathTemplate LIST_FOR_ORG = PathTemplate.of("/orgs/{org}/projectsV2");
    private static final PathTemplate GET_FOR_ORG = PathTemplate.of("/orgs/{org}/projectsV2/{project_number}");
    private static final PathTemplate LIST_FOR_USER = PathTemplate.of("/users/{username}/projectsV2");
    private static final PathTemplate GET_FOR_USER = PathTemplate.of("/users/{username}/projectsV2/{project_number}");
    private static final JsonType<List<GitHubProject>> PROJECT_LIST_TYPE = JsonTypes.listOf(GitHubProject.class);
    private static final GitHubListSpec<GitHubProject> PROJECT_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, PROJECT_LIST_TYPE);

    public GitHubProjectApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for org ({@code GET /orgs/{org}/projectsV2}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForOrg(final String org) throws IOException {
        return listForOrg(org, GitHubListProjectsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List for org ({@code GET /orgs/{org}/projectsV2}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForOrg(final String org, final GitHubPageRequest request) throws IOException {
        return listForOrg(org, GitHubListProjectsFilter.empty(), request);
    }

    /**
     * List for org ({@code GET /orgs/{org}/projectsV2}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForOrg(final String org, final GitHubListProjectsFilter filter)
            throws IOException {
        return listForOrg(org, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List for org ({@code GET /orgs/{org}/projectsV2}).
     *
     * @param org the org
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForOrg(
            final String org, final GitHubListProjectsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_FOR_ORG, filter.toQueryParameters(), request, PROJECT_CURSOR_SPEC, org);
    }

    /**
     * Get for org ({@code GET /orgs/{org}/projectsV2/{project_number}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProject> getForOrg(final String org, final long projectNumber) throws IOException {
        requireNotBlank(org, "org");
        return caller.find(get(GET_FOR_ORG, org, projectNumber), GitHubProject.class);
    }

    /**
     * List for user ({@code GET /users/{username}/projectsV2}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForUser(final String username) throws IOException {
        return listForUser(username, GitHubListProjectsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List for user ({@code GET /users/{username}/projectsV2}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        return listForUser(username, GitHubListProjectsFilter.empty(), request);
    }

    /**
     * List for user ({@code GET /users/{username}/projectsV2}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForUser(final String username, final GitHubListProjectsFilter filter)
            throws IOException {
        return listForUser(username, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List for user ({@code GET /users/{username}/projectsV2}).
     *
     * @param username the username
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProject> listForUser(
            final String username, final GitHubListProjectsFilter filter, final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, "username");
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return pageList(LIST_FOR_USER, filter.toQueryParameters(), request, PROJECT_CURSOR_SPEC, username);
    }

    /**
     * Get for user ({@code GET /users/{username}/projectsV2/{project_number}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProject> getForUser(final String username, final long projectNumber) throws IOException {
        requireNotBlank(username, "username");
        return caller.find(get(GET_FOR_USER, username, projectNumber), GitHubProject.class);
    }
}
