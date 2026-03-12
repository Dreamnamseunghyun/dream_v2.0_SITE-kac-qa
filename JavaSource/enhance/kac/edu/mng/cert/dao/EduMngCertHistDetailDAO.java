package enhance.kac.edu.mng.cert.dao;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistDetailDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertHistListDTO;

/**
 * 자격증관리 이력 상세 dao
 * @author  kim21017
 * @version $Id: EduMngCertHistDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduMngCertHistDetailDAO
{
    public EduMngCertHistDetailDTO findDetail(EduMngCertHistListDTO eduMngCertHistListDTO, User user);

    public int update(EduMngCertHistDetailDTO eduMngCertHistDetailDTO, User user) throws Exception;
}