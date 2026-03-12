package enhance.kac.edu.mng.cert.service;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;

/**
 * 자격증관리 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngCertDetailService
{    
    public EduMngCertDetailDTO findDetail(EduMngCertCommonDTO eduMngCertCommonDTO, User user)throws Exception;
    
    public int insertDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
    public int updateDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
    public int issueInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
    public int stopInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
    public int cancelInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
    public int expiryInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user)throws Exception;
}
