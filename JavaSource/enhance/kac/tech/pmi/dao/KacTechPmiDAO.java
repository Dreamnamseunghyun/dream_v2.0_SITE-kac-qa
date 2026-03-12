package enhance.kac.tech.pmi.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;


/**
 * 성능점검일지 - DAO
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 */
public interface KacTechPmiDAO
{
    /**
     * grid find
     * @author  nhkim8548
     * @version $Id$
     * @since   1.0
     * 
     * @param kacTechPmiDTO
     * @return List
     */
    public List findList(KacTechPmiDTO kacTechPmiDTO, User user);
 
    public String findTotalCount(KacTechPmiDTO kacTechPmiDTO, User user) throws Exception;
}