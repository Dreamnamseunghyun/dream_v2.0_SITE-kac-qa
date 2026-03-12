package enhance.kac.fins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkFinsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsEquipListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkFinsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @param workFinsEquipListDTO
     * @return List
     */
    public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO, User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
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
    public int inputList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO, String multiKey);
}