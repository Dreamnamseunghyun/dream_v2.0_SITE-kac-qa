package enhance.kac.edu.work.service;

import common.bean.User;
import enhance.kac.edu.work.dto.EduUserWorkDailyCommonDTO;
import enhance.kac.edu.work.dto.EduUserWorkDailyDetailDTO;

/**
 * 개인별근무표일정 상세 Service
 * @author  user
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 *
 */
public interface EduUserWorkDailyDetailService
{    
    public EduUserWorkDailyDetailDTO findDetail(EduUserWorkDailyCommonDTO eduUserWorkDailyCommonDTO, User user)throws Exception;
   
    public int updateDetail(EduUserWorkDailyDetailDTO eduUserWorkDailyDetailDTO, User loginUser) throws Exception;
}
