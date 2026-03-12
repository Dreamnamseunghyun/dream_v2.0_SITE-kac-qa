package enhance.dymos.mareport.maslovakreport.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import enhance.dymos.mareport.maslovakreport.dao.MaSlovakReportDAO;
import enhance.dymos.mareport.maslovakreport.dto.MaSlovakReportCommonDTO;

/**
 * 슬로박 레포트 DAO
 * @author  kim21017
 * @version $Id: MaSlovakReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maSlovakReportDAOTarget"
 * @spring.txbn id="maSlovakReportDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaSlovakReportDAOOraImpl extends BaseJdbcDaoSupportOra implements MaSlovakReportDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaSlovakReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param loginId
     * @return MaSlovakReportCommonDTO
     */
	public MaSlovakReportCommonDTO findDetail(String loginId)
    {
		return null;
    }
	
}