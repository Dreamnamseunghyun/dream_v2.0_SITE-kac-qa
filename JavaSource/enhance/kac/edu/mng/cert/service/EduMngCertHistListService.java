package enhance.kac.edu.mng.cert.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;

/**
 * 자격증관리 이력 목록
 * @author  kim21017
 * @version $Id: EduMngCertHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduMngCertHistListService
{     
    public List findList(EduMngCertCommonDTO eduMngCertCommonDTO, User loginUser);
    public String findTotalCount(EduMngCertCommonDTO eduMngCertCommonDTO, User user) throws IOException;
    
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
}
