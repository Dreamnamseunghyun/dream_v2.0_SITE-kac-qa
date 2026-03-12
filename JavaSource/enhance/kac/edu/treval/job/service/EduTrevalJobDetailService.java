package enhance.kac.edu.treval.job.service;

import common.bean.User;
import enhance.kac.edu.treval.job.dto.EduTrevalJobCommonDTO;
import enhance.kac.edu.treval.job.dto.EduTrevalJobDetailDTO;

/**
 * 직무교육훈련실기 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrevalJobDetailService
{    
    public EduTrevalJobDetailDTO findDetail(EduTrevalJobCommonDTO eduTrevalJobCommonDTO, User user)throws Exception;
    
    public int insertDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int reExamDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
    public int certConfirmDetail(EduTrevalJobDetailDTO eduTrevalJobDetailDTO, User loginUser) throws Exception;
}
