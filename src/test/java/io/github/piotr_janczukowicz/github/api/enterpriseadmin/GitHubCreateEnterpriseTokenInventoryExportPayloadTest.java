package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubCreateEnterpriseTokenInventoryExportPayloadTest {

    @Test
    void constructor_shouldCopyTokenTypes_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitHubCreateEnterpriseTokenInventoryExportPayload value =
                GitHubCreateEnterpriseTokenInventoryExportPayloadBuilder.builder(
                                EnterpriseAdminCatalogFixtures.createEnterpriseTokenInventoryExportPayload())
                        .tokenTypes(source)
                        .build();

        source.clear();

        assertThat(value.tokenTypes()).isEqualTo(List.of("item-0"));
    }
}
