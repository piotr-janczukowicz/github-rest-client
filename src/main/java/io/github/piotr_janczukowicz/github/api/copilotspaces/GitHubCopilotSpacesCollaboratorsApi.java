package io.github.piotr_janczukowicz.github.api.copilotspaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Optional;

public final class GitHubCopilotSpacesCollaboratorsApi extends GitHubResourceApi {
    private static final String PARAM_ACTORIDENTIFIER = "actorIdentifier";
    private static final String PARAM_ACTORTYPE = "actorType";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_USERNAME = "username";
    private static final PathTemplate LIST_COLLABORATORS_FOR_ORG =
            PathTemplate.of("/orgs/{org}/copilot-spaces/{space_number}/collaborators");
    private static final PathTemplate UPDATE_COLLABORATOR_FOR_ORG =
            PathTemplate.of("/orgs/{org}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}");
    private static final PathTemplate LIST_COLLABORATORS_FOR_USER =
            PathTemplate.of("/users/{username}/copilot-spaces/{space_number}/collaborators");
    private static final PathTemplate UPDATE_COLLABORATOR_FOR_USER = PathTemplate.of(
            "/users/{username}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}");

    public GitHubCopilotSpacesCollaboratorsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List collaborators for org ({@code GET /orgs/{org}/copilot-spaces/{space_number}/collaborators}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceCollaboratorsPage listCollaboratorsForOrg(final String org, final long spaceNumber)
            throws IOException {
        requireFlavor("copilot-spaces/list-collaborators-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(
                get(LIST_COLLABORATORS_FOR_ORG, org, spaceNumber), GitHubCopilotSpaceCollaboratorsPage.class);
    }

    /**
     * Add collaborator for org ({@code POST /orgs/{org}/copilot-spaces/{space_number}/collaborators}).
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
    public GitHubCopilotSpaceCollaborator addCollaboratorForOrg(
            final String org, final long spaceNumber, final GitHubAddCollaboratorForOrgPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/add-collaborator-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_COLLABORATORS_FOR_ORG, org, spaceNumber), payload),
                GitHubCopilotSpaceCollaborator.class);
    }

    /**
     * Update collaborator for org ({@code PUT
     * /orgs/{org}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param actorType the actor type
     * @param actorIdentifier the actor identifier
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code org} or {@code actorIdentifier} is blank
     * @throws NullPointerException if {@code actorType} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpaceCollaborator> updateCollaboratorForOrg(
            final String org,
            final long spaceNumber,
            final GitHubCopilotSpaceActorType actorType,
            final String actorIdentifier,
            final GitHubUpdateCollaboratorPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-collaborator-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNotBlank(actorIdentifier, PARAM_ACTORIDENTIFIER);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(
                        put(UPDATE_COLLABORATOR_FOR_ORG, org, spaceNumber, actorType.value(), actorIdentifier),
                        payload),
                GitHubCopilotSpaceCollaborator.class);
    }

    /**
     * Remove collaborator for org ({@code DELETE
     * /orgs/{org}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}}).
     *
     * @param org the org
     * @param spaceNumber the space number
     * @param actorType the actor type
     * @param actorIdentifier the actor identifier
     * @throws IllegalArgumentException if {@code org} or {@code actorIdentifier} is blank
     * @throws NullPointerException if {@code actorType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeCollaboratorForOrg(
            final String org,
            final long spaceNumber,
            final GitHubCopilotSpaceActorType actorType,
            final String actorIdentifier)
            throws IOException {
        requireFlavor("copilot-spaces/remove-collaborator-for-org", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNotBlank(actorIdentifier, PARAM_ACTORIDENTIFIER);
        caller.send(delete(UPDATE_COLLABORATOR_FOR_ORG, org, spaceNumber, actorType.value(), actorIdentifier));
    }

    /**
     * List collaborators for user ({@code GET /users/{username}/copilot-spaces/{space_number}/collaborators}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @return the resource
     * @throws IllegalArgumentException if {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotSpaceCollaboratorsPage listCollaboratorsForUser(final String username, final long spaceNumber)
            throws IOException {
        requireFlavor("copilot-spaces/list-collaborators-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        return caller.fetch(
                get(LIST_COLLABORATORS_FOR_USER, username, spaceNumber), GitHubCopilotSpaceCollaboratorsPage.class);
    }

    /**
     * Add collaborator for user ({@code POST /users/{username}/copilot-spaces/{space_number}/collaborators}).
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
    public GitHubCopilotSpaceCollaborator addCollaboratorForUser(
            final String username, final long spaceNumber, final GitHubAddCollaboratorForUserPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/add-collaborator-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_COLLABORATORS_FOR_USER, username, spaceNumber), payload),
                GitHubCopilotSpaceCollaborator.class);
    }

    /**
     * Update collaborator for user ({@code PUT
     * /users/{username}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param actorType the actor type
     * @param actorIdentifier the actor identifier
     * @param payload the request body
     * @return the resource, or empty when GitHub answers with no body
     * @throws IllegalArgumentException if {@code username} or {@code actorIdentifier} is blank
     * @throws NullPointerException if {@code actorType} or {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSpaceCollaborator> updateCollaboratorForUser(
            final String username,
            final long spaceNumber,
            final GitHubCopilotSpaceActorType actorType,
            final String actorIdentifier,
            final GitHubUpdateCollaboratorPayload payload)
            throws IOException {
        requireFlavor("copilot-spaces/update-collaborator-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNotBlank(actorIdentifier, PARAM_ACTORIDENTIFIER);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetchOptional(
                caller.json(
                        put(UPDATE_COLLABORATOR_FOR_USER, username, spaceNumber, actorType.value(), actorIdentifier),
                        payload),
                GitHubCopilotSpaceCollaborator.class);
    }

    /**
     * Remove collaborator for user ({@code DELETE
     * /users/{username}/copilot-spaces/{space_number}/collaborators/{actor_type}/{actor_identifier}}).
     *
     * @param username the username
     * @param spaceNumber the space number
     * @param actorType the actor type
     * @param actorIdentifier the actor identifier
     * @throws IllegalArgumentException if {@code username} or {@code actorIdentifier} is blank
     * @throws NullPointerException if {@code actorType} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public void removeCollaboratorForUser(
            final String username,
            final long spaceNumber,
            final GitHubCopilotSpaceActorType actorType,
            final String actorIdentifier)
            throws IOException {
        requireFlavor("copilot-spaces/remove-collaborator-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(username, PARAM_USERNAME);
        requireNonNull(actorType, PARAM_ACTORTYPE);
        requireNotBlank(actorIdentifier, PARAM_ACTORIDENTIFIER);
        caller.send(delete(UPDATE_COLLABORATOR_FOR_USER, username, spaceNumber, actorType.value(), actorIdentifier));
    }
}
