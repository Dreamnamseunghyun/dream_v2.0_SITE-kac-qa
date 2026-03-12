package dream.work.rpt.ptcost.dao;

import java.util.List;

import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;

/**
 * 설비작업현황 DAO
 * @author  kim21017
 * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkRptPtcostListDAO
{
    /**
     * wo grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findWoList(WorkRptPtcostListDTO workRptPtcostListDTO);
    
    /**
     * pm grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findPmList(WorkRptPtcostListDTO workRptPtcostListDTO);
    
    /**
     * pt grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findPtList(WorkRptPtcostListDTO workRptPtcostListDTO);
    
    /**
     * use pt grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workRptPtcostListDTO
     * @return List
     */
    public List findUsePtList(WorkRptPtcostListDTO workRptPtcostListDTO);

}