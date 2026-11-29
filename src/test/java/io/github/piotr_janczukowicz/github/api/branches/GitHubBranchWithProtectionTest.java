package io.github.piotr_janczukowicz.github.api.branches;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubBranchWithProtectionTest {

    private static GitHubBranchWithProtectionBuilder valid() {
        return GitHubBranchWithProtectionBuilder.builder(BranchesCatalogFixtures.branchWithProtection());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("name", valid().name(null)),
                Arguments.of("commit", valid().commit(null)),
                Arguments.of("links", valid().links(null)),
                Arguments.of("protection", valid().protection(null)),
                Arguments.of("protectionUrl", valid().protectionUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubBranchWithProtectionBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
