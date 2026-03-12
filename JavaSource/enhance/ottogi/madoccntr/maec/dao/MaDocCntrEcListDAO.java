package enhance.ottogi.madoccntr.maec.dao;

import java.util.List;

import common.bean.User;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcListDTO;

/**
 * 동종기계정보 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaDocCntrEcListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @return List
     */
    public List findList(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser);

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param docCntrId
     * @return
     */
    public int deleteDocCntr(MaDocCntrEcListDTO maDocCntrEcListDTO, User loginUser);
    
    /**
     * 자재 첨부파일 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param docCntrId
     * @return
     */
    public int deleteObjDoc(MaDocCntrEcListDTO maDocCntrEcListDTO, User loginUser);
}