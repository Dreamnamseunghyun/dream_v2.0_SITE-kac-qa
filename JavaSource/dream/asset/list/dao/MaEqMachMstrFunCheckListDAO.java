package dream.asset.list.dao;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 성능확인점검 목록 dao
 * @author  euna0207
 * @version $Id: MaEqMachMstrFunCheckListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqMachMstrFunCheckListDAO
{
    /**
     * grid find
     * @author  euna0207
     * @version $Id: MaEqMachMstrFunCheckListDAO.java,v 1.0 2015/12/02 09:14:12 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMachMstrFunCheckListDTO
     * @param loginUser
     * @return List
     */
    public List findCheckList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO, User loginUser);
    
    /**
     * delete
     * @author euna0207
     * @version $Id: MaEqMachMstrFunCheckListDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
}