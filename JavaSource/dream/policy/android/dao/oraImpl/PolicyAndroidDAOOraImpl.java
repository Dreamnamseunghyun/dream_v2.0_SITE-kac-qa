package dream.policy.android.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import dream.policy.android.dao.PolicyAndroidDAO;

/**
 * 안드로이드 정책 DAO implements
 * @author kim21017
 * @version $Id: PolicyAndroidDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="policyAndroidDAOTarget"
 * @spring.txbn id="policyAndroidDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PolicyAndroidDAOOraImpl extends BaseJdbcDaoSupportOra implements PolicyAndroidDAO
{
}