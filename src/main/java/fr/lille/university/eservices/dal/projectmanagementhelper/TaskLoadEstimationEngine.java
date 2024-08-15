package fr.lille.university.eservices.dal.projectmanagementhelper;

import java.math.BigDecimal;
import java.util.Collection;

public interface TaskLoadEstimationEngine {

    BigDecimal estimate(Collection<String> criteria);
}
