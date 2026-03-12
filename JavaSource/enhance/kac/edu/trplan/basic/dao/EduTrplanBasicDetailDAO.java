package enhance.kac.edu.trplan.basic.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;


/**
 * 초기교육훈련  - 상세 dao
 * 
 * @author hyosung
 * @version $Id: EduTrplanBasicDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface EduTrplanBasicDetailDAO extends BaseJdbcDaoSupportIntf
{
    //기본조회
    public EduTrplanBasicDetailDTO findDetail(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTo, User user) throws Exception;
    //update
    public int updateDetail(EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO, User loginUser) throws Exception;
    
}