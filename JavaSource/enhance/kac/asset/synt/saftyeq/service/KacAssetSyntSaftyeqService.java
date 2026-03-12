package enhance.kac.asset.synt.saftyeq.service;

import java.util.List;

import common.bean.User;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;


/**
 * 항행안전시설관리 service
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 */
public interface KacAssetSyntSaftyeqService
{     
    /**
     *  grid find
     * @author  youngjoo38
     * @version $Id$
     * @param kacAssetSyntSaftyeqDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findFuncInfoList(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user);    
    
    public String findFuncInfoTotalCount(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user) throws Exception;
}
