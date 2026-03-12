package enhance.dymos.mareport.magareport.dao;

import enhance.dymos.mareport.magareport.dto.MaGaDailyReportCommonDTO;

/**
 * ga 레포트 DAO
 * @author  kim21017
 * @version $Id: MaGaDailyReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaGaDailyReportDAO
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
	public MaGaDailyReportCommonDTO findDetail(String loginId);
}