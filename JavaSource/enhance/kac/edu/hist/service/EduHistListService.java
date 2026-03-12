package enhance.kac.edu.hist.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 - 목록 service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface EduHistListService
{     
    /**
     *  grid find
     * @author  
     * @version $Id:  $
     * @param eduHistCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws IOException 
     * @throws Exception
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, User user) throws IOException;     
}
