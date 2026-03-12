package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptRadioInsPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptRadioInsPmListDTO;
import dream.note.dayrpt.service.MaWoDayRptRadioInsPmListService;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptRadioInsPmListServiceTarget"
 * @spring.txbn id="maWoDayRptRadioInsPmListService"
 * @spring.property name="maWoDayRptRadioInsPmListDAO" ref="maWoDayRptRadioInsPmListDAO"
 */
public class MaWoDayRptRadioInsPmListServiceImpl implements MaWoDayRptRadioInsPmListService
{
    private MaWoDayRptRadioInsPmListDAO maWoDayRptRadioInsPmListDAO = null;

    public MaWoDayRptRadioInsPmListDAO getMaWoDayRptRadioInsPmListDAO() 
    {
        return maWoDayRptRadioInsPmListDAO;
    }

    public void setMaWoDayRptRadioInsPmListDAO(MaWoDayRptRadioInsPmListDAO maWoDayRptRadioInsPmListDAO) 
    {
        this.maWoDayRptRadioInsPmListDAO = maWoDayRptRadioInsPmListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptRadioInsPmListDAO.findList(maWoDayRptCommonDTO, user);
    }
    
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptRadioInsPmListDTO maWoDayRptRadioInsPmListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptRadioInsPmListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			String[] splitMultiKey = multiKey[i].split("\\^");
			
			String key = splitMultiKey[0];
			maWoDayRptRadioInsPmListDTO.setPmType(splitMultiKey[1]);
			
			result += maWoDayRptRadioInsPmListDAO.inputList(maWoDayRptCommonDTO, maWoDayRptRadioInsPmListDTO, key);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptRadioInsPmListDAO.deleteList(id,compNo);
            }
        return result;
    }

}