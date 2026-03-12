package enhance.kac.pmkpi.smskpi.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;

/**
 * SMSKPI - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 */
public interface KacPmkpiSmsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacPmkpiSmsCommonDTO
     * @return List
     */
    public List findList(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO, User user);
    
   
}