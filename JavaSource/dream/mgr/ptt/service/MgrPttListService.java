package dream.mgr.ptt.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;

/**
 * 파티션관리 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface MgrPttListService
{     
    /**
     *  grid find
     * @author  
     * @version $Id:  $
     * @param mgrPttCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws IOException 
     * @throws Exception
     */
    public List findList(MgrPttCommonDTO mgrPttCommonDTO, User user) throws IOException;     
}
