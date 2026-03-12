package enhance.kac.edu.hist.service;

import common.bean.User;

import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 업무이력 상세
 * @author  kim21017
 * @version $Id: EduHistUsrworkDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrworkDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduUsrworkId
     * @param user
     * @return
     * @throws Exception
     */
    public EduHistUsrworkDetailDTO findDetail(String eduUsrworkId, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception;
}
