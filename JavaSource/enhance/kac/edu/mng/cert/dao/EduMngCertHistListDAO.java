package enhance.kac.edu.mng.cert.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 이력  dao
 * @author  kim21017
 * @version $Id: EduMngCertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface EduMngCertHistListDAO
{
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User loginUser);
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;
    public int deleteList(String eduUsrCertHistId, User loginUser);
}