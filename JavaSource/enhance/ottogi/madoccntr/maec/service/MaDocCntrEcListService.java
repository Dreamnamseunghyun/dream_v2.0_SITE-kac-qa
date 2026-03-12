package enhance.ottogi.madoccntr.maec.service;

import java.util.List;

import common.bean.User;
import enhance.ottogi.madoccntr.maec.dto.MaDocCntrEcCommonDTO;

/**
 * 동종기계정보 - 목록 service
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaDocCntrEcListService
{     
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param maDocCntrEcCommonDTO
     * @param loginUser
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(MaDocCntrEcCommonDTO maDocCntrEcCommonDTO, User loginUser);    
   
    /**
     * delete List
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param deleteRows
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User loginUser) throws Exception;
}
