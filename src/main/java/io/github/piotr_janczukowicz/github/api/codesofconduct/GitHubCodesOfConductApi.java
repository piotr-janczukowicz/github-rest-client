package io.github.piotr_janczukowicz.github.api.codesofconduct;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.github.api.common.GitHubCodeOfConduct;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubResourceApi;
import io.github.piotr_janczukowicz.github.client.exception.GitHubApiException;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.util.List;
import java.util.Optional;

public final class GitHubCodesOfConductApi extends GitHubResourceApi {
    private static final PathTemplate GET_ALL_CODES_OF_CONDUCT = PathTemplate.of("/codes_of_conduct");
    private static final PathTemplate GET_CONDUCT_CODE = PathTemplate.of("/codes_of_conduct/{key}");
    private static final JsonType<List<GitHubCodeOfConduct>> CODE_OF_CONDUCT_LIST_TYPE =
            JsonTypes.listOf(GitHubCodeOfConduct.class);

    public GitHubCodesOfConductApi(final GitHubCaller caller) {
        super(caller);
    }

    /**
     * Get all codes of conduct ({@code GET /codes_of_conduct}).
     *
     * @return the items
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public List<GitHubCodeOfConduct> getAllCodesOfConduct() throws IOException {
        return caller.fetch(get(GET_ALL_CODES_OF_CONDUCT), CODE_OF_CONDUCT_LIST_TYPE);
    }

    /**
     * Get conduct code ({@code GET /codes_of_conduct/{key}}).
     *
     * @param key the key
     * @return the resource, or empty when GitHub answers 404
     * @throws IllegalArgumentException if {@code key} is blank
     * @throws IOException if the transport fails
     * @throws GitHubApiException if the response is unsuccessful
     */
    public Optional<GitHubCodeOfConduct> getConductCode(final String key) throws IOException {
        requireNotBlank(key, "key");
        return caller.find(get(GET_CONDUCT_CODE, key), GitHubCodeOfConduct.class);
    }
}
