package dream.mgr.ptt.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.ptt.service.MgrPttSubListService;
import dream.mgr.ptt.dao.MgrPttSubListDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttSubListDTO;
import dream.mgr.ptt.form.MgrPttSubListForm;

/**
 * 파티션관리 파티션테이블 목록
 * @author kim21017
 * @version $Id: MgrPttSubListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="mgrPttSubListServiceTarget"
 * @spring.txbn id="mgrPttSubListService"
 * @spring.property name="mgrPttSubListDAO" ref="mgrPttSubListDAO"
 */
public class MgrPttSubListServiceImpl implements MgrPttSubListService
{
    private MgrPttSubListDAO mgrPttSubListDAO = null;

	public MgrPttSubListDAO getMgrPttSubListDAO() {
		return mgrPttSubListDAO;
	}

	public void setMgrPttSubListDAO(MgrPttSubListDAO mgrPttSubListDAO) {
		this.mgrPttSubListDAO = mgrPttSubListDAO;
	}

	public List findList(MgrPttSubListForm mgrPttSubListForm, User loginUser)
	{      
		MgrPttCommonDTO mgrPttCommonDTO = mgrPttSubListForm.getMgrPttCommonDTO();
        MgrPttSubListDTO mgrPttSubListDTO = mgrPttSubListForm.getMgrPttSubListDTO();
        
		return mgrPttSubListDAO.findList(mgrPttCommonDTO, mgrPttSubListDTO, loginUser);
	}
	
	public int deleteList(MgrPttSubListForm mgrPttSubListForm, User loginUser) throws Exception{
        int result = 0;
        
        String[] deleteRows = mgrPttSubListForm.getDeleteRows();
        String compNo = loginUser.getCompNo();

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
            	result += mgrPttSubListDAO.deleteList(id, compNo);
            }
        
        return result;
    }

}