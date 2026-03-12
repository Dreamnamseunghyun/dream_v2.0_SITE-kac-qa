package enhance.kac.bd.safety.service;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyUsrDetailDTO;


/**
 * 안전컨설팅 수행자 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface KacBdSafetyUsrDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public KacBdSafetyUsrDetailDTO findDetail(KacBdSafetyUsrCommonDTO kacBdSafetyUsrCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyUsrDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(KacBdSafetyUsrDetailDTO kacBdSafetyUsrDetailDTO, User loginUser) throws Exception;

}
