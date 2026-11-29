package io.github.piotr_janczukowicz.github.api.packages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubListPackagesFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenPackageTypeIsNull() {
        final GitHubListPackagesFilterBuilder builder = GitHubListPackagesFilterBuilder.builder(
                        GitHubListPackagesFilterBuilder.builder()
                                .packageType(GitHubPackageType.NPM)
                                .visibility(GitHubPackageListVisibility.PUBLIC)
                                .build())
                .packageType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("packageType");
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitHubListPackagesFilter filter = GitHubListPackagesFilterBuilder.builder()
                .packageType(GitHubPackageType.NPM)
                .visibility(GitHubPackageListVisibility.PUBLIC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("package_type", "npm"), Map.entry("visibility", "public"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitHubListPackagesFilter filter = GitHubListPackagesFilter.of(GitHubPackageType.NPM);

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("package_type", "npm"));
    }
}
