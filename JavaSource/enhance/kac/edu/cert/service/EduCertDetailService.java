package enhance.kac.edu.cert.service;

import common.bean.User;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;

/**
 * 자격증마스터 상세 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduCertDetailService
{    
    public EduCertDetailDTO findDetail(EduCertCommonDTO eduCertCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser) throws Exception;
}
