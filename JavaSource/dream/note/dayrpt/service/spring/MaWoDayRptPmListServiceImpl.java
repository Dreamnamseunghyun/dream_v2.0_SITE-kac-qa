package dream.note.dayrpt.service.spring;

import java.util.List;

import common.bean.User;
import dream.note.dayrpt.dao.MaWoDayRptPmListDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptPmListDTO;
import dream.note.dayrpt.service.MaWoDayRptPmListService;

/**
 * 작업 목록 serviceimpl
 * @author kim21017
 * @version $Id:$
 * @since 1.0
 * 
 * @spring.bean id="maWoDayRptPmListServiceTarget"
 * @spring.txbn id="maWoDayRptPmListService"
 * @spring.property name="maWoDayRptPmListDAO" ref="maWoDayRptPmListDAO"
 */
public class MaWoDayRptPmListServiceImpl implements MaWoDayRptPmListService
{
    private MaWoDayRptPmListDAO maWoDayRptPmListDAO = null;

    public MaWoDayRptPmListDAO getMaWoDayRptPmListDAO() 
    {
        return maWoDayRptPmListDAO;
    }

    public void setMaWoDayRptPmListDAO(MaWoDayRptPmListDAO maWoDayRptPmListDAO) 
    {
        this.maWoDayRptPmListDAO = maWoDayRptPmListDAO;
    }

    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user)
    {      
        return maWoDayRptPmListDAO.findList(maWoDayRptCommonDTO, user);
    }
    
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptPmListDTO maWoDayRptPmListDTO, User user)
    {   
		int result = 0;
		
		maWoDayRptCommonDTO.setCompNo(user.getCompNo());
		String[] multiKey = maWoDayRptPmListDTO.getMultiKey().split(",");
		
		for(int i=0; i < multiKey.length; i++)
		{
			String[] splitMultiKey = multiKey[i].split("\\^");
			
			String key = splitMultiKey[0];
			maWoDayRptPmListDTO.setPmType(splitMultiKey[1]);
			
			result += maWoDayRptPmListDAO.inputList(maWoDayRptCommonDTO, maWoDayRptPmListDTO, key);
		}
		
		return result;
    }
    
    public int deleteList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;
        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + maWoDayRptPmListDAO.deleteList(id,compNo);
            }
        return result;
    }

	@Override
	public String findTotalCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return maWoDayRptPmListDAO.findTotalCount(maWoDayRptCommonDTO, user);
	}
	
	@Override
	public String findTotalHeaderCount(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user) {
		// TODO Auto-generated method stub
		return maWoDayRptPmListDAO.findTotalHeaderCount(maWoDayRptCommonDTO, user);
	}
}