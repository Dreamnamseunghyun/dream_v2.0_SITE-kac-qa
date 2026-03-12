package enhance.kac.edu.hist.dao;

import common.bean.User;

import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 업무이력 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrworkDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduUsrworkId
     * @param user
     * @return
     */
    public EduHistUsrworkDetailDTO findDetail(String eduUsrworkId, User user);

    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int updateDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int insertDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO);
    public int insertUsrplan(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO);
    public int insertUsrcert(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO);
}