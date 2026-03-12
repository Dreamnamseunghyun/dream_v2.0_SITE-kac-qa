package enhance.kac.edu.mng.stopcert.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.stopcert.dto.EduMngStopCertCommonDTO;

/**
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface EduMngStopCertListService
{     
    public List findList(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException;     
    public String findTotalCount(EduMngStopCertCommonDTO eduMngStopCertCommonDTO, User user) throws IOException;
}
