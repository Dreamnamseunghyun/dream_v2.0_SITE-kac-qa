package enhance.kac.edu.mng.tch.service;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;

/**
 * 교관관리 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngTchDetailService
{    
    public EduMngTchDetailDTO findDetail(EduMngTchCommonDTO eduMngTchCommonDTO, User user) throws Exception;
    public int insertDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User loginUser);
    public int updateDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User user);
}
