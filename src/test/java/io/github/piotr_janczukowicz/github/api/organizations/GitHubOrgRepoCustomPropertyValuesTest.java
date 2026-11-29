package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubOrgRepoCustomPropertyValuesTest {

    private static GitHubOrgRepoCustomPropertyValuesBuilder valid() {
        return GitHubOrgRepoCustomPropertyValuesBuilder.builder(
                OrganizationsCatalogFixtures.orgRepoCustomPropertyValues());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("repositoryName", valid().repositoryName(null)),
                Arguments.of("repositoryFullName", valid().repositoryFullName(null)),
                Arguments.of("properties", valid().properties(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubOrgRepoCustomPropertyValuesBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
