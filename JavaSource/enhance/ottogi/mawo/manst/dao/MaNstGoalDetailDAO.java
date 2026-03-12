package enhance.ottogi.mawo.manst.dao;

import common.bean.User;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;

/**
 * 무정지목표율 - 상세
 * 
 * @author kim21017
 * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface MaNstGoalDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     */
    public MaNstGoalDetailDTO findDetail(MaNstGoalCommonDTO maNstGoalCommonDTO, User loginUser);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int insertDetail(MaNstGoalDetailDTO maNstGoalDetailDTO);

    /**
     * detail update
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int updateDetail(MaNstGoalDetailDTO maNstGoalDetailDTO);
    
    public int checkData(MaNstGoalDetailDTO maNstGoalDetailDTO);
    
    /**
     * 공장 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int plantUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO);
    
    /**
     * 과 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int gwUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO);

    /**
     * 라인 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int lineUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO);

    public void copyPopLine(MaNstGoalDetailDTO maNstGoalDetailDTO);
}