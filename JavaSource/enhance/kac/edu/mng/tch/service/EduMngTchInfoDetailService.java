package enhance.kac.edu.mng.tch.service;

import common.bean.User;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;

/**
 * 교관관리 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngTchInfoDetailService
{    
    public EduMngTchInfoDetailDTO findDetail(EduMngTchInfoCommonDTO eduMngTchInfoCommonDTO, User user)throws Exception;
    public int insertDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser) throws Exception;

}
