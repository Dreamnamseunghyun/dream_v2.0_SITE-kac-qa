package enhance.kac.edu.hist.dao;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;

/**
 * 교육훈련기록 교육 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrplanDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduHistUsrplanDetailDTO findDetail(String eduUsrplanId, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrplanDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int updateDetail(EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO, EduHistCommonDTO eduHistCommonDTO);
}