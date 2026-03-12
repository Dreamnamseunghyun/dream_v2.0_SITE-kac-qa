package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptRInsPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptRInsPmListDTO;
import dream.note.dayrpt.service.MaWoDayRptRInsPmListService;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptRInsPmListServiceTarget"
 * @spring.txbn id="maWoDayRptRInsPmListService"
 * @spring.property name="maWoDayRptRInsPmListDAO" ref="maWoDayRptRInsPmListDAO"
 */
public class MaWoDayRptRInsPmListServiceImpl implements MaWoDayRptRInsPmListService
{
    private MaWoDayRptRInsPmListDAO maWoDayRptRInsPmListDAO = null;

    public MaWoDayRptRInsPmListDAO getMaWoDayRptRInsPmListDAO() 
    {
        return maWoDayRptRInsPmListDAO;
    }

    public void setMaWoDayRptRInsPmListDAO(MaWoDayRptRInsPmListDAO maWoDayRptRInsPmListDAO) 
    {
        this.maWoDayRptRInsPmListDAO = maWoDayRptRInsPmListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptRInsPmListDAO.findList(maWoDayRptCommonDTO, user);
    }
    
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptRInsPmListDTO maWoDayRptRInsPmListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptRInsPmListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			String[] splitMultiKey = multiKey[i].split("\\^");
			
			String key = splitMultiKey[0];
			maWoDayRptRInsPmListDTO.setPmType(splitMultiKey[1]);
			
			result += maWoDayRptRInsPmListDAO.inputList(maWoDayRptCommonDTO, maWoDayRptRInsPmListDTO, key);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptRInsPmListDAO.deleteList(id,compNo);
            }
        return result;
    }

}