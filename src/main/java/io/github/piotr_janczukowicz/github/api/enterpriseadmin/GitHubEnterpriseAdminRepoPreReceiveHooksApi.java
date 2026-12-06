package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubEnterpriseAdminRepoPreReceiveHooksApi extends GitHubResourceApi {
    private static final String PARAM_OWNER = "owner";
    private static final String PARAM_PRERECEIVEHOOKID = "preReceiveHookId";
    private static final String PARAM_REPO = "repo";
    private static final PathTemplate LIST_PRE_RECEIVE_HOOKS_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/pre-receive-hooks");
    private static final PathTemplate GET_PRE_RECEIVE_HOOK_FOR_REPO =
            PathTemplate.of("/repos/{owner}/{repo}/pre-receive-hooks/{pre_receive_hook_id}");
    private static final JsonType<List<GitHubRepositoryPreReceiveHook>> REPOSITORY_PRE_RECEIVE_HOOK_LIST_TYPE =
            JsonTypes.listOf(GitHubRepositoryPreReceiveHook.class);
    private static final GitHubListSpec<GitHubRepositoryPreReceiveHook> REPOSITORY_PRE_RECEIVE_HOOK_SPEC =
            GitHubListSpec.pages(REPOSITORY_PRE_RECEIVE_HOOK_LIST_TYPE);

    public GitHubEnterpriseAdminRepoPreReceiveHooksApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List pre receive hooks for repo ({@code GET /repos/{owner}/{repo}/pre-receive-hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubRepositoryPreReceiveHook> listPreReceiveHooksForRepo(final String owner, final String repo)
            throws IOException {
        return listPreReceiveHooksForRepo(
                owner, repo, GitHubListPreReceiveHooksForRepoFilter.empty(), GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks for repo ({@code GET /repos/{owner}/{repo}/pre-receive-hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubRepositoryPreReceiveHook> listPreReceiveHooksForRepo(
            final String owner, final String repo, final GitHubPageRequest request) throws IOException {
        return listPreReceiveHooksForRepo(owner, repo, GitHubListPreReceiveHooksForRepoFilter.empty(), request);
    }

    /**
     * List pre receive hooks for repo ({@code GET /repos/{owner}/{repo}/pre-receive-hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubRepositoryPreReceiveHook> listPreReceiveHooksForRepo(
            final String owner, final String repo, final GitHubListPreReceiveHooksForRepoFilter filter)
            throws IOException {
        return listPreReceiveHooksForRepo(owner, repo, filter, GitHubPageRequest.byPage());
    }

    /**
     * List pre receive hooks for repo ({@code GET /repos/{owner}/{repo}/pre-receive-hooks}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubPage<GitHubRepositoryPreReceiveHook> listPreReceiveHooksForRepo(
            final String owner,
            final String repo,
            final GitHubListPreReceiveHooksForRepoFilter filter,
            final GitHubPageRequest request)
            throws IOException {
        requireFlavor("enterprise-admin/list-pre-receive-hooks-for-repo", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNonNull(filter, "filter");
        requireNonNull(request, "request");
        return list(
                LIST_PRE_RECEIVE_HOOKS_FOR_REPO,
                filter.toQueryParameters(),
                request,
                REPOSITORY_PRE_RECEIVE_HOOK_SPEC,
                owner,
                repo);
    }

    /**
     * Get pre receive hook for repo ({@code GET /repos/{owner}/{repo}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param preReceiveHookId the pre receive hook id
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public Optional<GitHubRepositoryPreReceiveHook> getPreReceiveHookForRepo(
            final String owner, final String repo, final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/get-pre-receive-hook-for-repo", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.find(
                get(GET_PRE_RECEIVE_HOOK_FOR_REPO, owner, repo, preReceiveHookId),
                GitHubRepositoryPreReceiveHook.class);
    }

    /**
     * Update pre receive hook enforcement for repo ({@code PATCH
     * /repos/{owner}/{repo}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param preReceiveHookId the pre receive hook id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code preReceiveHookId} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubRepositoryPreReceiveHook updatePreReceiveHookEnforcementForRepo(
            final String owner,
            final String repo,
            final String preReceiveHookId,
            final GitHubUpdatePreReceiveHookEnforcementForRepoPayload payload)
            throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook-enforcement-for-repo", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        requireNonNull(payload, "payload");
        return caller.fetch(
                caller.json(patch(GET_PRE_RECEIVE_HOOK_FOR_REPO, owner, repo, preReceiveHookId), payload),
                GitHubRepositoryPreReceiveHook.class);
    }

    /**
     * Update pre receive hook enforcement for repo ({@code PATCH
     * /repos/{owner}/{repo}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param preReceiveHookId the pre receive hook id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubRepositoryPreReceiveHook updatePreReceiveHookEnforcementForRepo(
            final String owner, final String repo, final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/update-pre-receive-hook-enforcement-for-repo", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.fetch(
                patch(GET_PRE_RECEIVE_HOOK_FOR_REPO, owner, repo, preReceiveHookId),
                GitHubRepositoryPreReceiveHook.class);
    }

    /**
     * Remove pre receive hook enforcement for repo ({@code DELETE
     * /repos/{owner}/{repo}/pre-receive-hooks/{pre_receive_hook_id}}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param preReceiveHookId the pre receive hook id
     * @return the resource
     * @throws IllegalArgumentException if {@code owner}, {@code repo} or {@code preReceiveHookId} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHES}
     */
    @Flavors(GitHubFlavor.GHES)
    public GitHubRepositoryPreReceiveHook removePreReceiveHookEnforcementForRepo(
            final String owner, final String repo, final String preReceiveHookId) throws IOException {
        requireFlavor("enterprise-admin/remove-pre-receive-hook-enforcement-for-repo", GitHubFlavor.GHES);
        requireNotBlank(owner, PARAM_OWNER);
        requireNotBlank(repo, PARAM_REPO);
        requireNotBlank(preReceiveHookId, PARAM_PRERECEIVEHOOKID);
        return caller.fetch(
                delete(GET_PRE_RECEIVE_HOOK_FOR_REPO, owner, repo, preReceiveHookId),
                GitHubRepositoryPreReceiveHook.class);
    }
}
