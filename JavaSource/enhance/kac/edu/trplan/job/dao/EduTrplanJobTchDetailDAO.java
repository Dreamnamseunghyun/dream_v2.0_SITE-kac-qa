package enhance.kac.edu.trplan.job.dao;

import common.bean.User;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobTchListDTO;

/**
 * 직무교육훈련 교관 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobTchDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 */
public interface EduTrplanJobTchDetailDAO
{
    public EduTrplanJobTchDetailDTO findDetail(EduTrplanJobTchListDTO eduTrplanJobTchListDTO, User user);

    public int updateDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user);
    public int insertDetail(EduTrplanJobTchDetailDTO eduTrplanJobTchDetailDTO, User user);
}
