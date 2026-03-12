package enhance.kac.edu.mng.tool.service;

import common.bean.User;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;

public interface EduMngToolDetailService
{    
    public EduMngToolDetailDTO findDetail(EduMngToolCommonDTO eduMngToolCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser) throws Exception;
}
