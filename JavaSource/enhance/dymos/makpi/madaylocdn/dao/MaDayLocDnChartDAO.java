package enhance.dymos.makpi.madaylocdn.dao;

import java.util.List;

import enhance.dymos.makpi.madaylocdn.dto.MaDayLocDnChartDTO;

/**
 * 일일보전지표 DAO
 * @author  kim21017
 * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaDayLocDnChartDAO
{
    /**
     * ln grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maDayLocDnChartDTO
     * @return List
     */
    public List findLnList(MaDayLocDnChartDTO maDayLocDnChartDTO);
    
    /**
     * eq grid find
     * @author  kim21017
     * @version $Id: MaDayLocDnChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maDayLocDnChartDTO
     * @return List
     */
    public List findEqList(MaDayLocDnChartDTO maDayLocDnChartDTO);
}