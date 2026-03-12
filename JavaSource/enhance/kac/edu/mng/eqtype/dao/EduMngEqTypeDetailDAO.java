package enhance.kac.edu.mng.eqtype.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeCommonDTO;
import enhance.kac.edu.mng.eqtype.dto.EduMngEqTypeDetailDTO;

public interface EduMngEqTypeDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngEqTypeDetailDTO findDetail(EduMngEqTypeCommonDTO eduMngEqTypeCommonDTo, User user) throws Exception;

    public int insertDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduMngEqTypeDetailDTO eduMngEqTypeDetailDTO, User loginUser) throws Exception;
}
