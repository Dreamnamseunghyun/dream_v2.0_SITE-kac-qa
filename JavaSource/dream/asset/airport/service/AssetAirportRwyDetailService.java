package dream.asset.airport.service;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportRwyDetailDTO;
import dream.asset.airport.dto.AssetAirportRwyListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항공등화시설 상세
 * @author  kim210117
 * @version $Id: AssetAirportRwyDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface AssetAirportRwyDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public AssetAirportRwyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportRwyListDTO assetAirportRwyListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportRwyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportRwyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(AssetAirportRwyDetailDTO assetAirportRwyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
}
