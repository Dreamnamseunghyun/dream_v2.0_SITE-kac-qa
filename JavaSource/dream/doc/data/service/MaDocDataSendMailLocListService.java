package dream.doc.data.service;

import java.util.List;

import common.bean.User;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일빌송현장 - 목록 service
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocListService.java, v1.0 2018/09/29 14:33:00 nhkim8548 Exp $
 * @since   1.0
 */
public interface MaDocDataSendMailLocListService
{     
    /**
     * grid find
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListService.java, v1.0 2018/09/29 14:33:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  조회 결과 
     * @throws  Exception
     */
    public List findList(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);    
    /**
     * grid total count
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListService.java, v1.0 2018/09/29 14:33:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   user
     * @return  TotalCount 결과
     * @throws  Exception
     */
    public String findTotalCount(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);    
    /**
     * delete List
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocListService.java, v1.0 2018/09/29 14:33:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   deleteRows
     * @param   user
     * @return
     * @throws  Exception
     */
    public int deleteList(String[] deleteRows, User user) throws Exception;
}
