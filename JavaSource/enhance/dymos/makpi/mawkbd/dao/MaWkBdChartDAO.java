package enhance.dymos.makpi.mawkbd.dao;

import java.util.List;

import enhance.dymos.makpi.mawkbd.dto.MaWkBdChartDTO;

/**
 * 설비별 BD 현황 지표 DAO
 * @author  kim21017
 * @version $Id: MaWkBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWkBdChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWkBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWkBdChartDTO
     * @return List
     */
    public List findList(MaWkBdChartDTO maWkBdChartDTO);
   


    public List findChartList(MaWkBdChartDTO maWkBdChartDTO);
}