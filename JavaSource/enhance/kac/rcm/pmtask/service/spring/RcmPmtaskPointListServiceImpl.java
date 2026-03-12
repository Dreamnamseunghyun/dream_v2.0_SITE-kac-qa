package enhance.kac.rcm.pmtask.service.spring;

import java.util.List;

import common.bean.User;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import enhance.kac.rcm.pmtask.dao.RcmPmtaskPointListDAO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;
import enhance.kac.rcm.pmtask.service.RcmPmtaskPointListService;

/**
 * RCM 예방업무적용 - 목록 serviceimpl
 * @author 
 * @version $Id: $
 * @since 1.0
 * 
 * @spring.bean id="rcmPmtaskPointListServiceTarget"
 * @spring.txbn id="rcmPmtaskPointListService"
 * @spring.property name="rcmPmtaskPointListDAO" ref="rcmPmtaskPointListDAO"
 */
public class RcmPmtaskPointListServiceImpl implements RcmPmtaskPointListService
{
    private RcmPmtaskPointListDAO rcmPmtaskPointListDAO = null;

    public RcmPmtaskPointListDAO getRcmPmtaskPointListDAO() 
    {
		return rcmPmtaskPointListDAO;
	}

	public void setRcmPmtaskPointListDAO(RcmPmtaskPointListDAO rcmPmtaskPointListDAO) 
	{
		this.rcmPmtaskPointListDAO = rcmPmtaskPointListDAO;
	}

	public List findRcmPmtaskPointList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser)
    {      
        return rcmPmtaskPointListDAO.findRcmPmtaskPointList(rcmPmtaskCommonDTO, rcmPmtaskPointListDTO, loginUser);
    }

	public int deleteList(String[] deleteRows, User loginUser) throws Exception
    {
        int result = 0;
        
        if(!deleteRows.equals(null))
        {
            for(String id : deleteRows)
            {
                result = result + rcmPmtaskPointListDAO.deleteList(id, loginUser);
            }
        }
        
        return result;
    }
	
	public int inputList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO)
    {   
		int result = 0;
		
		for(String multiKey : rcmPmtaskPointListDTO.getMultiKey().split(","))
		{
			result += rcmPmtaskPointListDAO.inputList(rcmPmtaskCommonDTO, rcmPmtaskPointListDTO, multiKey);
		}
		
		return result;
    }
}

