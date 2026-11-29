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

public final class GitHubProjectsItemsApi extends GitHubResourceApi {
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_ITEMS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/items");
    private static final PathTemplate GET_ORG_ITEM =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/items/{item_id}");
    private static final PathTemplate LIST_VIEW_ITEMS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/views/{view_number}/items");
    private static final PathTemplate LIST_ITEMS_FOR_USER =
            PathTemplate.of("/users/{username}/projectsV2/{project_number}/items");
    private static final PathTemplate GET_USER_ITEM =
            PathTemplate.of("/users/{username}/projectsV2/{project_number}/items/{item_id}");
    private static final PathTemplate LIST_VIEW_ITEMS_FOR_USER =
            PathTemplate.of("/users/{username}/projectsV2/{project_number}/views/{view_number}/items");
    private static final JsonType<List<GitHubProjectItem>> PROJECT_ITEM_LIST_TYPE =
            JsonTypes.listOf(GitHubProjectItem.class);
    private static final GitHubListSpec<GitHubProjectItem> PROJECT_ITEM_CURSOR_SPEC =
            GitHubListSpec.array(GitHubPageRequestKindValidators.CURSOR, PROJECT_ITEM_LIST_TYPE);

    public GitHubProjectsItemsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForOrg(final String org, final long projectNumber)
            throws IOException {
        return listItemsForOrg(org, projectNumber, GitHubListProjectItemsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/items}).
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
    public GitHubPage<GitHubProjectItem> listItemsForOrg(
            final String org, final long projectNumber, final GitHubPageRequest request) throws IOException {
        return listItemsForOrg(org, projectNumber, GitHubListProjectItemsFilter.empty(), request);
    }

    /**
     * List items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForOrg(
            final String org, final long projectNumber, final GitHubListProjectItemsFilter filter) throws IOException {
        return listItemsForOrg(org, projectNumber, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForOrg(
            final String org,
            final long projectNumber,
            final GitHubListProjectItemsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_ITEMS_FOR_ORG, filter.toQueryParameters(), request, PROJECT_ITEM_CURSOR_SPEC, org, projectNumber);
    }

    /**
     * Add item for org ({@code POST /orgs/{org}/projectsV2/{project_number}/items}).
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
    public GitHubProjectItemSimple addItemForOrg(
            final String org, final long projectNumber, final GitHubAddProjectItemPayload payload) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_ITEMS_FOR_ORG, org, projectNumber), payload), GitHubProjectItemSimple.class);
    }

    /**
     * Get org item ({@code GET /orgs/{org}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectItem> getOrgItem(final String org, final long projectNumber, final long itemId)
            throws IOException {
        return getOrgItem(org, projectNumber, itemId, GitHubListProjectViewItemsFilter.empty());
    }

    /**
     * Get org item ({@code GET /orgs/{org}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectItem> getOrgItem(
            final String org,
            final long projectNumber,
            final long itemId,
            final GitHubListProjectViewItemsFilter filter)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_ORG_ITEM, org, projectNumber, itemId).withQuery(filter.toQueryParameters()),
                GitHubProjectItem.class);
    }

    /**
     * Update item for org ({@code PATCH /orgs/{org}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProjectItem updateItemForOrg(
            final String org, final long projectNumber, final long itemId, final GitHubUpdateProjectItemPayload payload)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_ORG_ITEM, org, projectNumber, itemId), payload), GitHubProjectItem.class);
    }

    /**
     * Delete item for org ({@code DELETE /orgs/{org}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteItemForOrg(final String org, final long projectNumber, final long itemId) throws IOException {
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_ORG_ITEM, org, projectNumber, itemId));
    }

    /**
     * List view items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForOrg(
            final String org, final long projectNumber, final long viewNumber) throws IOException {
        return listViewItemsForOrg(
                org, projectNumber, viewNumber, GitHubListProjectViewItemsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List view items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForOrg(
            final String org, final long projectNumber, final long viewNumber, final GitHubPageRequest request)
            throws IOException {
        return listViewItemsForOrg(org, projectNumber, viewNumber, GitHubListProjectViewItemsFilter.empty(), request);
    }

    /**
     * List view items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForOrg(
            final String org,
            final long projectNumber,
            final long viewNumber,
            final GitHubListProjectViewItemsFilter filter)
            throws IOException {
        return listViewItemsForOrg(org, projectNumber, viewNumber, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List view items for org ({@code GET /orgs/{org}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param org the org
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForOrg(
            final String org,
            final long projectNumber,
            final long viewNumber,
            final GitHubListProjectViewItemsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_VIEW_ITEMS_FOR_ORG,
                filter.toQueryParameters(),
                request,
                PROJECT_ITEM_CURSOR_SPEC,
                org,
                projectNumber,
                viewNumber);
    }

    /**
     * List items for user ({@code GET /users/{username}/projectsV2/{project_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForUser(final String username, final long projectNumber)
            throws IOException {
        return listItemsForUser(
                username, projectNumber, GitHubListProjectItemsFilter.empty(), GitHubPageRequest.byCursor());
    }

    /**
     * List items for user ({@code GET /users/{username}/projectsV2/{project_number}/items}).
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
    public GitHubPage<GitHubProjectItem> listItemsForUser(
            final String username, final long projectNumber, final GitHubPageRequest request) throws IOException {
        return listItemsForUser(username, projectNumber, GitHubListProjectItemsFilter.empty(), request);
    }

    /**
     * List items for user ({@code GET /users/{username}/projectsV2/{project_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForUser(
            final String username, final long projectNumber, final GitHubListProjectItemsFilter filter)
            throws IOException {
        return listItemsForUser(username, projectNumber, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List items for user ({@code GET /users/{username}/projectsV2/{project_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listItemsForUser(
            final String username,
            final long projectNumber,
            final GitHubListProjectItemsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_ITEMS_FOR_USER,
                filter.toQueryParameters(),
                request,
                PROJECT_ITEM_CURSOR_SPEC,
                username,
                projectNumber);
    }

    /**
     * Add item for user ({@code POST /users/{username}/projectsV2/{project_number}/items}).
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
    public GitHubProjectItemSimple addItemForUser(
            final String username, final long projectNumber, final GitHubAddProjectItemPayload payload)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_ITEMS_FOR_USER, username, projectNumber), payload),
                GitHubProjectItemSimple.class);
    }

    /**
     * Get user item ({@code GET /users/{username}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectItem> getUserItem(final String username, final long projectNumber, final long itemId)
            throws IOException {
        return getUserItem(username, projectNumber, itemId, GitHubListProjectViewItemsFilter.empty());
    }

    /**
     * Get user item ({@code GET /users/{username}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubProjectItem> getUserItem(
            final String username,
            final long projectNumber,
            final long itemId,
            final GitHubListProjectViewItemsFilter filter)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(
                get(GET_USER_ITEM, username, projectNumber, itemId).withQuery(filter.toQueryParameters()),
                GitHubProjectItem.class);
    }

    /**
     * Update item for user ({@code PATCH /users/{username}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProjectItem updateItemForUser(
            final String username,
            final long projectNumber,
            final long itemId,
            final GitHubUpdateProjectItemPayload payload)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(patch(GET_USER_ITEM, username, projectNumber, itemId), payload), GitHubProjectItem.class);
    }

    /**
     * Delete item for user ({@code DELETE /users/{username}/projectsV2/{project_number}/items/{item_id}}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param itemId the item_id
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void deleteItemForUser(final String username, final long projectNumber, final long itemId)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_USER_ITEM, username, projectNumber, itemId));
    }

    /**
     * List view items for user ({@code GET /users/{username}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForUser(
            final String username, final long projectNumber, final long viewNumber) throws IOException {
        return listViewItemsForUser(
                username,
                projectNumber,
                viewNumber,
                GitHubListProjectViewItemsFilter.empty(),
                GitHubPageRequest.byCursor());
    }

    /**
     * List view items for user ({@code GET /users/{username}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForUser(
            final String username, final long projectNumber, final long viewNumber, final GitHubPageRequest request)
            throws IOException {
        return listViewItemsForUser(
                username, projectNumber, viewNumber, GitHubListProjectViewItemsFilter.empty(), request);
    }

    /**
     * List view items for user ({@code GET /users/{username}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForUser(
            final String username,
            final long projectNumber,
            final long viewNumber,
            final GitHubListProjectViewItemsFilter filter)
            throws IOException {
        return listViewItemsForUser(username, projectNumber, viewNumber, filter, GitHubPageRequest.byCursor());
    }

    /**
     * List view items for user ({@code GET /users/{username}/projectsV2/{project_number}/views/{view_number}/items}).
     *
     * @param username the username
     * @param projectNumber the project_number
     * @param viewNumber the view_number
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubProjectItem> listViewItemsForUser(
            final String username,
            final long projectNumber,
            final long viewNumber,
            final GitHubListProjectViewItemsFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_VIEW_ITEMS_FOR_USER,
                filter.toQueryParameters(),
                request,
                PROJECT_ITEM_CURSOR_SPEC,
                username,
                projectNumber,
                viewNumber);
    }
}
