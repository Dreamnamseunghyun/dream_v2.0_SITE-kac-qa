package dream.part.iss.emg.service.spring;

import java.util.List;

import common.bean.User;
import dream.part.iss.emg.dao.LovEmgPartListDAO;
import dream.part.iss.emg.dto.LovEmgPartListDTO;
import dream.part.iss.emg.service.LovEmgPartListService;

/**
 * 긴급출고 ServiceImpl
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 *
 * @spring.bean id="lovEmgPartListServiceTarget"
 * @spring.txbn id="lovEmgPartListService"
 * @spring.property name="lovEmgPartListDAO" ref="lovEmgPartListDAO"
 */
public class LovEmgPartListServiceImpl implements LovEmgPartListService
{
    /**  DAO */
    private LovEmgPartListDAO lovEmgPartListDAO = null;

    public LovEmgPartListDAO getLovEmgPartListDAO() 
    {
		return lovEmgPartListDAO;
	}

	public void setLovEmgPartListDAO(LovEmgPartListDAO lovEmgPartListDAO) 
	{
		this.lovEmgPartListDAO = lovEmgPartListDAO;
	}

	public List findEmgPartList(LovEmgPartListDTO lovEmgPartListDTO, User loginUser)
    {
        List resultList = null;
        resultList = lovEmgPartListDAO.findEmgPartList(lovEmgPartListDTO,loginUser);
        
        return resultList;
    }

	public void inputEmgPart(String[] deleteRows, User user,  LovEmgPartListDTO lovEmgPartListDTO) 
	{
        if(!deleteRows.equals(null))
            for(String ptemgisslistId : deleteRows)
            {
//            	System.out.println("!!!!!"+id);
            	if(ptemgisslistId == "") continue;
            	
            	String wopartId = lovEmgPartListDAO.getNextSequence("SQAWOPART_ID");
            	//TAWOPART
            	lovEmgPartListDTO.setPtemgisslistId(ptemgisslistId);
            	
            	//UPDATE TAPTEMGISSLIST 
//            	lovEmgPartListDTO.setStWrkPointId(id);
            	lovEmgPartListDAO.inputEmgPart(lovEmgPartListDTO, wopartId, user);
            	
            	lovEmgPartListDAO.updateEmgPart(lovEmgPartListDTO, wopartId, user);
            }
	}
}