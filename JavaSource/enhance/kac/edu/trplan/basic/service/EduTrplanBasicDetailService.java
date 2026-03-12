package enhance.kac.edu.trplan.basic.service;

import common.bean.User;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicCommonDTO;
import enhance.kac.edu.trplan.basic.dto.EduTrplanBasicDetailDTO;


/**
 * 초기교육훈련 - 상세 service
 * 
 * @author hyosung
 * @version $Id:$
 * @since 1.0
 */
public interface EduTrplanBasicDetailService
{    
    /**
     * detail find
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicCommonDTO
     * @param user 
     * @return
     * @throws Exception
     */
    public EduTrplanBasicDetailDTO findDetail(EduTrplanBasicCommonDTO eduTrplanBasicCommonDTO, User user)throws Exception;
   

    
    /**
     * detail update
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduTrplanBasicDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(EduTrplanBasicDetailDTO eduTrplanBasicDetailDTO, User loginUser) throws Exception;

}
