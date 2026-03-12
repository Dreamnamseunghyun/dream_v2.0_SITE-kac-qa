package enhance.kac.edu.trplan.job.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;

/**
 * 직무교육훈련 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface EduTrplanJobListService
{     
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException;     
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user) throws IOException;
}
