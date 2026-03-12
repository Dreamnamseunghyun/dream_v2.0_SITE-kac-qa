package enhance.dymos.mamolds.service;

import java.util.List;

import common.bean.User;
import enhance.dymos.mamolds.dto.MaMoldsCommonDTO;

/**
 * 금형관리 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaMoldsListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @param maMoldsCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaMoldsCommonDTO maMoldsCommonDTO, User user);    
    public String findTotalCount(MaMoldsCommonDTO maMoldsCommonDTO, User user);
   
}
