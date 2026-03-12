package enhance.kac.edu.cert.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.cert.dto.EduCertCommonDTO;
import enhance.kac.edu.cert.dto.EduCertDetailDTO;

/**
 * 자격증마스터 상세 DAO
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduCertDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduCertDetailDTO findDetail(EduCertCommonDTO eduCertCommonDTO, User user) throws Exception;
  
    public int insertDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduCertDetailDTO eduCertDetailDTO, User loginUser) throws Exception;
}
