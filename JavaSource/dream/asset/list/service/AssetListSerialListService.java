package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;

/**
 * 교정주기 목록
 * @author  kim21017
 * @version $Id: AssetListSerialListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListSerialListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetListSerialListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListSerialListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findSerialList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialListDTO assetListSerialListDTO, User loginUser);
    /**
     *  delete
     * @author  kim21017
     * @version $Id: AssetListSerialListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */
    public int deleteSerialList(String[] deleteRows, String compNo) throws Exception;

}
