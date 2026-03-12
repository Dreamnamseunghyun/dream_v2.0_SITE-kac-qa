package enhance.kac.bd.mng.service;

import common.bean.User;
import enhance.kac.bd.mng.dto.KacBdCommonDTO;
import enhance.kac.bd.mng.dto.KacBdDetailDTO;


/**
 * 장애보고 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface KacBdDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdListDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public KacBdDetailDTO findDetail(KacBdCommonDTO kacBdCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(KacBdDetailDTO kacBdDetailDTO, User loginUser) throws Exception;

    
  
    /**
     * Status update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param kacBdDetailDTO
     * @return
     * @throws Exception
     */
    public int bdStatusUpdate(KacBdDetailDTO kacBdDetailDTO) throws Exception;
    
}
