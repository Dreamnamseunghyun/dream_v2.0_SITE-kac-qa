package dream.asset.airport.service;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSerDetailDTO;
import dream.asset.airport.dto.AssetAirportSerListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항공정보통신시설 상세
 * @author  kim210117
 * @version $Id: AssetAirportSerDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface AssetAirportSerDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public AssetAirportSerDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSerListDTO assetAirportSerListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSerDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(AssetAirportSerDetailDTO assetAirportSerDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
}
