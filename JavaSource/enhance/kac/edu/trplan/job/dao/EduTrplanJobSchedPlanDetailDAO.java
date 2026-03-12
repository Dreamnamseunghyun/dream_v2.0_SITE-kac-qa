package enhance.kac.edu.trplan.job.dao;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobSchedPlanDetailDAO
{
    public EduTrplanJobSchedPlanDetailDTO findDetail(EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User user);

    public int updateDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user);
    public int insertDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user);
}
