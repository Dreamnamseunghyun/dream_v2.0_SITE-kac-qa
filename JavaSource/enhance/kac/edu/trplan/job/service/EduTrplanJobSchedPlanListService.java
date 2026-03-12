package enhance.kac.edu.trplan.job.service;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedPlanListDTO;

/**
 * 직무교육훈련 교과목 목록
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedPlanListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobSchedPlanListService
{     
    public List findList(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser);
    public String findTotalCount(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, EduTrplanJobSchedPlanListDTO eduTrplanJobSchedPlanListDTO, User loginUser);
    public int deleteList(String[] deleteRows, String compNo) throws Exception;
}
