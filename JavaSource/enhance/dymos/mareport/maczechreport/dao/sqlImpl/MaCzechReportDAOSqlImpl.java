package enhance.dymos.mareport.maczechreport.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import enhance.dymos.mareport.maczechreport.dao.MaCzechReportDAO;
import enhance.dymos.mareport.maczechreport.dto.MaCzechReportCommonDTO;

/**
 * 체코 레포트 DAO
 * @author  kim21017
 * @version $Id: MaCzechReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maCzechReportDAOTarget"
 * @spring.txbn id="maCzechReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCzechReportDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaCzechReportDAO
{
	
}