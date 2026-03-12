package enhance.kac.edu.mng.eqtype.service;

import common.bean.User;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;

public interface EduMngEqTypeDetailService
{    
    public EduMngEqTypeDetailDTO findDetail(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTO, User user)throws Exception;
   
    public int insertDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser) throws Exception;
    public int updateDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser) throws Exception;
}
