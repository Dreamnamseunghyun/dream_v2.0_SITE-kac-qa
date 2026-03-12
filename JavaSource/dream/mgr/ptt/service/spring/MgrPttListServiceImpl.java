package dream.mgr.ptt.service.spring;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.mgr.ptt.dao.MgrPttListDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.service.MgrPttListService;

/**
 * 파티션관리 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="mgrPttListServiceTarget"
 * @spring.txbn id="mgrPttListService"
 * @spring.property name="mgrPttListDAO" ref="mgrPttListDAO"
 */
public class MgrPttListServiceImpl implements MgrPttListService
{
    private MgrPttListDAO mgrPttListDAO = null;

    public MgrPttListDAO getMgrPttListDAO() 
    {
		return mgrPttListDAO;
	}

	public void setMgrPttListDAO(MgrPttListDAO mgrPttListDAO) 
	{
		this.mgrPttListDAO = mgrPttListDAO;
	}

	public List findList(MgrPttCommonDTO mgrPttCommonDTO, User user) throws IOException
    {      
        return mgrPttListDAO.findList(mgrPttCommonDTO, user);
    }
}

