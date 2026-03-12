package enhance.dymos.magkpi.mastock.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.dymos.magkpi.mastock.dto.MaGlStockCommonDTO;

/**
 * 공장별 현재고 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaGlStockListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maGlStockCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findGlStockList(MaGlStockCommonDTO maGlStockCommonDTO, User user) throws IOException;


}