package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.AssetListSerialListDTO;

/**
 * 장착품 목록 dao
 * @author  kim21017
 * @version $Id: AssetListSerialListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListSerialListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListSerialListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param assetListSerialListDTO
     * @param loginUser
     * @return List
     */
    public List findSerialList(MaEqMstrCommonDTO maEqMstrCommonDTO, AssetListSerialListDTO assetListSerialListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: AssetListSerialListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSerialList(String id, String compNo);
}