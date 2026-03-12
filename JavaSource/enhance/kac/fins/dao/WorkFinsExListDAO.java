package enhance.kac.fins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkFinsExListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkFinsExListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkFinsExListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @param workFinsExListDTO
     * @return List
     */
    public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsExListDTO workFinsExListDTO, User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsExListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt);
}