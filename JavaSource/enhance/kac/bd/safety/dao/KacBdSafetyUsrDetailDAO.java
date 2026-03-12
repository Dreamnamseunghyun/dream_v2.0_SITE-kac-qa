package enhance.kac.bd.safety.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;


/**
 * 안전컨설팅 -수행자 - 상세 dao
 * 
 * @author hyosung
 * @version $Id: KacBdSafetyUsrDetailDAO.java,v 1.0 2015/12/02 08:25:47 hyosung Exp $
 * @since 1.0
 */
public interface KacBdSafetyUsrDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public KacBdSafetyUsrDetailDTO findDetail(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser) throws Exception;
    
  
}