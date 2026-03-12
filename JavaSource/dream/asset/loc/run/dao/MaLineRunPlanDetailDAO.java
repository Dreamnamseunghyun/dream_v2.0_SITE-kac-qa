package dream.asset.loc.run.dao;

import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;

/**
 * 라인가동계획 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 */
public interface MaLineRunPlanDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param lnWrkTimeId
     * @return
     */
    public MaLineRunPlanDetailDTO findDetail(String compNo, String lnWrkTimeId);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public int insertDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public int updateDetail(MaLineRunPlanDetailDTO  maLineRunPlanDetailDTO);
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public String validLineRunPlan(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO);
}