package io.github.piotr_janczukowicz.github.api.gitignore;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubGitignoreApi extends GitHubResourceApi {
    private static final PathTemplate GET_ALL_TEMPLATES = PathTemplate.of("/gitignore/templates");
    private static final PathTemplate GET_TEMPLATE = PathTemplate.of("/gitignore/templates/{name}");
    private static final JsonType<List<String>> STRING_LIST_TYPE = JsonTypes.listOf(String.class);

    public GitHubGitignoreApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all templates ({@code GET /gitignore/templates}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<String> getAllTemplates() throws IOException {
        return caller.fetch(get(GET_ALL_TEMPLATES), STRING_LIST_TYPE);
    }

    /**
     * Get template ({@code GET /gitignore/templates/{name}}).
     *
     * @param name the name
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code name} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubGitignoreTemplate> getTemplate(final String name) throws IOException {
        requireNotBlank(name, "name");
        return caller.find(get(GET_TEMPLATE, name), GitHubGitignoreTemplate.class);
    }
}
