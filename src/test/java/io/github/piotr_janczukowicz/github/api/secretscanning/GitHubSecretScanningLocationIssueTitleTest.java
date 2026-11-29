package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationIssueTitleTest {

    @Test
    void constructor_shouldRefuseNull_whenIssueTitleUrlIsNull() {
        final GitHubSecretScanningLocationIssueTitleBuilder builder =
                GitHubSecretScanningLocationIssueTitleBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationIssueTitle())
                        .issueTitleUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("issueTitleUrl");
    }
}
