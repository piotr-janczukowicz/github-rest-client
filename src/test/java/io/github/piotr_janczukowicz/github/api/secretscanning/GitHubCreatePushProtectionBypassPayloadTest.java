package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreatePushProtectionBypassPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenReasonIsNull() {
        final GitHubCreatePushProtectionBypassPayloadBuilder builder =
                GitHubCreatePushProtectionBypassPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.createPushProtectionBypassPayload())
                        .reason(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reason");
    }

    @Test
    void constructor_shouldRefuseNull_whenPlaceholderIdIsNull() {
        final GitHubCreatePushProtectionBypassPayloadBuilder builder =
                GitHubCreatePushProtectionBypassPayloadBuilder.builder(
                                SecretScanningCatalogFixtures.createPushProtectionBypassPayload())
                        .placeholderId(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("placeholderId");
    }
}
