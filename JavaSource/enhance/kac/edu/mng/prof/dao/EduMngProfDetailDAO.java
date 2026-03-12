package enhance.kac.edu.mng.prof.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;

/**
 * 교수목록  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduMngProfDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduMngProfDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngProfDetailDTO findDetail(EduMngProfCommonDTO eduMngProfCommonDTo, User user) throws Exception;

    public int insertDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser) throws Exception;
    public int updateChargeDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser);
}
