package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitHubAmazonS3AccessKeysConfigAuthenticationTypeTest
        extends AbstractClosedStringEnumTest<GitHubAmazonS3AccessKeysConfigAuthenticationType> {

    GitHubAmazonS3AccessKeysConfigAuthenticationTypeTest() {
        super(
                GitHubAmazonS3AccessKeysConfigAuthenticationType.class,
                GitHubAmazonS3AccessKeysConfigAuthenticationType::of,
                GitHubAmazonS3AccessKeysConfigAuthenticationType::value,
                "unknown-value");
    }
}
