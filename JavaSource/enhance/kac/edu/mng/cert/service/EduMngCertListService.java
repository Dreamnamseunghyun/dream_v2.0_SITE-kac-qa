package enhance.kac.edu.mng.cert.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface EduMngCertListService
{     
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;     
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
}
