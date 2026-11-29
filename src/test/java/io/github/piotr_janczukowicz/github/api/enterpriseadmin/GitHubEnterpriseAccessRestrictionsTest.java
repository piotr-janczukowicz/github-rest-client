package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubEnterpriseAccessRestrictionsTest {

    private static GitHubEnterpriseAccessRestrictionsBuilder valid() {
        return GitHubEnterpriseAccessRestrictionsBuilder.builder(
                EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("message", valid().message(null)),
                Arguments.of("headerName", valid().headerName(null)),
                Arguments.of("headerValue", valid().headerValue(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubEnterpriseAccessRestrictionsBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenHeaderValueIsACredential() {
        final GitHubEnterpriseAccessRestrictions value = GitHubEnterpriseAccessRestrictionsBuilder.builder(
                        EnterpriseAdminCatalogFixtures.enterpriseAccessRestrictions())
                .headerValue("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("headerValue=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.headerValue()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
