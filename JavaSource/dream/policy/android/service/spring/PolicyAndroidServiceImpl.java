package dream.policy.android.service.spring;

import dream.policy.android.dao.PolicyAndroidDAO;
import dream.policy.android.service.PolicyAndroidService;

/**
 * 안드로이드 정책 Service implements
 * @author kim21017
 * @version $Id: PolicyAndroidServiceImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="policyAndroidServiceTarget"
 * @spring.txbn id="policyAndroidService"
 * @spring.property name="policyAndroidDAO" ref="policyAndroidDAO"
 */
public class PolicyAndroidServiceImpl implements PolicyAndroidService
{
	private PolicyAndroidDAO policyAndroidDAO = null;


	public PolicyAndroidDAO getPolicyAndroidDAO() {
		return policyAndroidDAO;
	}

	public void setPolicyAndroidDAO(PolicyAndroidDAO policyAndroidDAO) {
		this.policyAndroidDAO = policyAndroidDAO;
	}
	
}

