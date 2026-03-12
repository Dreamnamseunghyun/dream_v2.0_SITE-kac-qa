package enhance.kac.bd.mng.service.spring;

import java.util.List;

import common.bean.User;
import enhance.kac.bd.mng.dao.KacBdEquipListDAO;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.service.KacBdEquipListService;

/**
 * 예방설비 목록
 * @author kim21017
 * @version $Id: KacBdEquipListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 * 
 * @spring.bean id="kacBdEquipListServiceTarget"
 * @spring.txbn id="kacBdEquipListService"
 * @spring.property name="kacBdEquipListDAO" ref="kacBdEquipListDAO"
 */
public class KacBdEquipListServiceImpl implements KacBdEquipListService
{
    private KacBdEquipListDAO kacBdEquipListDAO = null;


	public List findEqList(KacBdCommonDTO kacBdCommonDTO, User loginUser)
    {      
        return kacBdEquipListDAO.findEqList(kacBdCommonDTO, loginUser);
    }

	public KacBdEquipListDAO getKacBdEquipListDAO() {
		return kacBdEquipListDAO;
	}

	public void setKacBdEquipListDAO(KacBdEquipListDAO kacBdEquipListDAO) {
		this.kacBdEquipListDAO = kacBdEquipListDAO;
	}
	
	public int deleteEqList(String[] deleteRows, String compNo) throws Exception{
        int result = 0;

        if(!deleteRows.equals(null))
            for(String id : deleteRows)
            {
                result = result + kacBdEquipListDAO.deleteEqList(id, compNo);
            }
        
        return result;
    }
}

