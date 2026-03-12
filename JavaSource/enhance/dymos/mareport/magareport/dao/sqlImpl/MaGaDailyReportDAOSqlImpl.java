package enhance.dymos.mareport.magareport.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import enhance.dymos.mareport.magareport.dao.MaGaDailyReportDAO;
import enhance.dymos.mareport.magareport.dto.MaGaDailyReportCommonDTO;

/**
 * ga 레포트 DAO
 * @author  kim21017
 * @version $Id: MaGaDailyReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maGaDailyReportDAOTarget"
 * @spring.txbn id="maGaDailyReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaGaDailyReportDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaGaDailyReportDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaGaDailyReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return MaGaDailyReportCommonDTO
     */
	public MaGaDailyReportCommonDTO findDetail(String loginId)
    {
		return null;
    }
	
}