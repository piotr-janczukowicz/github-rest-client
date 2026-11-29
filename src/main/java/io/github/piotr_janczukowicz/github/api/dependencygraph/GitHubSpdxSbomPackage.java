package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSpdxSbomPackage(
        @JsonProperty("SPDXID") String spdxId,
        String name,
        @JsonProperty("versionInfo") String versionInfo,
        @JsonProperty("downloadLocation") String downloadLocation,
        @JsonProperty("filesAnalyzed") boolean filesAnalyzed,
        @JsonProperty("licenseConcluded") @Nullable String licenseConcluded,
        @JsonProperty("licenseDeclared") @Nullable String licenseDeclared,
        @Nullable String supplier,
        @JsonProperty("copyrightText") @Nullable String copyrightText,
        @JsonProperty("externalRefs") @Nullable List<GitHubSpdxSbomExternalRef> externalRefs) {
    public GitHubSpdxSbomPackage {
        requireNonNull(spdxId, "spdxId");
        requireNonNull(name, "name");
        requireNonNull(versionInfo, "versionInfo");
        requireNonNull(downloadLocation, "downloadLocation");
    }
}
