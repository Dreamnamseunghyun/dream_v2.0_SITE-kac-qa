package enhance.kac.asset.synt.saftyeq.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;


/**
 * 항행안전시설관리 DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacAssetSyntSaftyeqDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param kacAssetSyntSaftyeqDTO
     * @return List
     */
    public List findFuncInfoList(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user);
 
    public String findFuncInfoTotalCount(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user) throws Exception;
}