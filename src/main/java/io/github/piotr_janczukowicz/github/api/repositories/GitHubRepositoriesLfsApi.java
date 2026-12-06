package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;

public final class GitHubRepositoriesLfsApi extends GitHubResourceApi {
    private static final PathTemplate ENABLE_LFS_FOR_REPO = PathTemplate.of("/repos/{owner}/{repo}/lfs");

    public GitHubRepositoriesLfsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Enable lfs for repo ({@code PUT /repos/{owner}/{repo}/lfs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void enableLfsForRepo(final String owner, final String repo) throws IOException {
        requireFlavor("repos/enable-lfs-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        caller.send(put(ENABLE_LFS_FOR_REPO, owner, repo));
    }

    /**
     * Disable lfs for repo ({@code DELETE /repos/{owner}/{repo}/lfs}).
     *
     * @param owner the owner
     * @param repo the repo
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code GHEC} or
     *     {@code GHES}
     */
    @Flavors({GitHubFlavor.GHEC, GitHubFlavor.GHES})
    public void disableLfsForRepo(final String owner, final String repo) throws IOException {
        requireFlavor("repos/disable-lfs-for-repo", GitHubFlavor.GHEC, GitHubFlavor.GHES);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        caller.send(delete(ENABLE_LFS_FOR_REPO, owner, repo));
    }
}
