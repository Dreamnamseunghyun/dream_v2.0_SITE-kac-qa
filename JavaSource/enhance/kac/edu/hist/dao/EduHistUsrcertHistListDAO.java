package enhance.kac.edu.hist.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.hist.dto.EduHistUsrcertHistListDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 자격 발급이력 목록 dao
 * @author  kim21017
 * @version $Id: EduHistUsrcertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrcertHistListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrcertHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param eduHistUsrcertHistListDTO
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrcertHistListDTO eduHistUsrcertHistListDTO, User user);
    
}