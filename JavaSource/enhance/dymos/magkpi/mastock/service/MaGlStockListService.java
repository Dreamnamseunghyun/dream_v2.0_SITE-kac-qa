package enhance.dymos.magkpi.mastock.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;

/**
 * 공장별 현재고 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface MaGlStockListService
{     
    /**
     *  grid find
     * @author  
     * @version $Id:  $
     * @param maGlStockCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws IOException 
     * @throws Exception
     */
    public List findGlStockList(MaGlStockCommonDTO maGlStockCommonDTO, User user) throws IOException;     
   

}
