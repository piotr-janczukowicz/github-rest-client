package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubProjectsDraftsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_DRAFT_ITEM_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/drafts");
    private static final PathTemplate CREATE_DRAFT_ITEM_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/user/{user_id}/projectsV2/{project_number}/drafts");

    public GitHubProjectsDraftsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create draft item for org ({@code POST /orgs/{org}/projectsV2/{project_number}/drafts}).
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
    public GitHubProjectItemSimple createDraftItemForOrg(
            final String org, final long projectNumber, final GitHubCreateDraftItemPayload payload) throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_DRAFT_ITEM_FOR_ORG, org, projectNumber), payload),
                GitHubProjectItemSimple.class);
    }

    /**
     * Create draft item for authenticated user ({@code POST /user/{user_id}/projectsV2/{project_number}/drafts}).
     *
     * @param userId the user_id
     * @param projectNumber the project_number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code userId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubProjectItemSimple createDraftItemForAuthenticatedUser(
            final String userId, final long projectNumber, final GitHubCreateDraftItemPayload payload)
            throws IOException {
        requireNotBlank(userId, "userId");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_DRAFT_ITEM_FOR_AUTHENTICATED_USER, userId, projectNumber), payload),
                GitHubProjectItemSimple.class);
    }
}
