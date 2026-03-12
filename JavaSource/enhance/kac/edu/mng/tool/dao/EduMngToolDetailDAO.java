package enhance.kac.edu.mng.tool.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.tool.dto.EduMngToolCommonDTO;
import enhance.kac.edu.mng.tool.dto.EduMngToolDetailDTO;

public interface EduMngToolDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngToolDetailDTO findDetail(EduMngToolCommonDTO eduMngToolCommonDTo, User user) throws Exception;

    public int insertDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduMngToolDetailDTO eduMngToolDetailDTO, User loginUser) throws Exception;
}
