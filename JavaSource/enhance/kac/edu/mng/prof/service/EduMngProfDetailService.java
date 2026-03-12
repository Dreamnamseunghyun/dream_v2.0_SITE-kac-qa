package enhance.kac.edu.mng.prof.service;

import common.bean.User;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;
import enhance.kac.edu.mng.prof.dto.EduMngProfDetailDTO;


/**
 * 교수목록 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduMngProfDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduMngProfDetailDTO findDetail(EduMngProfCommonDTO eduMngProfCommonDTO, User user)throws Exception;
   
    /**
     * detail insert
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfDetailDTO
     * @param loginUser
     * @return
     * @throws Exception
     */
    public int insertDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser) throws Exception;
    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduMngProfDetailDTO eduMngProfDetailDTO, User loginUser) throws Exception;

}
