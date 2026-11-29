package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubRunnerApplication(
        String os,
        String architecture,
        String downloadUrl,
        String filename,
        @Nullable String tempDownloadToken,
        @Nullable String sha256Checksum) {
    public GitHubRunnerApplication {
        requireNonNull(os, "os");
        requireNonNull(architecture, "architecture");
        requireNonNull(downloadUrl, "downloadUrl");
        requireNonNull(filename, "filename");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code tempDownloadToken} redacted
     */
    @Override
    public String toString() {
        return "GitHubRunnerApplication[os=" + os + ", architecture=" + architecture + ", downloadUrl=" + downloadUrl
                + ", filename=" + filename + ", tempDownloadToken=<redacted>, sha256Checksum=" + sha256Checksum + "]";
    }
}
