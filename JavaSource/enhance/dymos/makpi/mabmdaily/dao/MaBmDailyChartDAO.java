package enhance.dymos.makpi.mabmdaily.dao;

import java.util.List;

import enhance.dymos.makpi.mabmdaily.dto.MaBmDailyChartDTO;

/**
 * 일별 BD 지표 DAO
 * @author  kim21017
 * @version $Id: MaBmDailyChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmDailyChartDAO
{
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyChartDTO
     * @return List
     */
    public List findTypeList(MaBmDailyChartDTO maBmDailyChartDTO);
}