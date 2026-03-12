package dream.asset.airport.service;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportSerListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetAirportSerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportSerListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: AssetAirportSerListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
