package enhance.dymos.mareport.mabzreport.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import enhance.dymos.mareport.mabzreport.dao.MaBzReportDAO;
import enhance.dymos.mareport.mabzreport.dto.MaBzReportCommonDTO;

/**
 * 몬테레이 레포트 DAO
 * @author  kim21017
 * @version $Id: MaBzReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maBzReportDAOTarget"
 * @spring.txbn id="maBzReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaBzReportDAOOraImpl extends BaseJdbcDaoSupportOra implements MaBzReportDAO
{
	
}