package dream.asset.airport.dao;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;

/**
 * 항공정보통신시설 목록 dao
 * @author  kim21017
 * @version $Id: AssetAirportSerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportSerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetAirportSerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetAirportSerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportSerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo);
}