package dream.asset.airport.service;

import java.util.List;

import common.bean.User;
import dream.asset.airport.dto.AssetAirportCommonDTO;
import dream.asset.airport.dto.AssetAirportDetailDTO;
import dream.asset.airport.form.AssetAirportDetailForm;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 공항현황 - 상세 service
 * 
 * @author kim21017
 * @version $Id: AssetAirportDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface AssetAirportDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetAirportDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     * @throws Exception
     */
    public AssetAirportDetailForm findDetail(AssetAirportDetailForm assetAirportDetailForm, User user)throws Exception;
    
    /**
     * Find Images For Image Slide
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param compNo
     * @return
     */
    public List findSlideImage(AssetAirportCommonDTO assetAirportCommonDTO, String compNo);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetAirportDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(AssetAirportDetailDTO assetAirportDetailDTO) throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetAirportDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetAirportDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(AssetAirportDetailDTO assetAirportDetailDTO, User user) throws Exception;
}
