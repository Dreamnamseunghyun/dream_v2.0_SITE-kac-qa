package enhance.kac.edu.hist.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;

/**
 * 교육훈련기록 업무이력  dao
 * @author  kim21017
 * @version $Id: EduHistUsrworkListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface EduHistUsrworkListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrworkListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrworkListDTO eduHistUsrworkListDTO, User loginUser);
    
    /**
     * delete
     * @author kim21017
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo);
    public int deleteUsrplan(String id, String empId, String compNo);
    public int deleteUsrcert(String id, String empId, String compNo);
}