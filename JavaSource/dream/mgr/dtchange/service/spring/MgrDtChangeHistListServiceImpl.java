package dream.mgr.dtchange.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.dtchange.dao.MgrDtChangeHistListDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;
import dream.mgr.dtchange.service.MgrDtChangeHistListService;

/**
 * Audit Trail Hist Page - List Service implements
 * @author youngjoo38
 * @version $Id$
 * @since 1.0
 * @spring.bean id="mgrDtChangeHistListServiceTarget"
 * @spring.txbn id="mgrDtChangeHistListService"
 * @spring.property name="mgrDtChangeHistListDAO" ref="mgrDtChangeHistListDAO"
 */
public class MgrDtChangeHistListServiceImpl implements MgrDtChangeHistListService
{
    private MgrDtChangeHistListDAO mgrDtChangeHistListDAO = null;

	public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception
    {      
        return mgrDtChangeHistListDAO.findList(mgrDtChangeCommonDTO,mgrDtChangeHistListDTO,user);
    }

    public MgrDtChangeHistListDAO getMgrDtChangeHistListDAO() {
        return mgrDtChangeHistListDAO;
    }

    public void setMgrDtChangeHistListDAO(MgrDtChangeHistListDAO mgrDtChangeHistListDAO) {
        this.mgrDtChangeHistListDAO = mgrDtChangeHistListDAO;
    }    
    
    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user)  throws Exception
    {
        return mgrDtChangeHistListDAO.findTotalCount(mgrDtChangeCommonDTO, mgrDtChangeHistListDTO, user);
    }
}
