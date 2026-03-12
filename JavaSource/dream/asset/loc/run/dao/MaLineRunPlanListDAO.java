package dream.asset.loc.run.dao;

import java.util.List;

import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;

/**
 * 라인가동계획 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaLineRunPlanListDAO
{
    /**
     * grid find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanCommonDTO
     * @return List
     */
    public List findList(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO);


    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param id
     * @return
     */
    public int deleteList(String compNo, String id);
}