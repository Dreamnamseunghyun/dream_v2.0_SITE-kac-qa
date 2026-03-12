package enhance.kac.edu.hist.service;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanDetailDTO;

/**
 * 교육훈련기록 교육 상세
 * @author  kim21017
 * @version $Id: EduHistUsrplanDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrplanDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmPartId
     * @param compNo
     * @return
     * @throws Exception
     */
    public EduHistUsrplanDetailDTO findDetail(String eduUsrplanId, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrplanDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrplanDetailDTO
     * @param eduHistCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduHistUsrplanDetailDTO eduHistUsrplanDetailDTO, EduHistCommonDTO eduHistCommonDTO) throws Exception;
}
