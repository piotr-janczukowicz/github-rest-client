package io.github.piotr_janczukowicz.github.api.organizations;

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
class GitHubCredentialAuthorizationTest {

    private static GitHubCredentialAuthorizationBuilder valid() {
        return GitHubCredentialAuthorizationBuilder.builder(OrganizationsCatalogFixtures.credentialAuthorization());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("login", valid().login(null)),
                Arguments.of("credentialType", valid().credentialType(null)),
                Arguments.of("credentialAuthorizedAt", valid().credentialAuthorizedAt(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCredentialAuthorizationBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void toString_shouldMaskTheValue_whenAuthorizedCredentialTitleIsACredential() {
        final GitHubCredentialAuthorization value = GitHubCredentialAuthorizationBuilder.builder(
                        OrganizationsCatalogFixtures.credentialAuthorization())
                .authorizedCredentialTitle("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("authorizedCredentialTitle=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.authorizedCredentialTitle()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenAuthorizedCredentialNoteIsACredential() {
        final GitHubCredentialAuthorization value = GitHubCredentialAuthorizationBuilder.builder(
                        OrganizationsCatalogFixtures.credentialAuthorization())
                .authorizedCredentialNote("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("authorizedCredentialNote=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.authorizedCredentialNote()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
