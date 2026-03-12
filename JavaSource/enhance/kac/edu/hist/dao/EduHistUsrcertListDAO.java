package enhance.kac.edu.hist.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrcertListDTO;

/**
 * 교육훈련기록 자격  dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertListDTO eduHistUsrcertListDTO, User loginUser);
    
}