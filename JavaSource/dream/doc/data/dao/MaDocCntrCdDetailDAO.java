package dream.doc.data.dao;

import java.util.List;

import common.bean.User;
import dream.doc.data.dto.MaDocCntrCdCommonDTO;
import dream.doc.data.dto.MaDocCntrCdDetailDTO;

/**
 * 일반자료실 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MaDocCntrCdDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param docCntrId
     * @return
     */
    public MaDocCntrCdDetailDTO findDetail(MaDocCntrCdCommonDTO maDocCntrCdCommonDTO, User loginUser);
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public int insertDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public int updateDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User loginUser);
    
    /**
     * find send mail loc list
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public String[] findMailLocUserList(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user);
    
    /**
     * find user email list
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param receiveMailArr
     * @return
     */
    public String findMailSender(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user);
    
    /**
     * find title
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrCdDetailDTO
     * @return
     */
    public String findTitle(String keyNo, User user);
    
    /**
     * find doc detail
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maPtPurReqDetailDTO
     * @return
     */
    public List selectMaDocCntrCdDetail(MaDocCntrCdDetailDTO maDocCntrCdDetailDTO, User user);
    
}