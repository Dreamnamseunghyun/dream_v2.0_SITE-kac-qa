package enhance.kac.edu.mng.tch.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoCommonDTO;
import enhance.kac.edu.mng.tch.dto.EduMngTchInfoDetailDTO;

/**
 * 교관관리  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduMngTchInfoDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduMngTchInfoDetailDAO extends BaseJdbcDaoSupportIntf
{
    public EduMngTchInfoDetailDTO findDetail(EduMngTchInfoCommonDTO eduMngTchInfoCommonDTo, User user) throws Exception;
    public int insertDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser)throws Exception;
    public int updateDetail(EduMngTchInfoDetailDTO eduMngTchInfoDetailDTO, User loginUser) throws Exception;
}
