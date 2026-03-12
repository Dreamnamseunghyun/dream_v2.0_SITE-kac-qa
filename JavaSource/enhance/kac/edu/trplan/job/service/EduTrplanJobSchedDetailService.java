package enhance.kac.edu.trplan.job.service;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 상세
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobSchedDetailService
{    
    public EduTrplanJobSchedDetailDTO findDetail(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User user)throws Exception;
    public int updateDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception;
    public int insertDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception;
    public int completeDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO, EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user) throws Exception;
}
