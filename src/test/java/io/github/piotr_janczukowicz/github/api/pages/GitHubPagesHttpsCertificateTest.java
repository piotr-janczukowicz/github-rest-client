package io.github.piotr_janczukowicz.github.api.pages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubPagesHttpsCertificateTest {

    private static GitHubPagesHttpsCertificateBuilder valid() {
        return GitHubPagesHttpsCertificateBuilder.builder(PagesCatalogFixtures.pagesHttpsCertificate());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("state", valid().state(null)),
                Arguments.of("description", valid().description(null)),
                Arguments.of("domains", valid().domains(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubPagesHttpsCertificateBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }
}
