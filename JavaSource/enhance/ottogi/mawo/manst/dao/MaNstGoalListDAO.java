package enhance.ottogi.mawo.manst.dao;

import java.util.List;

import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;

/**
 * 무정지목표율 - 목록 
 * @author  kim21017
 * @version $Id: MaNstGoalListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaNstGoalListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaNstGoalListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalCommonDTO
     * @return List
     */
    public List findNstGoalList(MaNstGoalCommonDTO maNstGoalCommonDTO);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaNstGoalListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maNstGoalCommonDTO
     * @return
     */
    public int deleteNstGoal(String id, MaNstGoalCommonDTO maNstGoalCommonDTO);
}