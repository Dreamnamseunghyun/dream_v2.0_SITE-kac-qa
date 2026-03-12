package dream.doc.data.service;

import common.bean.User;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 상세 service
 * 
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
 * @since   1.0
 */
public interface MaDocDataSendMailLocDetailService
{    
    /**
     * 메일발송현장 상세 find
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocListDTO
     * @param   loginUser
     * @return
     * @throws  Exception
     */
    public MaDocDataSendMailLocDetailDTO findDetail(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);
    
    /**
     * 메일발송현장 상세 insert
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocDetailDTO
     * @param   loginUser
     * @return
     * @throws  Exception
     */
    public int insertDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user) throws Exception;
    
    /**
     * 메일발송현장 상세 update
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailAction.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param   maDocDataSendMailLocDetailDTO
     * @param   loginUser
     * @return
     * @throws  Exception
     */
    public int updateDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user) throws Exception;
    
}
