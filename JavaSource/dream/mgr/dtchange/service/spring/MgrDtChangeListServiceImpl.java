package dream.mgr.dtchange.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dao.MgrDtChangeListDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.service.MgrDtChangeListService;


/**
 * Audit Trail  serviceimpl
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * 
 * @spring.bean id="mgrDtChangeListServiceTarget"
 * @spring.txbn id="mgrDtChangeListService"
 * @spring.property name="mgrDtChangeListDAO" ref="mgrDtChangeListDAO"
 */
public class MgrDtChangeListServiceImpl implements MgrDtChangeListService
{
    private MgrDtChangeListDAO mgrDtChangeListDAO = null;

    public MgrDtChangeListDAO getMgrDtChangeListDAO() {
		return mgrDtChangeListDAO;
	}

	public void setMgrDtChangeListDAO(MgrDtChangeListDAO mgrDtChangeListDAO) {
		this.mgrDtChangeListDAO = mgrDtChangeListDAO;
	}
	
	public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user)
    {      
        return mgrDtChangeListDAO.findList(mgrDtChangeCommonDTO, user);
    }

	public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception 
	{
		return mgrDtChangeListDAO.findTotalCount(mgrDtChangeCommonDTO, user);
	}
}