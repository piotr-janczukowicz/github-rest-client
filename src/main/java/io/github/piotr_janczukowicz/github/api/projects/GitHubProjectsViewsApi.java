package io.github.piotr_janczukowicz.github.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubProjectsViewsApi extends GitHubResourceApi {
    private static final PathTemplate CREATE_VIEW_FOR_ORG =
            PathTemplate.of("/orgs/{org}/projectsV2/{project_number}/views");
    private static final PathTemplate CREATE_VIEW_FOR_USER =
            PathTemplate.of("/users/{user_id}/projectsV2/{project_number}/views");

    public GitHubProjectsViewsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Create view for org ({@code POST /orgs/{org}/projectsV2/{project_number}/views}).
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
    public GitHubProjectView createViewForOrg(
            final String org, final long projectNumber, final GitHubCreateProjectViewPayload payload)
            throws IOException {
        requireNotBlank(org, "org");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_VIEW_FOR_ORG, org, projectNumber), payload), GitHubProjectView.class);
    }

    /**
     * Create view for user ({@code POST /users/{user_id}/projectsV2/{project_number}/views}).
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
    public GitHubProjectView createViewForUser(
            final String userId, final long projectNumber, final GitHubCreateProjectViewPayload payload)
            throws IOException {
        requireNotBlank(userId, "userId");
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(post(CREATE_VIEW_FOR_USER, userId, projectNumber), payload), GitHubProjectView.class);
    }
}
