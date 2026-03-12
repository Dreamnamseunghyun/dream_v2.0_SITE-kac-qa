package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 항행안전시설 - 성능확인점검이력 목록 service
 * @author  kim21017
 * @version $Id: AssetListFuncinsHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface AssetListFuncinsHistListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: AssetListFuncinsHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param assetListFuncinsHistCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findFuncinsHistList(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser);
    
    public String findTotalCount(MaEqMstrCommonDTO maEqMstrCommonDTO, User loginUser);    
}
