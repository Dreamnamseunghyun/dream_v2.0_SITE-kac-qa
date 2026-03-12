package enhance.ottogi.mawo.manst.service;

import common.bean.User;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;

/**
 * 무정지목표율 - 상세 service
 * 
 * @author kim21017
 * @version $Id: MaNstGoalDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface MaNstGoalDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaNstGoalDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     * @throws Exception
     */
    public MaNstGoalDetailDTO findDetail(MaNstGoalCommonDTO maNstGoalCommonDTO, User loginUser)throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaNstGoalDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(MaNstGoalDetailDTO maNstGoalDetailDTO) throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaNstGoalDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaNstGoalDetailDTO maNstGoalDetailDTO) throws Exception;
}
