package dream.mgr.exldata.service.spring;

import java.util.List;

import common.bean.User;
import dream.mgr.exldata.dao.MgrExldataDetailDAO;
import dream.mgr.exldata.dao.MgrExldataListDAO;
import dream.mgr.exldata.dto.MgrExldataCommonDTO;
import dream.mgr.exldata.dto.MgrExldataDetailDTO;
import dream.mgr.exldata.service.MgrExldataDetailService;

/**
 * Excel Data Upload - Detail Service implements
 * @author ghlee
 * @version $Id:$
 * @since 1.0
 * @spring.bean id="mgrExldataDetailServiceTarget"
 * @spring.txbn id="mgrExldataDetailService"
 * @spring.property name="mgrExldataDetailDAO" ref="mgrExldataDetailDAO"
 * @spring.property name="mgrExldataListDAO" ref="mgrExldataListDAO"
 */
public class MgrExldataDetailServiceImpl implements MgrExldataDetailService
{
    private MgrExldataDetailDAO mgrExldataDetailDAO = null;
    private MgrExldataListDAO mgrExldataListDAO = null;
    
    public List findExldataDetail(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        List excelColList = mgrExldataListDAO.findExcelColList(mgrExldataCommonDTO, user);
        mgrExldataCommonDTO.setExcelColList(excelColList);
    	return mgrExldataDetailDAO.findExldataDetail(mgrExldataCommonDTO, user);
    }
    
    public int insertExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception
    {
    	return mgrExldataDetailDAO.insertExldataDetail(mgrExldataDetailDTO, user);
    }
    
    public int updateExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception
    {
        mgrExldataDetailDAO.updateUpdDate(mgrExldataDetailDTO.getExcelTabId(), user);
    	return mgrExldataDetailDAO.updateExldataDetail(mgrExldataDetailDTO, user);
    }
    
    public void uploadExldataDetail(MgrExldataDetailDTO mgrExldataDetailDTO, User user) throws Exception
    {
        mgrExldataDetailDAO.uploadExldataDetail(mgrExldataDetailDTO, user);
    }
    
    public List findField(MgrExldataCommonDTO mgrExldataCommonDTO, User user) throws Exception
    {
        return mgrExldataListDAO.findExcelColList(mgrExldataCommonDTO, user);
    }

	public MgrExldataDetailDAO getMgrExldataDetailDAO() {
		return mgrExldataDetailDAO;
	}

	public void setMgrExldataDetailDAO(MgrExldataDetailDAO mgrExldataDetailDAO) {
		this.mgrExldataDetailDAO = mgrExldataDetailDAO;
	}

    public MgrExldataListDAO getMgrExldataListDAO()
    {
        return mgrExldataListDAO;
    }

    public void setMgrExldataListDAO(MgrExldataListDAO mgrExldataListDAO)
    {
        this.mgrExldataListDAO = mgrExldataListDAO;
    }
	
}
