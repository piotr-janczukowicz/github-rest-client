package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubListSpec;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKind;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubCopilotSpaceApi extends GitHubResourceApi {
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_FOR_ORG = PathTemplate.of("/orgs/{org}/copilot-spaces");
    private static final PathTemplate GET_FOR_ORG = PathTemplate.of("/orgs/{org}/copilot-spaces/{space_number}");
    private static final PathTemplate LIST_FOR_USER = PathTemplate.of("/users/{username}/copilot-spaces");
    private static final PathTemplate GET_FOR_USER = PathTemplate.of("/users/{username}/copilot-spaces/{space_number}");
    private static final GitHubListSpec<GitHubCopilotSpace> COPILOT_SPACES_PAGE_CURSOR_SPEC = GitHubListSpec.wrapped(
            Set.of(GitHubPageRequestKind.CURSOR), GitHubCopilotSpacesPage.class, GitHubCopilotSpacesPage::spaces, null);

    public GitHubCopilotSpaceApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List for org ({@code GET /orgs/{org}/copilot-spaces}).
     *
     * @param org the org
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCopilotSpace> listForOrg(final String org) throws IOException {
        return listForOrg(org, GitHubPageRequest.byCursor());
    }

    /**
     * List for org ({@code GET /orgs/{org}/copilot-spaces}).
     *
     * @param org the org
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCopilotSpace> listForOrg(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("copilot-spaces/list-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_FOR_ORG, Map.of(), request, COPILOT_SPACES_PAGE_CURSOR_SPEC, org);
    }

    /**
     * Create for org ({@code POST /orgs/{org}/copilot-spaces}).
     *
     * @param org the org
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpace createForOrg(final String org, final GitHubCreateCopilotSpaceForOrgPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/create-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_ORG, org), payload), GitHubCopilotSpace.class);
    }

    /**
     * Get for org ({@code GET /orgs/{org}/copilot-spaces/{space_number}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpace> getForOrg(final String org, final long spaceNumber) throws IOException {
        requireFlavor("copilot-spaces/get-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.find(get(GET_FOR_ORG, org, spaceNumber), GitHubCopilotSpace.class);
    }

    /**
     * Update for org ({@code PUT /orgs/{org}/copilot-spaces/{space_number}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpace updateForOrg(
            final String org, final long spaceNumber, final GitHubUpdateCopilotSpaceForOrgPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_FOR_ORG, org, spaceNumber), payload), GitHubCopilotSpace.class);
    }

    /**
     * Delete for org ({@code DELETE /orgs/{org}/copilot-spaces/{space_number}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteForOrg(final String org, final long spaceNumber) throws IOException {
        requireFlavor("copilot-spaces/delete-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        caller.send(delete(GET_FOR_ORG, org, spaceNumber));
    }

    /**
     * List for user ({@code GET /users/{username}/copilot-spaces}).
     *
     * @param username the username
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCopilotSpace> listForUser(final String username) throws IOException {
        return listForUser(username, GitHubPageRequest.byCursor());
    }

    /**
     * List for user ({@code GET /users/{username}/copilot-spaces}).
     *
     * @param username the username
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubPage<GitHubCopilotSpace> listForUser(final String username, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("copilot-spaces/list-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(request, "request");
        return list(LIST_FOR_USER, Map.of(), request, COPILOT_SPACES_PAGE_CURSOR_SPEC, username);
    }

    /**
     * Create for user ({@code POST /users/{username}/copilot-spaces}).
     *
     * @param username the username
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpace createForUser(final String username, final GitHubCreateCopilotSpaceForUserPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/create-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_FOR_USER, username), payload), GitHubCopilotSpace.class);
    }

    /**
     * Get for user ({@code GET /users/{username}/copilot-spaces/{space_number}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpace> getForUser(final String username, final long spaceNumber) throws IOException {
        requireFlavor("copilot-spaces/get-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.find(get(GET_FOR_USER, username, spaceNumber), GitHubCopilotSpace.class);
    }

    /**
     * Update for user ({@code PUT /users/{username}/copilot-spaces/{space_number}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpace updateForUser(
            final String username, final long spaceNumber, final GitHubUpdateCopilotSpaceForUserPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_FOR_USER, username, spaceNumber), payload), GitHubCopilotSpace.class);
    }

    /**
     * Delete for user ({@code DELETE /users/{username}/copilot-spaces/{space_number}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void deleteForUser(final String username, final long spaceNumber) throws IOException {
        requireFlavor("copilot-spaces/delete-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        caller.send(delete(GET_FOR_USER, username, spaceNumber));
    }
}
