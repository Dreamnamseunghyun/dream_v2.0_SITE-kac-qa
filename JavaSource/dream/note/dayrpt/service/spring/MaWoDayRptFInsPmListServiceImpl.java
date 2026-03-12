package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptFInsPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.note.dayrpt.dto.MaWoDayRptFInsPmListDTO;
import dream.note.dayrpt.service.MaWoDayRptFInsPmListService;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptFInsPmListServiceTarget"
 * @spring.txbn id="maWoDayRptFInsPmListService"
 * @spring.property name="maWoDayRptFInsPmListDAO" ref="maWoDayRptFInsPmListDAO"
 */
public class MaWoDayRptFInsPmListServiceImpl implements MaWoDayRptFInsPmListService
{
    private MaWoDayRptFInsPmListDAO maWoDayRptFInsPmListDAO = null;

    public MaWoDayRptFInsPmListDAO getMaWoDayRptFInsPmListDAO() 
    {
        return maWoDayRptFInsPmListDAO;
    }

    public void setMaWoDayRptFInsPmListDAO(MaWoDayRptFInsPmListDAO maWoDayRptFInsPmListDAO) 
    {
        this.maWoDayRptFInsPmListDAO = maWoDayRptFInsPmListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptFInsPmListDAO.findList(maWoDayRptCommonDTO, user);
    }
    
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptFInsPmListDTO maWoDayRptFInsPmListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptFInsPmListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			String[] splitMultiKey = multiKey[i].split("\\^");
			
			String key = splitMultiKey[0];
			maWoDayRptFInsPmListDTO.setPmType(splitMultiKey[1]);
			
			result += maWoDayRptFInsPmListDAO.inputList(maWoDayRptCommonDTO, maWoDayRptFInsPmListDTO, key);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptFInsPmListDAO.deleteList(id,compNo);
            }
        return result;
    }

}