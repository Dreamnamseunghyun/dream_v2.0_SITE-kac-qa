package dream.mgr.ptt.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.mgr.ptt.dto.MgrPttCommonDTO;

/**
 * 파티션관리 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MgrPttListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param mgrPttCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(MgrPttCommonDTO mgrPttCommonDTO, User user) throws IOException;
}