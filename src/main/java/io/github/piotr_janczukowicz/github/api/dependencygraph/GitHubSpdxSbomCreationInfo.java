package io.github.piotr_janczukowicz.github.api.dependencygraph;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import java.time.Instant;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubSpdxSbomCreationInfo(Instant created, List<String> creators) {

    public GitHubSpdxSbomCreationInfo {
        requireNonNull(created, "created");
        requireNonNull(creators, "creators");
    }
}
