package dream.mgr.mngpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.mngpt.dao.MgrMngPtListDAO;
import dream.mgr.mngpt.dto.MgrMngPtCommonDTO;
import dream.mgr.mngpt.service.MgrMngPtListService;

/**
 * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 pochul2423 Exp $
 * @since   1.0
 * @spring.bean id="mgrMngPtListServiceTarget"
 * @spring.txbn id="mgrMngPtListService"
 * @spring.property name="mgrMngPtListDAO" ref="mgrMngPtListDAO"
 */
public class MgrMngPtListServiceImpl implements MgrMngPtListService
{
    private MgrMngPtListDAO mgrMngPtListDAO=null;
    
    public MgrMngPtListDAO getMgrMngPtListDAO()
    {
        return mgrMngPtListDAO;
    }

    public void setMgrMngPtListDAO(MgrMngPtListDAO mgrMngPtListDAO)
    {
        this.mgrMngPtListDAO = mgrMngPtListDAO;
    }

    public List findOriList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user) throws Exception
    {
        return mgrMngPtListDAO.findOriList(mgrMngPtCommonDTO, user);
    }

    public List findCopyList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User user) throws Exception
    {
        return mgrMngPtListDAO.findCopyList(mgrMngPtCommonDTO, user);
    }
    
    public int moveDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception
    {
        return mgrMngPtListDAO.moveDataList(mgrMngPtCommonDTO, loginUser);
    }
    
    public int deleteDataList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception
    {
        return mgrMngPtListDAO.deleteDataList(mgrMngPtCommonDTO, loginUser);
    }
    
    public void dropTableList(MgrMngPtCommonDTO mgrMngPtCommonDTO, User loginUser) throws Exception
    {
        mgrMngPtListDAO.dropTableList(mgrMngPtCommonDTO, loginUser);
    }
}
