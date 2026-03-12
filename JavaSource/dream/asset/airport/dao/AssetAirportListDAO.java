package dream.asset.airport.dao;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 공항현황 - 목록 
 * @author  kim21017
 * @version $Id: AssetAirportListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AssetAirportListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetAirportListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportCommonDTO
     * @return List
     */
    public List findList(AssetAirportCommonDTO assetAirportCommonDTO,User user);
    public String  findTotalCount(AssetAirportCommonDTO assetAirportCommonDTO, User user);

    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetAirportListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo);
}