package io.github.piotr_janczukowicz.github.api.scim;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubScimUserListMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReadZero_whenTotalResultsIsMissing() {
        final GitHubScimUserList decoded = decode("scim-list-without-total-results.json", GitHubScimUserList.class);

        assertThat(decoded.totalResults()).isZero();
    }
}
