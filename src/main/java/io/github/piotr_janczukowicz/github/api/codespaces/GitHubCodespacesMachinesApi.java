package io.github.piotr_janczukowicz.github.api.codespaces;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubCodespacesMachinesApi extends GitHubResourceApi {
    private static final PathTemplate REPO_MACHINES_FOR_AUTHENTICATED_USER =
            PathTemplate.of("/repos/{owner}/{repo}/codespaces/machines");
    private static final PathTemplate CODESPACE_MACHINES_FOR_AUTHENTICATED_USE =
            PathTemplate.of("/user/codespaces/{codespace_name}/machines");

    public GitHubCodespacesMachinesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Repo machines for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces/machines}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespaceMachinesPage repoMachinesForAuthenticatedUser(final String owner, final String repo)
            throws IOException {
        return repoMachinesForAuthenticatedUser(owner, repo, GitHubRepoMachinesForAuthenticatedUserFilter.empty());
    }

    /**
     * Repo machines for authenticated user ({@code GET /repos/{owner}/{repo}/codespaces/machines}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespaceMachinesPage repoMachinesForAuthenticatedUser(
            final String owner, final String repo, final GitHubRepoMachinesForAuthenticatedUserFilter filter)
            throws IOException {
        requireFlavor("codespaces/repo-machines-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(filter, "filter");
        return caller.fetch(
                get(REPO_MACHINES_FOR_AUTHENTICATED_USER, owner, repo).withQuery(filter.toQueryParameters()),
                GitHubCodespaceMachinesPage.class);
    }

    /**
     * Codespace machines for authenticated user ({@code GET /user/codespaces/{codespace_name}/machines}).
     *
     * @param codespaceName the codespace name
     * @return the resource
     * @throws IllegalArgumentException if {@code codespaceName} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public GitHubCodespaceMachinesPage codespaceMachinesForAuthenticatedUser(final String codespaceName)
            throws IOException {
        requireFlavor("codespaces/codespace-machines-for-authenticated-user", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(codespaceName, "codespaceName");
        return caller.fetch(
                get(CODESPACE_MACHINES_FOR_AUTHENTICATED_USE, codespaceName), GitHubCodespaceMachinesPage.class);
    }
}
