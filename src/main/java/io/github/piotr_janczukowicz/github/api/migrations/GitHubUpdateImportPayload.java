package io.github.piotr_janczukowicz.github.api.migrations;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
@RecordBuilder
@Deprecated
public record GitHubUpdateImportPayload(
        @Nullable String vcsUsername,
        @Nullable String vcsPassword,
        @Nullable GitHubImportVcs vcs,
        @Nullable String tfvcProject) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code vcsPassword} redacted
     */
    @Override
    public String toString() {
        return "GitHubUpdateImportPayload[vcsUsername=" + vcsUsername + ", vcsPassword=<redacted>, vcs=" + vcs
                + ", tfvcProject=" + tfvcProject + "]";
    }
}
