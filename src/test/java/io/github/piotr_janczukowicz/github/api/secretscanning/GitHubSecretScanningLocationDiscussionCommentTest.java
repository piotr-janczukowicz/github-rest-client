package io.github.piotr_janczukowicz.github.api.secretscanning;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubSecretScanningLocationDiscussionCommentTest {

    @Test
    void constructor_shouldRefuseNull_whenDiscussionCommentUrlIsNull() {
        final GitHubSecretScanningLocationDiscussionCommentBuilder builder =
                GitHubSecretScanningLocationDiscussionCommentBuilder.builder(
                                SecretScanningCatalogFixtures.secretScanningLocationDiscussionComment())
                        .discussionCommentUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("discussionCommentUrl");
    }
}
