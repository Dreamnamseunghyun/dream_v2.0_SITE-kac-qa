package dream.org.wrkgrp.dao;
import java.util.List;
import java.util.Map;

import common.bean.User;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;


/**
 * 전문분야 대상자 LOV
 * @author  hyosung
 * @version $Id: LovWrkgrpListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 */
public interface LovWrkgrpListDAO
{
    /**
     * 전문분야 대상자 검색
     * @author  hyosung
     * @version $Id: LovWrkgrpListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovWrkgrpListDTO
     * @param loginUser
     * @param conditionMap
     * @return
     */
    public List findWrkgrpList(LovWrkgrpListDTO lovWrkgrpListDTO, User loginUser, Map<String, String> conditionMap);
    
    public String findTotalCount(LovWrkgrpListDTO lovWrkgrpListDTO, User user,Map<String, String> conditionMap);
}