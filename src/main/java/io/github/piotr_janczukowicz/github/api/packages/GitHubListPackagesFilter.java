package io.github.piotr_janczukowicz.github.api.packages;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.annotation.RecordBuilder;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@RecordBuilder
public record GitHubListPackagesFilter(
        GitHubPackageType packageType, @Nullable GitHubPackageListVisibility visibility) {
    public GitHubListPackagesFilter {
        requireNonNull(packageType, "packageType");
    }

    public static GitHubListPackagesFilter of(final GitHubPackageType packageType) {
        return GitHubListPackagesFilterBuilder.builder()
                .packageType(packageType)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("package_type", packageType, GitHubPackageType::value)
                .value("visibility", visibility, GitHubPackageListVisibility::value)
                .build();
    }
}
