package io.github.piotr_janczukowicz.github.api.apps;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.github.client.pagination.GitHubListSpec;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequestKindValidators;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.Map;

public final class GitHubAppsInstallationsApi extends GitHubResourceApi {
    private static final String PARAM_REQUEST = "request";
    private static final PathTemplate LIST_REPOS_ACCESSIBLE_TO_INSTALLATION =
            PathTemplate.of("/installation/repositories");
    private static final PathTemplate REVOKE_INSTALLATION_ACCESS_TOKEN = PathTemplate.of("/installation/token");
    private static final PathTemplate LIST_INSTALLATIONS_FOR_AUTHENTICATED_USE = PathTemplate.of("/user/installations");
    private static final PathTemplate LIST_INSTALLATION_REPOS_FOR_AUTHENTICATE =
            PathTemplate.of("/user/installations/{installation_id}/repositories");
    private static final PathTemplate ADD_REPO_TO_INSTALLATION_FOR_AUTHENTICAT =
            PathTemplate.of("/user/installations/{installation_id}/repositories/{repository_id}");
    private static final GitHubListSpec<GitHubListReposAccessibleToInstallationRepository>
            LIST_REPOS_ACCESSIBLE_TO_INSTALLATION_PAGE_SPEC = GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubListReposAccessibleToInstallationPage.class,
                    GitHubListReposAccessibleToInstallationPage::repositories,
                    GitHubListReposAccessibleToInstallationPage::totalCount);
    private static final GitHubListSpec<GitHubInstallation> LIST_INSTALLATIONS_FOR_AUTHENTICATED_USER_PAGE_SPEC =
            GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubListInstallationsForAuthenticatedUserPage.class,
                    GitHubListInstallationsForAuthenticatedUserPage::installations,
                    GitHubListInstallationsForAuthenticatedUserPage::totalCount);
    private static final GitHubListSpec<GitHubListInstallationReposForAuthenticatedUserRepository>
            LIST_INSTALLATION_REPOS_FOR_AUTHENTICATED_USER_PAGE_SPEC = GitHubListSpec.wrapped(
                    GitHubPageRequestKindValidators.PAGE,
                    GitHubListInstallationReposForAuthenticatedUserPage.class,
                    GitHubListInstallationReposForAuthenticatedUserPage::repositories,
                    GitHubListInstallationReposForAuthenticatedUserPage::totalCount);

    public GitHubAppsInstallationsApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List repos accessible to installation ({@code GET /installation/repositories}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubListReposAccessibleToInstallationRepository> listReposAccessibleToInstallation()
            throws IOException {
        return listReposAccessibleToInstallation(GitHubPageRequest.byPage());
    }

    /**
     * List repos accessible to installation ({@code GET /installation/repositories}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubListReposAccessibleToInstallationRepository> listReposAccessibleToInstallation(
            final GitHubPageRequest request) throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_REPOS_ACCESSIBLE_TO_INSTALLATION,
                Map.of(),
                request,
                LIST_REPOS_ACCESSIBLE_TO_INSTALLATION_PAGE_SPEC);
    }

    /**
     * Revoke installation access token ({@code DELETE /installation/token}).
     *
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void revokeInstallationAccessToken() throws IOException {
        caller.send(delete(REVOKE_INSTALLATION_ACCESS_TOKEN));
    }

    /**
     * List installations for authenticated user ({@code GET /user/installations}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallationsForAuthenticatedUser() throws IOException {
        return listInstallationsForAuthenticatedUser(GitHubPageRequest.byPage());
    }

    /**
     * List installations for authenticated user ({@code GET /user/installations}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubInstallation> listInstallationsForAuthenticatedUser(final GitHubPageRequest request)
            throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_INSTALLATIONS_FOR_AUTHENTICATED_USE,
                Map.of(),
                request,
                LIST_INSTALLATIONS_FOR_AUTHENTICATED_USER_PAGE_SPEC);
    }

    /**
     * List installation repos for authenticated user ({@code GET /user/installations/{installation_id}/repositories}).
     *
     * @param installationId the installation_id
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubListInstallationReposForAuthenticatedUserRepository>
            listInstallationReposForAuthenticatedUser(final long installationId) throws IOException {
        return listInstallationReposForAuthenticatedUser(installationId, GitHubPageRequest.byPage());
    }

    /**
     * List installation repos for authenticated user ({@code GET /user/installations/{installation_id}/repositories}).
     *
     * @param installationId the installation_id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public GitHubPage<GitHubListInstallationReposForAuthenticatedUserRepository>
            listInstallationReposForAuthenticatedUser(final long installationId, final GitHubPageRequest request)
                    throws IOException {
        requireNonNull(request, PARAM_REQUEST);
        return pageList(
                LIST_INSTALLATION_REPOS_FOR_AUTHENTICATE,
                Map.of(),
                request,
                LIST_INSTALLATION_REPOS_FOR_AUTHENTICATED_USER_PAGE_SPEC,
                installationId);
    }

    /**
     * Add repo to installation for authenticated user ({@code PUT
     * /user/installations/{installation_id}/repositories/{repository_id}}).
     *
     * @param installationId the installation_id
     * @param repositoryId the repository_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void addRepoToInstallationForAuthenticatedUser(final long installationId, final long repositoryId)
            throws IOException {
        caller.send(put(ADD_REPO_TO_INSTALLATION_FOR_AUTHENTICAT, installationId, repositoryId));
    }

    /**
     * Remove repo from installation for authenticated user ({@code DELETE
     * /user/installations/{installation_id}/repositories/{repository_id}}).
     *
     * @param installationId the installation_id
     * @param repositoryId the repository_id
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void removeRepoFromInstallationForAuthenticatedUser(final long installationId, final long repositoryId)
            throws IOException {
        caller.send(delete(ADD_REPO_TO_INSTALLATION_FOR_AUTHENTICAT, installationId, repositoryId));
    }
}
