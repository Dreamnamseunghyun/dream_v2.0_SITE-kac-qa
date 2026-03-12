package enhance.kac.edu.work.service;

import common.bean.User;
import enhance.kac.edu.work.dto.EduUserWorkCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDetailDTO;

/**
 * 개인별근무표 상세 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkDetailService
{    
    public EduUserWorkDetailDTO findDetail(EduUserWorkCommonDTO eduUserWorkCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int moveDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int changeDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduUserWorkDetailDTO eduUserWorkDetailDTO, User loginUser) throws Exception;
}
