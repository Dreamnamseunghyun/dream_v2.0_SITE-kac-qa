package enhance.kac.kpi.locinfo.service.spring;

import java.util.List;

import common.bean.User;
import common.util.CommonUtil;
import enhance.kac.kpi.locinfo.dao.KacLocInfoDAO;
import enhance.kac.kpi.locinfo.dto.KacLocInfoDTO;
import enhance.kac.kpi.locinfo.service.KacLocInfoService;


/**
 * 현장개요  serviceimpl
 * @author euna0207
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacLocInfoServiceTarget"
 * @spring.txbn id="kacLocInfoService"
 * @spring.property name="kacLocInfoDAO" ref="kacLocInfoDAO"
 */
public class KacLocInfoServiceImpl implements KacLocInfoService
{
    private KacLocInfoDAO kacLocInfoDAO = null;

    public KacLocInfoDAO getKacLocInfoDAO() {
		return kacLocInfoDAO;
	}

	public void setKacLocInfoDAO(KacLocInfoDAO kacLocInfoDAO) {
		this.kacLocInfoDAO = kacLocInfoDAO;
	}
	
	public List findList(KacLocInfoDTO kacLocInfoDTO, User user)
    {      
        return kacLocInfoDAO.findList(kacLocInfoDTO, user);
    }

	public String findTotalCount(KacLocInfoDTO kacLocInfoDTO, User user) throws Exception 
	{
		return kacLocInfoDAO.findTotalCount(kacLocInfoDTO, user);
	}

	@Override
	public KacLocInfoDTO findDetail(KacLocInfoDTO kacLocInfoDTO, User user) {
		return (KacLocInfoDTO)CommonUtil.makeDetailFromList(kacLocInfoDAO.findList(kacLocInfoDTO, user), kacLocInfoDTO);
	}
}