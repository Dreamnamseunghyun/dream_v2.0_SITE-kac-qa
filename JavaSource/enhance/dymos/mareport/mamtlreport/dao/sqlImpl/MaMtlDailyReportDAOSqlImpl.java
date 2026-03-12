package enhance.dymos.mareport.mamtlreport.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import enhance.dymos.mareport.mamtlreport.dao.MaMtlDailyReportDAO;
import enhance.dymos.mareport.mamtlreport.dto.MaMtlDailyReportCommonDTO;

/**
 * 몬테레이 레포트 DAO
 * @author  kim21017
 * @version $Id: MaMtlDailyReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMtlDailyReportDAOTarget"
 * @spring.txbn id="maMtlDailyReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMtlDailyReportDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaMtlDailyReportDAO
{
	
}