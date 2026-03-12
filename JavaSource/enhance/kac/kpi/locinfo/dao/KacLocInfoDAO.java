package enhance.kac.kpi.locinfo.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;


/**
 * 현장개요 DAO
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 */
public interface KacLocInfoDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id$
     * @since   1.0
     * 
     * @param kacLocInfoDTO
     * @return List
     */
    public List findList(KacLocInfoDTO kacLocInfoDTO, User user);
 
    public String findTotalCount(KacLocInfoDTO kacLocInfoDTO, User user) throws Exception;
}