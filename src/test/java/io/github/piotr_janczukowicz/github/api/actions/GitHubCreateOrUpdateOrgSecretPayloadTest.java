package io.github.piotr_janczukowicz.github.api.actions;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

@UnitTest
class GitHubCreateOrUpdateOrgSecretPayloadTest {

    private static GitHubCreateOrUpdateOrgSecretPayloadBuilder valid() {
        return GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                ActionsCatalogFixtures.createOrUpdateOrgSecretPayload());
    }

    private static Stream<Arguments> requiredComponents() {
        return Stream.of(
                Arguments.of("encryptedValue", valid().encryptedValue(null)),
                Arguments.of("keyId", valid().keyId(null)),
                Arguments.of("visibility", valid().visibility(null)));
    }

    @MethodSource("requiredComponents")
    @ParameterizedTest(name = "{0}")
    void constructor_shouldRefuseNull_whenARequiredComponentIsNull(
            final String component, final GitHubCreateOrUpdateOrgSecretPayloadBuilder builder) {
        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining(component);
    }

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrUpdateOrgSecretPayloadBuilder builder = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        ActionsCatalogFixtures.createOrUpdateOrgSecretPayload())
                .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateOrUpdateOrgSecretPayload value = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        ActionsCatalogFixtures.createOrUpdateOrgSecretPayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrUpdateOrgSecretPayload value = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        ActionsCatalogFixtures.createOrUpdateOrgSecretPayload())
                .encryptedValue("s3cr3tPr0be=")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("encryptedValue=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3tPr0be=");
            softly.assertThat(value.encryptedValue()).isEqualTo("s3cr3tPr0be=");
        });
    }
}
