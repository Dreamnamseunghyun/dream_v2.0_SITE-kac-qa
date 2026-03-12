package dream.work.mng.dao;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.work.mng.dto.LovMnginsListDTO;


/**
 * 관리검사 대상자 LOV
 * @author  hyosung
 * @version $Id: LovMnginsListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 */
public interface LovMnginsListDAO
{
    /**
     * 관리검사 대상자 검색
     * @author  hyosung
     * @version $Id: LovMnginsListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovMnginsListDTO
     * @param loginUser
     * @param conditionMap
     * @return
     */
    public List findWrkgrpList(LovMnginsListDTO lovMnginsListDTO, User loginUser, Map<String, String> conditionMap);
}