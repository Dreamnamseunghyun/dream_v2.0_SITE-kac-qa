package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptWoListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptWoListDTO;
import dream.note.dayrpt.service.MaWoDayRptWoListService;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptWoListServiceTarget"
 * @spring.txbn id="maWoDayRptWoListService"
 * @spring.property name="maWoDayRptWoListDAO" ref="maWoDayRptWoListDAO"
 */
public class MaWoDayRptWoListServiceImpl implements MaWoDayRptWoListService
{
    private MaWoDayRptWoListDAO maWoDayRptWoListDAO = null;

    public MaWoDayRptWoListDAO getMaWoDayRptWoListDAO() 
    {
        return maWoDayRptWoListDAO;
    }

    public void setMaWoDayRptWoListDAO(MaWoDayRptWoListDAO maWoDayRptWoListDAO) 
    {
        this.maWoDayRptWoListDAO = maWoDayRptWoListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptWoListDAO.findList(maWoDayRptCommonDTO, user);
    }

    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptWoListDTO maWoDayRptWoListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptWoListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			result += maWoDayRptWoListDAO.inputList(maWoDayRptCommonDTO, multiKey[i]);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptWoListDAO.deleteList(id,compNo);
            }
        return result;
    }
}