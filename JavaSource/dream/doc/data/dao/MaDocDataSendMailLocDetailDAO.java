package dream.doc.data.dao;

import common.bean.User;
import dream.doc.data.dto.MaDocDataSendMailLocDetailDTO;
import dream.doc.data.dto.MaDocDataSendMailLocListDTO;

/**
 * 메일발송현장 - 상세 dao
 * 
 * @author  nhkim8548
 * @version $Id : MaDocDataSendMailLocDetailDAO.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
 * @since   1.0
 */
public interface MaDocDataSendMailLocDetailDAO
{
    /**
     * 메일발송현장 상세 find
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailDAO.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocListDTO
     * @param user
     * @return maDocDataSendMailLocDetailDTO
     */
    public MaDocDataSendMailLocDetailDTO findDetail(MaDocDataSendMailLocListDTO maDocDataSendMailLocListDTO, User user);
    
    /**
     * 메일발송현장 상세 insert
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailDAO.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocDetailDTO
     * @param user
     * @return
     */
    public int insertDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user);
    
    /**
     * 메일발송현장 상세 update
     * @author  nhkim8548
     * @version $Id : MaDocDataSendMailLocDetailDAO.java, v1.0 2018/09/29 14:29:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maDocDataSendMailLocDetailDTO
     * @param user
     * @return
     */
    public int updateDetail(MaDocDataSendMailLocDetailDTO maDocDataSendMailLocDetailDTO, User user);
}