package io.github.piotr_janczukowicz.github.api.common;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubDiffEntryTest {

    private static GitHubDiffEntryBuilder valid() {
        return GitHubDiffEntryBuilder.builder(CommonCatalogFixtures.diffEntry());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("filename", valid().filename(null)),
                Arguments.of("status", valid().status(null)),
                Arguments.of("blobUrl", valid().blobUrl(null)),
                Arguments.of("rawUrl", valid().rawUrl(null)),
                Arguments.of("contentsUrl", valid().contentsUrl(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubDiffEntryBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
