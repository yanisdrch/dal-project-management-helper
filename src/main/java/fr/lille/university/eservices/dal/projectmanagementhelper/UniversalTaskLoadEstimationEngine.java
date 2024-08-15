package fr.lille.university.eservices.dal.projectmanagementhelper;

import java.math.BigDecimal;
import java.util.Collection;

public class UniversalTaskLoadEstimationEngine implements TaskLoadEstimationEngine {
    @Override
    public BigDecimal estimate(Collection<String> criteria) {
        return BigDecimal.valueOf(42);
    }
}
