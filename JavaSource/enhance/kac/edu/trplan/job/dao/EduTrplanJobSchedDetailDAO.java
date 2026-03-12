package enhance.kac.edu.trplan.job.dao;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobSchedDetailDAO
{
    public EduTrplanJobSchedDetailDTO findDetail(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User user);

    public int updateDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user);
    public int insertDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user);
    public int completeDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user);
    public int checkSpecialDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, User user);
}