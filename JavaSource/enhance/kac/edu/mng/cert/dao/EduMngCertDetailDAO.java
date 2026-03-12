package enhance.kac.edu.mng.cert.dao;

import common.bean.User;
import enhance.kac.edu.mng.cert.dto.EduMngCertCommonDTO;
import enhance.kac.edu.mng.cert.dto.EduMngCertDetailDTO;

/**
 * 자격증관리 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface EduMngCertDetailDAO
{
    public EduMngCertDetailDTO findDetail(EduMngCertCommonDTO eduMngCertCommonDTO, User user);
    
    public int insertDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    public int updateDetail(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    public int updateIssue(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    public int updateStop(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    public int updateCancel(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    public int updateExpiry(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    
    public int eduUsrcertHistInput(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
    
    public int updateSerialId(EduMngCertCommonDTO eduMngCertCommonDTO, EduMngCertDetailDTO eduMngCertDetailDTO, User user) throws Exception;
}