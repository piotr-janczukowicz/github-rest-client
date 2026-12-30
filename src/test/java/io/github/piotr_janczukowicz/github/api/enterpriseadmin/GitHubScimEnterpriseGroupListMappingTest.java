package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitHubScimEnterpriseGroupListMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldReadZero_whenTotalResultsIsMissing() {
        final GitHubScimEnterpriseGroupList decoded =
                decode("scim-enterprise-list-without-total-results.json", GitHubScimEnterpriseGroupList.class);

        assertThat(decoded.totalResults()).isZero();
    }
}
