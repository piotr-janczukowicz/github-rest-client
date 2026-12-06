package io.github.piotr_janczukowicz.github.api.credentials;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.IntStream;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubRevokeCredentialsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenCredentialsIsNull() {
        final GitHubRevokeCredentialsPayloadBuilder builder = GitHubRevokeCredentialsPayloadBuilder.builder(
                        CredentialsCatalogFixtures.revokeCredentialsPayload())
                .credentials(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("credentials");
    }

    @Test
    void constructor_shouldRefuse_whenCredentialsHasTooFewItems() {
        final GitHubRevokeCredentialsPayloadBuilder builder = GitHubRevokeCredentialsPayloadBuilder.builder(
                        CredentialsCatalogFixtures.revokeCredentialsPayload())
                .credentials(List.of());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldRefuse_whenCredentialsHasTooManyItems() {
        final GitHubRevokeCredentialsPayloadBuilder builder = GitHubRevokeCredentialsPayloadBuilder.builder(
                        CredentialsCatalogFixtures.revokeCredentialsPayload())
                .credentials(IntStream.rangeClosed(0, 1000)
                        .mapToObj(i -> "item-" + i)
                        .toList());

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldCopyCredentials_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubRevokeCredentialsPayload value = GitHubRevokeCredentialsPayloadBuilder.builder(
                        CredentialsCatalogFixtures.revokeCredentialsPayload())
                .credentials(source)
                .build();

        source.clear();

        assertThat(value.credentials()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toString_shouldMaskTheValue_whenCredentialsIsACredential() {
        final GitHubRevokeCredentialsPayload value = GitHubRevokeCredentialsPayloadBuilder.builder(
                        CredentialsCatalogFixtures.revokeCredentialsPayload())
                .credentials(List.of("s3cr3t-pr0be"))
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("credentials=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.credentials()).isEqualTo(List.of("s3cr3t-pr0be"));
        });
    }
}
