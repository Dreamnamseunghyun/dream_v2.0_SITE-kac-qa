package enhance.ottogi.madoccntr.maec.dao;

import common.bean.User;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcDetailDTO;

/**
 * 동종기계정보 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 */
public interface MaDocCntrEcDetailDAO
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
    public MaDocCntrEcDetailDTO findDetail(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser);
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @return
     */
    public int insertDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser);
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcDetailDTO
     * @return
     */
    public int updateDetail(MaDocCntrEcDetailDTO maDocCntrEcDetailDTO, User loginUser);
    
}