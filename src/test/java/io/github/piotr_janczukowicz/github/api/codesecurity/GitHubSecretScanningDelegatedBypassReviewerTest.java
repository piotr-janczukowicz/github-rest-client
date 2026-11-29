package io.github.piotr_janczukowicz.github.api.codesecurity;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningDelegatedBypassReviewerTest {

    @Test
    void constructor_shouldRefuseNull_whenReviewerTypeIsNull() {
        final GitHubSecretScanningDelegatedBypassReviewerBuilder builder =
                GitHubSecretScanningDelegatedBypassReviewerBuilder.builder(
                                CodeSecurityCatalogFixtures.secretScanningDelegatedBypassReviewer())
                        .reviewerType(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("reviewerType");
    }
}
