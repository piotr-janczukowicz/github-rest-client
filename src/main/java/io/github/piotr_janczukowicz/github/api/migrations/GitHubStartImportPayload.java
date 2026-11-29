package io.github.piotr_janczukowicz.github.api.migrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubStartImportPayload(
        String vcsUrl,
        @Nullable GitHubImportVcs vcs,
        @Nullable String vcsUsername,
        @Nullable String vcsPassword,
        @Nullable String tfvcProject) {
    public GitHubStartImportPayload {
        requireNonNull(vcsUrl, "vcsUrl");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code vcsPassword} redacted
     */
    @Override
    public String toString() {
        return "GitHubStartImportPayload[vcsUrl=" + vcsUrl + ", vcs=" + vcs + ", vcsUsername=" + vcsUsername
                + ", vcsPassword=<redacted>, tfvcProject=" + tfvcProject + "]";
    }
}
