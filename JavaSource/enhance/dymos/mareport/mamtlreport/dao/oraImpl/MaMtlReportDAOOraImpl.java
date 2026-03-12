package enhance.dymos.mareport.mamtlreport.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import enhance.dymos.mareport.mamtlreport.dao.MaMtlReportDAO;
import enhance.dymos.mareport.mamtlreport.dto.MaMtlReportCommonDTO;

/**
 * 몬테레이 레포트 DAO
 * @author  kim21017
 * @version $Id: MaMtlReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maMtlReportDAOTarget"
 * @spring.txbn id="maMtlReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaMtlReportDAOOraImpl extends BaseJdbcDaoSupportOra implements MaMtlReportDAO
{
	
}