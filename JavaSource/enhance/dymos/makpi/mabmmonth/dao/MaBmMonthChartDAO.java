package enhance.dymos.makpi.mabmmonth.dao;

import java.util.List;

import enhance.dymos.makpi.mabmmonth.dto.MaBmMonthChartDTO;

/**
 * 월간BD DAO
 * @author  kim21017
 * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmMonthChartDAO
{
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findPmList(MaBmMonthChartDTO maBmMonthChartDTO);
    
    /**
     * 월간BD find chart
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findPmChart(MaBmMonthChartDTO maBmMonthChartDTO);

    
    /**
     * 연간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthChartDTO
     * @return List
     */
    public List findYearChart(MaBmMonthChartDTO maBmMonthChartDTO);

    
}