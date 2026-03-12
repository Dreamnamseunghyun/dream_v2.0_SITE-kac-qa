package dream.asset.list.service.spring;

import java.util.List;

import common.bean.User;
import dream.asset.list.dao.MaEqMachMstrFunCheckListDAO;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.service.MaEqMachMstrFunCheckListService;

/**
 * 성능확인점검 목록
 * @author euna0207
 * @version $Id: MaEqMachMstrFunCheckListServiceImpl.java,v 1.0 2015/12/02 09:12:51 euna0207 Exp $
 * @since 1.0
 * 
 * @spring.bean id="maEqMachMstrFunCheckListServiceTarget"
 * @spring.txbn id="maEqMachMstrFunCheckListService"
 * @spring.property name="maEqMachMstrFunCheckListDAO" ref="maEqMachMstrFunCheckListDAO"
 */
public class MaEqMachMstrFunCheckListServiceImpl implements MaEqMachMstrFunCheckListService
{
    private MaEqMachMstrFunCheckListDAO maEqMachMstrFunCheckListDAO = null;

	public MaEqMachMstrFunCheckListDAO getMaEqMachMstrFunCheckListDAO() {
		return maEqMachMstrFunCheckListDAO;
	}

	public void setMaEqMachMstrFunCheckListDAO(MaEqMachMstrFunCheckListDAO maEqMachMstrFunCheckListDAO) {
		this.maEqMachMstrFunCheckListDAO = maEqMachMstrFunCheckListDAO;
	}
	
	public List findCheckList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO, User loginUser)
    {      
		
        return maEqMachMstrFunCheckListDAO.findCheckList(maEqMstrCommonDTO, maEqMachMstrFunCheckListDTO, loginUser);
    }

}

