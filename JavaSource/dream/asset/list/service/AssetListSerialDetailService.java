package dream.asset.list.service;

import common.bean.User;

import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialDetailDTO;

/**
 * 장착품 상세
 * @author  kim210117
 * @version $Id: AssetListSerialDetailService.java,v 1.0 2015/12/04 09:08:29 kim210117 Exp $
 * @since   1.0
 */
public interface AssetListSerialDetailService
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: AssetListSerialDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqSpecId
     * @param compNo
     * @return
     * @throws Exception
     */
    public AssetListSerialDetailDTO findDetail(String equipId, String eqPmCycleId, User user)throws Exception;
    /**
     * detail update
     * @author kim21017
     * @version $Id: AssetListSerialDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception;
    /**
     * detail insert
     * @author kim21017
     * @version $Id: AssetListSerialDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListSerialDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     * @throws Exception
     */
    public int insertDetail(AssetListSerialDetailDTO assetListSerialDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO, User user) throws Exception;
}
