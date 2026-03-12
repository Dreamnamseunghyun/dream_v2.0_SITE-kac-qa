package enhance.kac.edu.hist.dao;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduHistListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @return List
     * @throws IOException 
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, User user) throws IOException;
}