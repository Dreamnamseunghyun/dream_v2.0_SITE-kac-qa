package enhance.dymos.mareport.mabzreport.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import enhance.dymos.mareport.mabzreport.dao.MaBzDailyReportDAO;
import enhance.dymos.mareport.mabzreport.dto.MaBzDailyReportCommonDTO;

/**
 * 몬테레이 레포트 DAO
 * @author  kim21017
 * @version $Id: MaBzDailyReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBzDailyReportDAOTarget"
 * @spring.txbn id="maBzDailyReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBzDailyReportDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBzDailyReportDAO
{
	
}