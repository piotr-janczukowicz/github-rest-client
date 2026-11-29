package io.github.piotr_janczukowicz.github.api.organizations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateCustomRepoRolePayloadTest {

    private static GitHubCreateCustomRepoRolePayloadBuilder valid() {
        return GitHubCreateCustomRepoRolePayloadBuilder.builder(
                OrganizationsCatalogFixtures.createCustomRepoRolePayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("baseRole", valid().baseRole(null)),
                Arguments.of("permissions", valid().permissions(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateCustomRepoRolePayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopyPermissions_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateCustomRepoRolePayload value = GitHubCreateCustomRepoRolePayloadBuilder.builder(
                        OrganizationsCatalogFixtures.createCustomRepoRolePayload())
                .permissions(source)
                .build();

        source.clear();

        assertThat(value.permissions()).isEqualTo(List.of("item-0"));
    }
}
