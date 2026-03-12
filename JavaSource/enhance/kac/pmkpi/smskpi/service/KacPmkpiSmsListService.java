package enhance.kac.pmkpi.smskpi.service;

import java.util.List;

import common.bean.User;
import enhance.kac.pmkpi.smskpi.dto.KacPmkpiSmsCommonDTO;

/**
 * SMSKPI - 목록 service
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 */
public interface KacPmkpiSmsListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id:$
     * @param kacPmkpiSmsCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(KacPmkpiSmsCommonDTO kacPmkpiSmsCommonDTO, User user);

}
