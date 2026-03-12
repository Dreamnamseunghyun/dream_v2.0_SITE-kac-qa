package enhance.kac.edu.trplan.job.service;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관 상세
 * @author  kim21017
 * @version $Id: EduTrplanJobTchDetailService.java,v 1.0 2015/12/04 09:08:29 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobTchDetailService
{    
    public EduTrplanJobTchDetailDTO findDetail(EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User user)throws Exception;
    public int updateDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user) throws Exception;
    public int insertDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user) throws Exception;
}
