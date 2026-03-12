package enhance.kac.edu.mng.past.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.past.dto.EduMngPastCommonDTO;
import enhance.kac.edu.mng.past.dto.EduMngPastDetailDTO;

public interface EduMngPastDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngPastDetailDTO findDetail(EduMngPastCommonDTO eduMngPastCommonDTo, User user) throws Exception;

    public int insertDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduMngPastDetailDTO eduMngPastDetailDTO, User loginUser) throws Exception;
}
