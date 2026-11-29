package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.json.JsonDecodeException;
import io.github.piotr_janczukowicz.test.GitHubMappingTest;
import org.junit.jupiter.api.Test;

class GitHubScimUserListMappingTest extends GitHubMappingTest {

    @Test
    void decode_shouldFail_whenTotalResultsIsMissing() {
        final Throwable thrown =
                catchThrowable(() -> decode("scim-list-without-total-results.json", GitHubScimUserList.class));

        assertThat(thrown).isInstanceOf(JsonDecodeException.class).hasStackTraceContaining("totalResults");
    }
}
