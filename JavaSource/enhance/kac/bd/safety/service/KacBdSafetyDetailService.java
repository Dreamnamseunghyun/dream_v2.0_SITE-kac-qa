package enhance.kac.bd.safety.service;

import common.bean.User;
import enhance.kac.bd.safety.dto.KacBdSafetyCommonDTO;
import enhance.kac.bd.safety.dto.KacBdSafetyDetailDTO;


/**
 * 안전컨설팅 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface KacBdSafetyDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public KacBdSafetyDetailDTO findDetail(KacBdSafetyCommonDTO kacBdSafetyCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdSafetyDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(KacBdSafetyDetailDTO kacBdSafetyDetailDTO, User loginUser) throws Exception;

}
