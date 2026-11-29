package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubConcurrencyGroupRunListEntryTest {

    private static GitHubConcurrencyGroupRunListEntryBuilder valid() {
        return GitHubConcurrencyGroupRunListEntryBuilder.builder(ActionsCatalogFixtures.concurrencyGroupRunListEntry());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("groupName", valid().groupName(null)),
                Arguments.of("groupUrl", valid().groupUrl(null)),
                Arguments.of("groupMembers", valid().groupMembers(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubConcurrencyGroupRunListEntryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
