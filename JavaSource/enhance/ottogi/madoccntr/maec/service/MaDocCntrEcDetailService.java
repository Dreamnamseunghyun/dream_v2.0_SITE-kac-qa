package enhance.ottogi.madoccntr.maec.service;

import java.util.List;

import common.bean.User;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;

/**
 * 동종기계정보 - 상세 service
 * 
 * @author 
 * @version $Id:$
 * @since 1.0
 */
public interface MaDocCntrEcDetailService
{    
    /**
     * detail find
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public MaDocCntrEcDetailDTO findDetail(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser);
    
    /**
     * detail insert
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author 
     * @version $Id:$
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int updateDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser) throws Exception;

    /**
     * Ajax Slide Image
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @param user
     * @return
     */
    public List findSlideImage(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User user);
    
}
