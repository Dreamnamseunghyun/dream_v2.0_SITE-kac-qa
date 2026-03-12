package dream.asset.airport.service;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 공항현황 - 목록 service
 * @author  kim21017
 * @version $Id: AssetAirportListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetAirportListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param assetAirportCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, User user);  
    public String findTotalCount(AssetAirportCommonDTO assetAirportCommonDTO,User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param assetAirportCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
}
