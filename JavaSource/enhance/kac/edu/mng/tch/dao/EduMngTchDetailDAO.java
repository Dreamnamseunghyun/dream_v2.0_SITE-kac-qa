package enhance.kac.edu.mng.tch.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.tch.dto.EduMngTchCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchDetailDTO;

/**
 * 교관관리  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduMngTchDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduMngTchDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngTchDetailDTO findDetail(EduMngTchCommonDTO eduMngTchCommonDTo, User user) throws Exception;
    public int insertDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User loginUser);
    public int updateDetail(EduMngTchDetailDTO eduMngTchDetailDTO, User user);
}