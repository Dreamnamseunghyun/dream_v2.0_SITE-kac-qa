package enhance.dymos.makpi.maeqbd.dao;

import java.util.List;

import enhance.dymos.makpi.maeqbd.dto.MaEqBdChartDTO;

/**
 * 설비별 BD 현황 지표 DAO
 * @author  kim21017
 * @version $Id: MaEqBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaEqBdChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaEqBdChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqBdChartDTO
     * @return List
     */
    public List findList(MaEqBdChartDTO maEqBdChartDTO);

}