package io.github.piotr_janczukowicz.github.api.dependencygraph;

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
class GitHubEnterpriseLicensePolicyItemPackageTest {

    private static GitHubEnterpriseLicensePolicyItemPackageBuilder valid() {
        return GitHubEnterpriseLicensePolicyItemPackageBuilder.builder(
                DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("packageManager", valid().packageManager(null)),
                Arguments.of("name", valid().name(null)),
                Arguments.of("action", valid().action(null)),
                Arguments.of("reason", valid().reason(null)),
                Arguments.of("extraAllowedSpdxIds", valid().extraAllowedSpdxIds(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubEnterpriseLicensePolicyItemPackageBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldCopyExtraAllowedSpdxIds_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubEnterpriseLicensePolicyItemPackage value = GitHubEnterpriseLicensePolicyItemPackageBuilder.builder(
                        DependencyGraphCatalogFixtures.enterpriseLicensePolicyItemPackage())
                .extraAllowedSpdxIds(source)
                .build();

        source.clear();

        assertThat(value.extraAllowedSpdxIds()).isEqualTo(List.of("item-0"));
    }
}
