package dream.asset.airport.service;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;

/**
 * 항공등화시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportRwyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportRwyListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetAirportRwyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportRwyListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: AssetAirportRwyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
