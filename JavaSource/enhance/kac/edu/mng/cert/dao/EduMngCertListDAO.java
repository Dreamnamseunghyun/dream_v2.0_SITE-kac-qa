package enhance.kac.edu.mng.cert.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduMngCertListDAO
{
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;
    public int deleteList(String id, User loginUser);
}