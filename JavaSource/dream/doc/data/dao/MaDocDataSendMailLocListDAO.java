package dream.doc.data.dao;

import java.util.List;

import common.bean.User;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 목록 dao
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocListDAO.java, v1.0 2018/09/29 14:45:00 nhkim8548 Exp $
 * @since   1.0
 */
public interface MaDocDataSendMailLocListDAO
{
    /**
     * grid find
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListDAO.java, v1.0 2018/09/29 14:45:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  Grid List
     */
    public List findList(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);
    /**
     * grid find
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListDAO.java, v1.0 2018/09/29 14:45:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  Grid TotalCount
     */
    public String findTotalCount(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);
    /**
     * delete
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListDAO.java, v1.0 2018/09/29 14:50:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   deleteRow
     * @param   user
     * @return
     */
    public int delete(String deleteRow, User user);
}