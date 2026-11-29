package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasisTest
        extends AbstractOpenStringEnumTest<GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis> {

    GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasisTest() {
        super(
                GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis.class,
                GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis::of,
                GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis::value,
                "unknown-value",
                GitHubEnterpriseTokenInventoryItemPastExpirationPolicyBasis.UNRECOGNIZED);
    }
}
