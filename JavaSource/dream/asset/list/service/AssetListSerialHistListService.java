package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialHistListDTO;

/**
 * 장착품이력 목록
 * @author  kim21017
 * @version $Id: AssetListSerialHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListSerialHistListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetListSerialHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListSerialHistListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findSerialHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialHistListDTO assetListSerialHistListDTO, User loginUser);

}
