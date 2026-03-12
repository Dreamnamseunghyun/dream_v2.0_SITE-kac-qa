package dream.asset.loc.run.service;

import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;

/**
 * 라인가동계획 - 상세 service
 * 
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 */
public interface MaLineRunPlanDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param lnWrkTimeId
     * @return
     * @throws Exception
     */
    public MaLineRunPlanDetailDTO findDetail(String compNo, String lnWrkTimeId)throws Exception;
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception;
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception;
    
    /**
     * valid 
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     * @throws Exception
     */
    public String validLineRunPlan(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO) throws Exception;
}
