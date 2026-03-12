package dream.mgr.ptt.service.spring;

import common.bean.User;
import dream.mgr.ptt.dao.MgrPttDetailDAO;
import dream.mgr.ptt.dto.MgrPttCommonDTO;
import dream.mgr.ptt.dto.MgrPttDetailDTO;
import dream.mgr.ptt.form.MgrPttDetailForm;
import dream.mgr.ptt.service.MgrPttDetailService;

/**
 * 파티션관리 - 상세 serviceimpl 
 * @author  
 * @version $Id:  $
 * @since   1.0
 * @spring.bean id="mgrPttDetailServiceTarget"
 * @spring.txbn id="mgrPttDetailService"
 * @spring.property name="mgrPttDetailDAO" ref="mgrPttDetailDAO"
 */
public class MgrPttDetailServiceImpl implements MgrPttDetailService
{
    private MgrPttDetailDAO mgrPttDetailDAO = null;
    
    public MgrPttDetailDAO getMgrPttDetailDAO() 
    {
		return mgrPttDetailDAO;
	}

	public void setMgrPttDetailDAO(MgrPttDetailDAO mgrPttDetailDAO) 
	{
		this.mgrPttDetailDAO = mgrPttDetailDAO;
	}

	public MgrPttDetailDTO findDetail(MgrPttDetailForm mgrPttDetailForm, User user)throws Exception
    {
		String id = mgrPttDetailForm.getMgrPttCommonDTO().getTableId();
		
        return mgrPttDetailDAO.findDetail(user, id);
    }
	
	public int updateDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception
    {        
        return mgrPttDetailDAO.updateDetail(mgrPttDetailDTO, mgrPttCommonDTO);
    }
	
	public int applyDetail(MgrPttDetailDTO mgrPttDetailDTO, MgrPttCommonDTO mgrPttCommonDTO) throws Exception
    {        
        return mgrPttDetailDAO.applyDetail(mgrPttDetailDTO, mgrPttCommonDTO);
    }
}
