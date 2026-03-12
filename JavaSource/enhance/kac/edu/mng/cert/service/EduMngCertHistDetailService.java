package enhance.kac.edu.mng.cert.service;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력 상세
 * @author  kim21017
 * @version $Id: EduMngCertHistDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduMngCertHistDetailService
{    
    public EduMngCertHistDetailDTO findDetail(EduMngCertHistListDTO eduMngCertHistListDTO, User user)throws Exception;
    
    public int update(EduMngCertHistDetailDTO eduMngCertHistDetailDTO, User user) throws Exception;
}
