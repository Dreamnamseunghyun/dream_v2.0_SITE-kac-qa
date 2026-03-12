package enhance.kac.edu.hist.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrplanListDTO;

/**
 * 교육훈련기록 교육 목록
 * @author  kim21017
 * @version $Id: EduHistUsrplanListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrplanListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: EduHistUsrplanListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrplanListDTO eduHistUsrplanListDTO, User loginUser);
}
