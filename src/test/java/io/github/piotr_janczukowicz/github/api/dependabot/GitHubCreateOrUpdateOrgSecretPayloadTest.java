package io.github.piotr_janczukowicz.github.api.dependabot;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateOrUpdateOrgSecretPayloadTest {

    @Test
    void constructor_shouldRefuse_whenEncryptedValueDoesNotMatchThePattern() {
        final GitHubCreateOrUpdateOrgSecretPayloadBuilder builder = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        DependabotCatalogFixtures.createOrUpdateOrgSecretPayload())
                .encryptedValue("x");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("encryptedValue");
    }

    @Test
    void constructor_shouldRefuseNull_whenVisibilityIsNull() {
        final GitHubCreateOrUpdateOrgSecretPayloadBuilder builder = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        DependabotCatalogFixtures.createOrUpdateOrgSecretPayload())
                .visibility(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("visibility");
    }

    @Test
    void constructor_shouldCopySelectedRepositoryIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitHubCreateOrUpdateOrgSecretPayload value = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        DependabotCatalogFixtures.createOrUpdateOrgSecretPayload())
                .selectedRepositoryIds(source)
                .build();

        source.clear();

        assertThat(value.selectedRepositoryIds()).isEqualTo(List.of(1L));
    }

    @Test
    void toString_shouldMaskTheValue_whenEncryptedValueIsACredential() {
        final GitHubCreateOrUpdateOrgSecretPayload value = GitHubCreateOrUpdateOrgSecretPayloadBuilder.builder(
                        DependabotCatalogFixtures.createOrUpdateOrgSecretPayload())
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
