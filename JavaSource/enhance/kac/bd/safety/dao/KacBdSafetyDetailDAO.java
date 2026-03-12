package enhance.kac.bd.safety.dao;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;


/**
 * 안전컨설팅  - 상세 dao
 * 
 * @author ssong
 * @version $Id: KacBdSafetyDetailDAO.java,v 1.0 2015/12/02 08:25:47 ssong Exp $
 * @since 1.0
 */
public interface KacBdSafetyDetailDAO extends BaseJdbcDaoSupportIntf
{
    
    public KacBdSafetyDetailDTO findDetail(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user) throws Exception;
    
  
    public int insertDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser)throws Exception;
    
    
    public int updateDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser) throws Exception;
    
  
}