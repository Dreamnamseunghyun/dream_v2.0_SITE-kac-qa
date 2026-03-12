package enhance.kac.edu.trplan.job.service;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 상세
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobSchedPlanDetailService
{    
    public EduTrplanJobSchedPlanDetailDTO findDetail(EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User user);

    public int updateDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user);
    public int insertDetail(EduTrplanJobSchedPlanDetailDTO eduTrplanJobSchedPlanDetailDTO, User user);
}
