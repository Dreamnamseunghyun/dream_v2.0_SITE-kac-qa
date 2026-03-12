package enhance.kac.edu.treval.job.service;

import common.bean.User;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobPracDetailDTO;

/**
 * 직무교육훈련실기 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrevalJobPracDetailService
{    
    public EduTrevalJobPracDetailDTO findDetail(EduTrevalJobPracCommonDTO eduTrevalJobPracCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduTrevalJobPracDetailDTO eduTrevalJobPracDetailDTO, User loginUser) throws Exception;
}
