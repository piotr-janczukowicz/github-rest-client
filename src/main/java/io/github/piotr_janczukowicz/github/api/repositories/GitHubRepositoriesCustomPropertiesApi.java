package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubCustomPropertyValue;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;

public final class GitHubRepositoriesCustomPropertiesApi extends GitHubResourceApi {
    private static final PathTemplate CUSTOM_PROPERTIES_FOR_REPOS_GET_REPOSITO =
            PathTemplate.of("/repos/{owner}/{repo}/properties/values");
    private static final JsonType<List<GitHubCustomPropertyValue>> CUSTOM_PROPERTY_VALUE_LIST_TYPE =
            JsonTypes.listOf(GitHubCustomPropertyValue.class);

    public GitHubRepositoriesCustomPropertiesApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Custom properties for repos get repository values ({@code GET /repos/{owner}/{repo}/properties/values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @return the items
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCustomPropertyValue> customPropertiesForReposGetRepositoryValues(
            final String owner, final String repo) throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        return caller.fetch(
                get(CUSTOM_PROPERTIES_FOR_REPOS_GET_REPOSITO, owner, repo), CUSTOM_PROPERTY_VALUE_LIST_TYPE);
    }

    /**
     * Custom properties for repos create or update repository values ({@code PATCH
     * /repos/{owner}/{repo}/properties/values}).
     *
     * @param owner the owner
     * @param repo the repo
     * @param payload the request body
     * @throws IllegalArgumentException if {@code owner} or {@code repo} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public void customPropertiesForReposCreateOrUpdateRepositoryValues(
            final String owner,
            final String repo,
            final GitHubCustomPropertiesForReposCreateOrUpdateRepositoryValuesPayload payload)
            throws IOException {
        requireNotBlank(owner, "owner");
        requireNotBlank(repo, "repo");
        requireNonNull(payload, "payload");
        caller.send(caller.json(patch(CUSTOM_PROPERTIES_FOR_REPOS_GET_REPOSITO, owner, repo), payload));
    }
}
