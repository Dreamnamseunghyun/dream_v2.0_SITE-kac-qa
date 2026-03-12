package enhance.kac.edu.trplan.job.service;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;

/**
 * 직무교육훈련 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrplanJobDetailService
{    
    public EduTrplanJobDetailDTO findDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user)throws Exception;
    
    public int insertDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
    public int updateDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
    public int compDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
    public int pracReqDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
    
    public int confirmDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
    public int rejectDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user) throws Exception;
}
