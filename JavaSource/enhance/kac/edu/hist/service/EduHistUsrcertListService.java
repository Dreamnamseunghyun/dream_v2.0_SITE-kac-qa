package enhance.kac.edu.hist.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격 목록
 * @author  kim21017
 * @version $Id: EduHistUsrcertListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertListDTO eduHistUsrcertListDTO, User loginUser);

}
