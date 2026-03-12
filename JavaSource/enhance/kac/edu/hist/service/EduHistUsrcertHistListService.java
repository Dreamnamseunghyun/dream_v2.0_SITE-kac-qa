package enhance.kac.edu.hist.service;

import java.util.List;

import common.bean.User;

import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 자격 발급이력 목록
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertHistListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param eduHistUsrcertHistListDTO
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO, User user);
}
