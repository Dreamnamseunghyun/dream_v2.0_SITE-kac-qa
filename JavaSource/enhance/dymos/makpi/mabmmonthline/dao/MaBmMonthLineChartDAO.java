package enhance.dymos.makpi.mabmmonthline.dao;

import java.util.List;

import enhance.dymos.makpi.mabmmonthline.dto.MaBmMonthLineChartDTO;

/**
 * 월간BD DAO
 * @author  kim21017
 * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmMonthLineChartDAO
{
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findPmList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findPmChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    
    /**
     * 월간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDailyChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    /**
     * 연간BD find chartwfww
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findYearChart(MaBmMonthLineChartDTO maBmMonthLineChartDTO);

    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDetailList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
    
    /**
     * 월간BD find grid
     * @author  kim21017
     * @version $Id: MaBmMonthLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmMonthLineChartDTO
     * @return List
     */
    public List findDailyList(MaBmMonthLineChartDTO maBmMonthLineChartDTO);
}