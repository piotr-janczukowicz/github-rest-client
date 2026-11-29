package io.github.piotr_janczukowicz.github.api.common;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonTypeInfo(use = JsonTypeInfo.Id.NONE)
@Flavors(GitHubFlavor.GHEC)
@RecordBuilder
public record GitHubPublicMonitoringRepository(
        String name,
        String fullName,
        @JsonProperty("private") boolean isPrivate,
        @Nullable String htmlUrl) implements GitHubPublicMonitoringAlertRepository {
    public GitHubPublicMonitoringRepository {
        requireNonNull(name, "name");
        requireNonNull(fullName, "fullName");
    }
}
