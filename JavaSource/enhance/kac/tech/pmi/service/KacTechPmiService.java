package enhance.kac.tech.pmi.service;

import java.util.List;

import common.bean.User;
import enhance.kac.tech.pmi.dto.KacTechPmiDTO;


/**
 * 성능점검일지 - service
 * @author  nhkim8548
 * @version $Id$
 * @since   1.0
 */
public interface KacTechPmiService
{     
    public List findList(KacTechPmiDTO kacTechPmiDTO, User user);    
    
    public String findTotalCount(KacTechPmiDTO kacTechPmiDTO, User user) throws Exception;

	public KacTechPmiDTO findDetail(KacTechPmiDTO kacTechPmiDTO, User user);
}
