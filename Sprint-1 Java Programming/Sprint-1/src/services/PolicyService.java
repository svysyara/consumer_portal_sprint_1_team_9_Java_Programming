package services;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import repositories.PolicyRepository;

public class PolicyService {
	private static final PolicyRepository repository = new PolicyRepository();

	public static List<String> getPolicyListingForAdmin() {
		List<String> policyTitle = repository.getPolicyTitle();
		List<String> policyType = repository.getPolicyType();
		List<BigDecimal> sumAssured = repository.getSumAssured();
		List<BigDecimal> premium = repository.getPremium();
		List<Integer> term = repository.getTerm();

		List<String> listing = new ArrayList<>();
		for (int i = 0; i < policyTitle.size(); i++) {

			String type = policyType.get(i % policyType.size());
			listing.add(
					String.format("Policy Type: %s | Policy Title: %s | Sum Assured: %s | Premium: %s | Term: %d years",
							type, policyTitle.get(i), sumAssured.get(i).toPlainString(), premium.get(i).toPlainString(),
							term.get(i)));
		}

		return listing;
	}
}