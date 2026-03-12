package dream.asset.airport.service;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportSafetyDetailDTO;
import dream.asset.airport.dto.AssetAirportSafetyListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항공안전무선시설 상세
 * @author  kim210117
 * @version $Id: AssetAirportSafetyDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface AssetAirportSafetyDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param user
     * @return
     * @throws Exception
     */
    public AssetAirportSafetyDetailDTO findDetail(AssetAirportCommonDTO assetAirportCommonDTO, AssetAirportSafetyListDTO assetAirportSafetyListDTO,User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO,AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportSafetyDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportSafetyDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(AssetAirportSafetyDetailDTO assetAirportSafetyDetailDTO, AssetAirportCommonDTO assetAirportCommonDTO) throws Exception;
}
