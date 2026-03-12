package dream.asset.loc.run.service;

import java.util.List;

import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;

/**
 * 라인가동계획 - 목록 service
 * @author kim21017
 * @version $Id: $
 * @since   1.0
 */
public interface MaLineRunPlanListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: $
     * @param maLineRunPlanCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO);    
   
    /**
     * delete List
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param deleteRows
     * @return
     * @throws Exception
     */
    public int deleteList(String compNo, String[] deleteRows) throws Exception;
}
