package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptFuncInsPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptFuncInsPmListDTO;
import dream.note.dayrpt.service.MaWoDayRptFuncInsPmListService;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptFuncInsPmListServiceTarget"
 * @spring.txbn id="maWoDayRptFuncInsPmListService"
 * @spring.property name="maWoDayRptFuncInsPmListDAO" ref="maWoDayRptFuncInsPmListDAO"
 */
public class MaWoDayRptFuncInsPmListServiceImpl implements MaWoDayRptFuncInsPmListService
{
    private MaWoDayRptFuncInsPmListDAO maWoDayRptFuncInsPmListDAO = null;

    public MaWoDayRptFuncInsPmListDAO getMaWoDayRptFuncInsPmListDAO() 
    {
        return maWoDayRptFuncInsPmListDAO;
    }

    public void setMaWoDayRptFuncInsPmListDAO(MaWoDayRptFuncInsPmListDAO maWoDayRptFuncInsPmListDAO) 
    {
        this.maWoDayRptFuncInsPmListDAO = maWoDayRptFuncInsPmListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptFuncInsPmListDAO.findList(maWoDayRptCommonDTO, user);
    }
    
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptFuncInsPmListDTO maWoDayRptFuncInsPmListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptFuncInsPmListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			String[] splitMultiKey = multiKey[i].split("\\^");
			
			String key = splitMultiKey[0];
			maWoDayRptFuncInsPmListDTO.setPmType(splitMultiKey[1]);
			
			result += maWoDayRptFuncInsPmListDAO.inputList(maWoDayRptCommonDTO, maWoDayRptFuncInsPmListDTO, key);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptFuncInsPmListDAO.deleteList(id,compNo);
            }
        return result;
    }

}