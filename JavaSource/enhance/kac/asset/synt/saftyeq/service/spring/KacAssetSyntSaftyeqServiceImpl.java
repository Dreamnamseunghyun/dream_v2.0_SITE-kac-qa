package enhance.kac.asset.synt.saftyeq.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.asset.synt.saftyeq.dao.KacAssetSyntSaftyeqDAO;
import enhance.kac.asset.synt.saftyeq.dto.KacAssetSyntSaftyeqDTO;
import enhance.kac.asset.synt.saftyeq.service.KacAssetSyntSaftyeqService;


/**
 * 항행안전시설관리  serviceimpl
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="kacAssetSyntSaftyeqServiceTarget"
 * @spring.txbn id="kacAssetSyntSaftyeqService"
 * @spring.property name="kacAssetSyntSaftyeqDAO" ref="kacAssetSyntSaftyeqDAO"
 */
public class KacAssetSyntSaftyeqServiceImpl implements KacAssetSyntSaftyeqService
{
    private KacAssetSyntSaftyeqDAO kacAssetSyntSaftyeqDAO = null;

    public KacAssetSyntSaftyeqDAO getKacAssetSyntSaftyeqDAO() {
		return kacAssetSyntSaftyeqDAO;
	}

	public void setKacAssetSyntSaftyeqDAO(KacAssetSyntSaftyeqDAO kacAssetSyntSaftyeqDAO) {
		this.kacAssetSyntSaftyeqDAO = kacAssetSyntSaftyeqDAO;
	}
	
	public List findFuncInfoList(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user)
    {      
        return kacAssetSyntSaftyeqDAO.findFuncInfoList(kacAssetSyntSaftyeqDTO, user);
    }

	public String findFuncInfoTotalCount(KacAssetSyntSaftyeqDTO kacAssetSyntSaftyeqDTO, User user) throws Exception 
	{
		return kacAssetSyntSaftyeqDAO.findFuncInfoTotalCount(kacAssetSyntSaftyeqDTO, user);
	}
}