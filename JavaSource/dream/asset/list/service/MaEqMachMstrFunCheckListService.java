package dream.asset.list.service;

import java.util.List;

import common.bean.User;
import dream.asset.list.dto.MaEqMachMstrFunCheckListDTO;
import dream.asset.list.dto.MaEqMstrCommonDTO;

/**
 * 성능확인점검 목록
 * @author  euna0207
 * @version $Id: MaEqMachMstrFunCheckListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
 * @since   1.0
 */
public interface MaEqMachMstrFunCheckListService
{     
    /**
     *  grid find
     * @author  euna0207
     * @version $Id: MaEqMachMstrFunCheckListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param maEqMachMstrFunCheckListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findCheckList(MaEqMstrCommonDTO maEqMstrCommonDTO, MaEqMachMstrFunCheckListDTO maEqMachMstrFunCheckListDTO, User loginUser);
    /**
     *  delete
     * @author  euna0207
     * @version $Id: MaEqMachMstrFunCheckListService.java,v 1.0 2015/12/02 09:12:40 euna0207 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @throws Exception
     */

}
