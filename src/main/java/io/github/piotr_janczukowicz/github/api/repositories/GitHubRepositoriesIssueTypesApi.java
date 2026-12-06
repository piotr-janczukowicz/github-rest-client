package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueType;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubRepositoriesIssueTypesApi extends GitHubResourceApi {
    private static final PathTemplate LIST_ISSUE_TYPES = PathTemplate.of("/repos/{owner}/{repo}/issue-types");
    private static final JsonType<List<GitHubIssueType>> ISSUE_TYPE_LIST_TYPE = JsonTypes.listOf(GitHubIssueType.class);

    public GitHubRepositoriesIssueTypesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * List issue types ({@code GET /repos/{owner}/{repo}/issue-types}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     * @throws UnsupportedOperationException if the client is limited to a flavor other than {@code CLOUD} or
     *     {@code GHEC}
     */
    @Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
    public List<GitHubIssueType> listIssueTypes(final String owner, final String repo) throws IOException {
        requireFlavor("repos/list-issue-types", GitHubFlavor.CLOUD, GitHubFlavor.GHEC);
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(get(LIST_ISSUE_TYPES, owner, repo), ISSUE_TYPE_LIST_TYPE);
    }
}
