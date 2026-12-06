package io.github.piotr_janczukowicz.github.api.copilot;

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
import io.github.piotr_janczukowicz.http.HttpStatus;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;
import java.util.Optional;
import java.util.Set;

public final class GitHubCopilotUserManagementApi extends GitHubResourceApi {
    private static final String PARAM_ENTERPRISE = "enterprise";
    private static final String PARAM_ORG = "org";
    private static final String PARAM_PAYLOAD = "payload";
    private static final PathTemplate GET_COPILOT_ORGANIZATION_DETAILS = PathTemplate.of("/orgs/{org}/copilot/billing");
    private static final PathTemplate LIST_COPILOT_SEATS = PathTemplate.of("/orgs/{org}/copilot/billing/seats");
    private static final PathTemplate ADD_COPILOT_SEATS_FOR_TEAMS =
            PathTemplate.of("/orgs/{org}/copilot/billing/selected_teams");
    private static final PathTemplate ADD_COPILOT_SEATS_FOR_USERS =
            PathTemplate.of("/orgs/{org}/copilot/billing/selected_users");
    private static final PathTemplate GET_COPILOT_SEAT_DETAILS_FOR_USER =
            PathTemplate.of("/orgs/{org}/members/{username}/copilot");
    private static final PathTemplate LIST_COPILOT_SEATS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/copilot/billing/seats");
    private static final PathTemplate ADD_COPILOT_SEATS_FOR_ENTERPRISE_TEAMS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/billing/selected_enterprise_teams");
    private static final PathTemplate ADD_COPILOT_SEATS_FOR_ENTERPRISE_USERS =
            PathTemplate.of("/enterprises/{enterprise}/copilot/billing/selected_users");
    private static final PathTemplate GET_COPILOT_SEAT_DETAILS_FOR_ENTERPRISE =
            PathTemplate.of("/enterprises/{enterprise}/members/{username}/copilot");
    private static final GitHubListSpec<GitHubCopilotSeatDetails> LIST_COPILOT_SEATS_RESPONSE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListCopilotSeatsResponse.class,
                    GitHubListCopilotSeatsResponse::seats,
                    GitHubListCopilotSeatsResponse::totalSeats);
    private static final GitHubListSpec<GitHubCopilotSeatDetails> LIST_COPILOT_SEATS_FOR_ENTERPRISE_RESPONSE_SPEC =
            GitHubListSpec.wrapped(
                    Set.of(GitHubPageRequestKind.PAGE),
                    GitHubListCopilotSeatsForEnterpriseResponse.class,
                    GitHubListCopilotSeatsForEnterpriseResponse::seats,
                    GitHubListCopilotSeatsForEnterpriseResponse::totalSeats);

    public GitHubCopilotUserManagementApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get copilot organization details ({@code GET /orgs/{org}/copilot/billing}).
     *
     * @param org the org
     * @return the resource
     * @throws IllegalArgumentException if {@code org} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCopilotOrganizationDetails getCopilotOrganizationDetails(final String org) throws IOException {
        requireFlavor("copilot/get-copilot-organization-details", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        return caller.fetch(get(GET_COPILOT_ORGANIZATION_DETAILS, org), GitHubCopilotOrganizationDetails.class);
    }

    /**
     * List copilot seats ({@code GET /orgs/{org}/copilot/billing/seats}).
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
    public GitHubPage<GitHubCopilotSeatDetails> listCopilotSeats(final String org) throws IOException {
        return listCopilotSeats(org, GitHubPageRequest.byPage());
    }

    /**
     * List copilot seats ({@code GET /orgs/{org}/copilot/billing/seats}).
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
    public GitHubPage<GitHubCopilotSeatDetails> listCopilotSeats(final String org, final GitHubPageRequest request)
            throws IOException {
        requireFlavor("copilot/list-copilot-seats", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(request, "request");
        return list(LIST_COPILOT_SEATS, Map.of(), request, LIST_COPILOT_SEATS_RESPONSE_SPEC, org);
    }

    /**
     * Add copilot seats for teams ({@code POST /orgs/{org}/copilot/billing/selected_teams}).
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
    public GitHubAddCopilotSeatsForTeamsResponse addCopilotSeatsForTeams(
            final String org, final GitHubAddCopilotSeatsForTeamsPayload payload) throws IOException {
        requireFlavor("copilot/add-copilot-seats-for-teams", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ADD_COPILOT_SEATS_FOR_TEAMS, org), payload),
                GitHubAddCopilotSeatsForTeamsResponse.class);
    }

    /**
     * Cancel copilot seat assignment for teams ({@code DELETE /orgs/{org}/copilot/billing/selected_teams}).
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
    public GitHubCancelCopilotSeatAssignmentForTeamsResponse cancelCopilotSeatAssignmentForTeams(
            final String org, final GitHubCancelCopilotSeatAssignmentForTeamsPayload payload) throws IOException {
        requireFlavor("copilot/cancel-copilot-seat-assignment-for-teams", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(ADD_COPILOT_SEATS_FOR_TEAMS, org), payload),
                GitHubCancelCopilotSeatAssignmentForTeamsResponse.class);
    }

    /**
     * Add copilot seats for users ({@code POST /orgs/{org}/copilot/billing/selected_users}).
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
    public GitHubAddCopilotSeatsForUsersResponse addCopilotSeatsForUsers(
            final String org, final GitHubAddCopilotSeatsForUsersPayload payload) throws IOException {
        requireFlavor("copilot/add-copilot-seats-for-users", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ADD_COPILOT_SEATS_FOR_USERS, org), payload),
                GitHubAddCopilotSeatsForUsersResponse.class);
    }

    /**
     * Cancel copilot seat assignment for users ({@code DELETE /orgs/{org}/copilot/billing/selected_users}).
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
    public GitHubCancelCopilotSeatAssignmentForUsersResponse cancelCopilotSeatAssignmentForUsers(
            final String org, final GitHubCancelCopilotSeatAssignmentForUsersPayload payload) throws IOException {
        requireFlavor("copilot/cancel-copilot-seat-assignment-for-users", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(ADD_COPILOT_SEATS_FOR_USERS, org), payload),
                GitHubCancelCopilotSeatAssignmentForUsersResponse.class);
    }

    /**
     * Get copilot seat details for user ({@code GET /orgs/{org}/members/{username}/copilot}).
     *
     * @param org the org
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code org} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public Optional<GitHubCopilotSeatDetails> getCopilotSeatDetailsForUser(final String org, final String username)
            throws IOException {
        requireFlavor("copilot/get-copilot-seat-details-for-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(org, PARAM_ORG);
        requireNotBlank(username, "username");
        return caller.find(get(GET_COPILOT_SEAT_DETAILS_FOR_USER, org, username), GitHubCopilotSeatDetails.class);
    }

    /**
     * List copilot seats for enterprise ({@code GET /enterprises/{enterprise}/copilot/billing/seats}).
     *
     * @param enterprise the enterprise
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCopilotSeatDetails> listCopilotSeatsForEnterprise(final String enterprise)
            throws IOException {
        return listCopilotSeatsForEnterprise(enterprise, GitHubPageRequest.byPage());
    }

    /**
     * List copilot seats for enterprise ({@code GET /enterprises/{enterprise}/copilot/billing/seats}).
     *
     * @param enterprise the enterprise
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubPage<GitHubCopilotSeatDetails> listCopilotSeatsForEnterprise(
            final String enterprise, final GitHubPageRequest request) throws IOException {
        requireFlavor("copilot/list-copilot-seats-for-enterprise", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(request, "request");
        return list(
                LIST_COPILOT_SEATS_FOR_ENTERPRISE,
                Map.of(),
                request,
                LIST_COPILOT_SEATS_FOR_ENTERPRISE_RESPONSE_SPEC,
                enterprise);
    }

    /**
     * Add copilot seats for enterprise teams ({@code POST
     * /enterprises/{enterprise}/copilot/billing/selected_enterprise_teams}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubAddCopilotSeatsForEnterpriseTeamsResponse addCopilotSeatsForEnterpriseTeams(
            final String enterprise, final GitHubAddCopilotSeatsForEnterpriseTeamsPayload payload) throws IOException {
        requireFlavor("copilot/add-copilot-seats-for-enterprise-teams", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ADD_COPILOT_SEATS_FOR_ENTERPRISE_TEAMS, enterprise), payload),
                GitHubAddCopilotSeatsForEnterpriseTeamsResponse.class);
    }

    /**
     * Cancel copilot seats for enterprise teams ({@code DELETE
     * /enterprises/{enterprise}/copilot/billing/selected_enterprise_teams}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the answer, one record per success status
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubCancelCopilotSeatsForEnterpriseTeamsResult cancelCopilotSeatsForEnterpriseTeams(
            final String enterprise, final GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsPayload payload)
            throws IOException {
        requireFlavor("copilot/cancel-copilot-seats-for-enterprise-teams", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.<GitHubCancelCopilotSeatsForEnterpriseTeamsResult>fetchByStatus(
                caller.json(delete(ADD_COPILOT_SEATS_FOR_ENTERPRISE_TEAMS, enterprise), payload),
                answer -> new GitHubCancelCopilotSeatsForEnterpriseTeamsResult.Ok(
                        answer.as(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsResponse.class)),
                Map.of(
                        HttpStatus.ACCEPTED,
                        answer -> new GitHubCancelCopilotSeatsForEnterpriseTeamsResult.Accepted(
                                answer.as(GitHubCancelCopilotSeatAssignmentForEnterpriseTeamsAcceptedResponse.class))));
    }

    /**
     * Add copilot seats for enterprise users ({@code POST /enterprises/{enterprise}/copilot/billing/selected_users}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubAddCopilotSeatsForEnterpriseUsersResponse addCopilotSeatsForEnterpriseUsers(
            final String enterprise, final GitHubAddCopilotSeatsForEnterpriseUsersPayload payload) throws IOException {
        requireFlavor("copilot/add-copilot-seats-for-enterprise-users", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ADD_COPILOT_SEATS_FOR_ENTERPRISE_USERS, enterprise), payload),
                GitHubAddCopilotSeatsForEnterpriseUsersResponse.class);
    }

    /**
     * Cancel copilot seats for enterprise users ({@code DELETE
     * /enterprises/{enterprise}/copilot/billing/selected_users}).
     *
     * @param enterprise the enterprise
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code enterprise} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse cancelCopilotSeatsForEnterpriseUsers(
            final String enterprise, final GitHubCancelCopilotSeatAssignmentForEnterpriseUsersPayload payload)
            throws IOException {
        requireFlavor("copilot/cancel-copilot-seats-for-enterprise-users", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(delete(ADD_COPILOT_SEATS_FOR_ENTERPRISE_USERS, enterprise), payload),
                GitHubCancelCopilotSeatAssignmentForEnterpriseUsersResponse.class);
    }

    /**
     * Get copilot seat details for enterprise user ({@code GET /enterprises/{enterprise}/members/{username}/copilot}).
     *
     * @param enterprise the enterprise
     * @param username the username
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code enterprise} or {@code username} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC}
     */
    @Flavors(GitHubFlavor.GHEC)
    public Optional<GitHubGetCopilotSeatDetailsForEnterpriseUserResponse> getCopilotSeatDetailsForEnterpriseUser(
            final String enterprise, final String username) throws IOException {
        requireFlavor("copilot/get-copilot-seat-details-for-enterprise-user", GitHubFlavor.GHEC);
        requireNotBlank(enterprise, PARAM_ENTERPRISE);
        requireNotBlank(username, "username");
        return caller.find(
                get(GET_COPILOT_SEAT_DETAILS_FOR_ENTERPRISE, enterprise, username),
                GitHubGetCopilotSeatDetailsForEnterpriseUserResponse.class);
    }
}
