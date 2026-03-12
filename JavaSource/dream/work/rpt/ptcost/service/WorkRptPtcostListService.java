package dream.work.rpt.ptcost.service;

import java.util.List;

import dream.work.rpt.ptcost.dto.WorkRptPtcostListDTO;

/**
 * 설비작업현황 service
 * @author  kim21017
 * @version $Id: WorkRptPtcostListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkRptPtcostListService
{     
    /**
     *  wo grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workRptPtcostListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findWoList(WorkRptPtcostListDTO workRptPtcostListDTO);    
    
    /**
     *  pm grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workRptPtcostListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPmList(WorkRptPtcostListDTO workRptPtcostListDTO);    
    /**
     *  pt grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workRptPtcostListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findPtList(WorkRptPtcostListDTO workRptPtcostListDTO);    
    /**
     *  usept grid find
     * @author  kim21017
     * @version $Id: WorkRptPtcostListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workRptPtcostListDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findUsePtList(WorkRptPtcostListDTO workRptPtcostListDTO);    
}
