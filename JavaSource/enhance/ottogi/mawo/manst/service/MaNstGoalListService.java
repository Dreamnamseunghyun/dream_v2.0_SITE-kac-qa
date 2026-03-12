package enhance.ottogi.mawo.manst.service;

import java.util.List;

import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;

/**
 * 무정지목표율 - 목록 service
 * @author  kim21017
 * @version $Id: MaNstGoalListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaNstGoalListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaNstGoalListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maNstGoalCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findNstGoalList(MaNstGoalCommonDTO maNstGoalCommonDTO);    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaNstGoalListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param maNstGoalCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteNstGoal(String[] deleteRows, MaNstGoalCommonDTO maNstGoalCommonDTO) throws Exception;
}
