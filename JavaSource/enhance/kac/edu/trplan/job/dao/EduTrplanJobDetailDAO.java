package enhance.kac.edu.trplan.job.dao;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobDetailDTO;

/**
 * 직무교육훈련 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface EduTrplanJobDetailDAO
{
    public EduTrplanJobDetailDTO findDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user);

    public int insertDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int updateDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int insertCourseDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int compDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int pracReqDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int insertPracDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    
    public int confirmDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
    public int rejectDetail(EduTrplanJobDetailDTO eduTrplanJobDetailDTO, User user);
}
