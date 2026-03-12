package enhance.dymos.makpi.mayearmttr.dao;

import java.util.List;

import enhance.dymos.makpi.mayearmttr.dto.MaYearMttrChartDTO;

/**
 * 연간Mttr,Mtbf지표 DAO
 * @author  kim21017
 * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaYearMttrChartDAO
{
    /**
     * line grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findLineList(MaYearMttrChartDTO maYearMttrChartDTO);
    /**
     * mttr grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMttrList(MaYearMttrChartDTO maYearMttrChartDTO);
    /**
     * mtbf grid find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMtbfList(MaYearMttrChartDTO maYearMttrChartDTO);
    /**
     * mttr  find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMttrChart(MaYearMttrChartDTO maYearMttrChartDTO);
    /**
     * mtbf find
     * @author  kim21017
     * @version $Id: MaYearMttrChartDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maYearMttrChartDTO
     * @return List
     */
    public List findMtbfChart(MaYearMttrChartDTO maYearMttrChartDTO);
    
}