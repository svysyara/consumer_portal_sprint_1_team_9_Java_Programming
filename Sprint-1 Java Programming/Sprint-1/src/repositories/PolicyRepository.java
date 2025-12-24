package repositories;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PolicyRepository {

	private final List<String> policyType = Arrays.asList("GeneralInsurance", "HealthInsurance", "MotorInsurance");

	private final List<String> policyTitle = Arrays.asList("BimaGold", "Janand", "Vridhdhi", "ChildCareer", "Floater",
			"Conventional");

	private final List<BigDecimal> sumAssured = new ArrayList<>();
	private final List<BigDecimal> premium = new ArrayList<>();
	private final List<Integer> term = new ArrayList<>();

	public PolicyRepository() {
    	
        sumAssured.add(new BigDecimal("500000"));
        sumAssured.add(new BigDecimal("300000"));
        sumAssured.add(new BigDecimal("800000"));
        sumAssured.add(new BigDecimal("700000"));
        sumAssured.add(new BigDecimal("600000"));
        sumAssured.add(new BigDecimal("1000000"));

        premium.add(new BigDecimal("12000"));
        premium.add(new BigDecimal("8000"));
        premium.add(new BigDecimal("15000"));
        premium.add(new BigDecimal("13000"));
        premium.add(new BigDecimal("11000"));
        premium.add(new BigDecimal("20000"));

        term.add(10);
        term.add(8);
        term.add(15);
        term.add(12);
        term.add(10);
        term.add(20);
    }

	public List<String> getPolicyType() {
		return new ArrayList<>(policyType);
	}

	public List<String> getPolicyTitle() {
		return new ArrayList<>(policyTitle);
	}

	public List<BigDecimal> getSumAssured() {
		return new ArrayList<>(sumAssured);
	}

	public List<BigDecimal> getPremium() {
		return new ArrayList<>(premium);
	}

	public List<Integer> getTerm() {
		return new ArrayList<>(term);
	}

}