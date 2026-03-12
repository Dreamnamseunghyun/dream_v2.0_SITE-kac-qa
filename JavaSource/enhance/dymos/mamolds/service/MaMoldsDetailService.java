package enhance.dymos.mamolds.service;

import common.bean.User;
import enhance.dymos.mamolds.dto.MaMoldsDetailDTO;

/**
 * 금형관리 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface MaMoldsDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param compNo
     * @param failureId
     * @return
     * @throws Exception
     */
    public MaMoldsDetailDTO findDetail(User user, String equipId)throws Exception;
    
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maMoldsDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(MaMoldsDetailDTO maMoldsDetailDTO, User user) throws Exception;
    
}
