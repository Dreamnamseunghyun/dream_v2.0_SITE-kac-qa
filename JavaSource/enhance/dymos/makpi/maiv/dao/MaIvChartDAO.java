package enhance.dymos.makpi.maiv.dao;

import java.util.List;

import enhance.dymos.makpi.maiv.dto.MaIvChartDTO;

/**
 * 투자지표 DAO
 * @author  kim21017
 * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaIvChartDAO 
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findList(MaIvChartDTO maIvChartDTO);
    
    /**
     * detail grid find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findDetailList(MaIvChartDTO maIvChartDTO);
    
    /**
     * chart find
     * @author  kim21017
     * @version $Id: MaIvChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maIvChartDTO
     * @return List
     */
    public List findChart(MaIvChartDTO maIvChartDTO);

}