package enhance.dymos.makpi.mabmyear.dao;

import java.util.List;

import enhance.dymos.makpi.mabmyear.dto.MaBmYearChartDTO;

/**
 * 예방점검경향분석 DAO
 * @author  kim21017
 * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmYearChartDAO
{
    /**
     * B/D Time find grid
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findPmList(MaBmYearChartDTO maBmYearChartDTO);
    
    
    /**
     * B/D Rate find grid
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findRateList(MaBmYearChartDTO maBmYearChartDTO);
    /**
     * 예방점검경향분석 find chartwfww
     * @author  kim21017
     * @version $Id: MaBmYearChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmYearChartDTO
     * @return List
     */
    public List findPmChart(MaBmYearChartDTO maBmYearChartDTO);

    
}