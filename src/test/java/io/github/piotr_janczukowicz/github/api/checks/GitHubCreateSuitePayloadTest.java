package io.github.piotr_janczukowicz.github.api.checks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateSuitePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenHeadShaIsNull() {
        final GitHubCreateSuitePayloadBuilder builder = GitHubCreateSuitePayloadBuilder.builder(
                        ChecksCatalogFixtures.createSuitePayload())
                .headSha(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("headSha");
    }
}
