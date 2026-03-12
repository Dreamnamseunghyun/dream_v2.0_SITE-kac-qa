package dream.policy.android.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import dream.policy.android.dao.PolicyAndroidDAO;

/**
 * 안드로이드 정책  DAO implements
 * @author kim21017
 * @version $Id: PolicyAndroidDAOSqlImpl.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="policyAndroidDAOTarget"
 * @spring.txbn id="policyAndroidDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PolicyAndroidDAOSqlImpl extends BaseJdbcDaoSupportSql implements PolicyAndroidDAO
{
}