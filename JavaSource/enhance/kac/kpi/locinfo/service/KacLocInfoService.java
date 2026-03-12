package enhance.kac.kpi.locinfo.service;

import java.util.List;

import common.bean.User;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;


/**
 * 현장개요 service
 * @author  euna0207
 * @version $Id$
 * @since   1.0
 */
public interface KacLocInfoService
{     
    public List findList(KacLocInfoDTO kacLocInfoDTO, User user);    
    
    public String findTotalCount(KacLocInfoDTO kacLocInfoDTO, User user) throws Exception;

	public KacLocInfoDTO findDetail(KacLocInfoDTO kacLocInfoDTO, User user);
}
