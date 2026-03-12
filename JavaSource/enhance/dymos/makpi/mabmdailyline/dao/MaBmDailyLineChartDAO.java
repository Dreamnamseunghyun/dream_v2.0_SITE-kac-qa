package enhance.dymos.makpi.mabmdailyline.dao;

import java.util.List;

import enhance.dymos.makpi.mabmdailyline.dto.MaBmDailyLineChartDTO;

/**
 * 일별BD지표(라인별) DAO
 * @author  kim21017
 * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaBmDailyLineChartDAO
{
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findLineList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);
    /**
     * type grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTypeList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);
    /**
     * top3 grid find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTopList(MaBmDailyLineChartDTO maBmDailyLineChartDTO);
    /**
     * top3  find
     * @author  kim21017
     * @version $Id: MaBmDailyLineChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maBmDailyLineChartDTO
     * @return List
     */
    public List findTopChart(MaBmDailyLineChartDTO maBmDailyLineChartDTO);

}