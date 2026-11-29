package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubManageSetMaintenancePayloadTest {

    @Test
    void constructor_shouldCopyIpExceptionList_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubManageSetMaintenancePayload value = GitHubManageSetMaintenancePayloadBuilder.builder(
                        EnterpriseAdminCatalogFixtures.manageSetMaintenancePayload())
                .ipExceptionList(source)
                .build();

        source.clear();

        assertThat(value.ipExceptionList()).isEqualTo(List.of("item-0"));
    }
}
