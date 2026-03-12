package enhance.dymos.makpi.mamonmttr.dao;

import java.util.List;

import enhance.dymos.makpi.mamonmttr.dto.MaMonMttrChartDTO;

/**
 * 월간Mttr,Mtbf지표 DAO
 * @author  kim21017
 * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaMonMttrChartDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findList(MaMonMttrChartDTO maMonMttrChartDTO);
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findMttrChart(MaMonMttrChartDTO maMonMttrChartDTO);
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaMonMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maMonMttrChartDTO
     * @return List
     */
    public List findMtbfChart(MaMonMttrChartDTO maMonMttrChartDTO);
    
}