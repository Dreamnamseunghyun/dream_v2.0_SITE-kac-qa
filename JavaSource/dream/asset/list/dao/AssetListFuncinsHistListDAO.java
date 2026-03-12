package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항행안전시설 - 성능확인점검이력 목록 dao
 * @author  kim21017
 * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListFuncinsHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AssetListFuncinsHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param assetListFuncinsHistCommonDTO
     * @return List
     */
    public List findFuncinsHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser);
    
    public String findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser);
}