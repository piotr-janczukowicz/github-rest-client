package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrganizationPatGrantRequestTest {

    private static GitHubOrganizationPatGrantRequestBuilder valid() {
        return GitHubOrganizationPatGrantRequestBuilder.builder(
                OrganizationsCatalogFixtures.organizationPatGrantRequest());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("owner", valid().owner(null)),
                Arguments.of("repositorySelection", valid().repositorySelection(null)),
                Arguments.of("repositoriesUrl", valid().repositoriesUrl(null)),
                Arguments.of("permissions", valid().permissions(null)),
                Arguments.of("createdAt", valid().createdAt(null)),
                Arguments.of("tokenName", valid().tokenName(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubOrganizationPatGrantRequestBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
