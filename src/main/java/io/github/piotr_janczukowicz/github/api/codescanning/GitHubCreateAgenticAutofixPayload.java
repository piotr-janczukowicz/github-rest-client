package io.github.piotr_janczukowicz.github.api.codescanning;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeBetween;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.github.api.Flavors;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Flavors({GitHubFlavor.CLOUD, GitHubFlavor.GHEC})
public record GitHubCreateAgenticAutofixPayload(List<Integer> alertNumbers) {
    public GitHubCreateAgenticAutofixPayload {
        alertNumbers = ListUtils.copyOf(requireSizeBetween(alertNumbers, 1, 25, "alertNumbers"), "alertNumbers");
        for (final Integer item : alertNumbers) {
            requireNonNull(item, "alertNumbers item");
            requireAtLeast(item, 1, "alertNumbers item");
        }
    }
}
