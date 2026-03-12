package enhance.dymos.mareport.maslovakreport.dao;

import enhance.dymos.mareport.maslovakreport.dto.MaSlovakReportCommonDTO;

/**
 * 슬로박 레포트 DAO
 * @author  kim21017
 * @version $Id: MaSlovakReportDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaSlovakReportDAO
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
	public MaSlovakReportCommonDTO findDetail(String loginId);
}