package enhance.kac.edu.mng.past.service;

import common.bean.User;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;

public interface EduMngPastDetailService
{    
    public EduMngPastDetailDTO findDetail(EduMngPastCommonDTO eduMngPastCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser) throws Exception;
}
