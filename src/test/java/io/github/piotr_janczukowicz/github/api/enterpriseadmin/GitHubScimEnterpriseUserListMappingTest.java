package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubScimEnterpriseUserListMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReadZero_whenTotalResultsIsMissing() {
        final GitHubScimEnterpriseUserList decoded =
                decode("scim-enterprise-list-without-total-results.json", GitHubScimEnterpriseUserList.class);

        assertThat(decoded.totalResults()).isZero();
    }
}
