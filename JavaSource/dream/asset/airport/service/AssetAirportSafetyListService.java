package dream.asset.airport.service;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;

/**
 * 항공안전무선시설 목록
 * @author  kim21017
 * @version $Id: AssetAirportSafetyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportSafetyListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetAirportSafetyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportSafetyListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: AssetAirportSafetyListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSpecList(String[] deleteRows, String compNo) throws Exception;

}
