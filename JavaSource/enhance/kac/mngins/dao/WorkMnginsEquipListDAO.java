package enhance.kac.mngins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkMnginsEquipListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @param workMnginsEquipListDTO
     * @return List
     */
    public List findItemList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO, User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt);
    
    /**
     * input
     * @author  kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysCommonDTO
     * @param rcmSysEqListDTO
     * @return int
     */
    public int inputList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO, String multiKey);
}