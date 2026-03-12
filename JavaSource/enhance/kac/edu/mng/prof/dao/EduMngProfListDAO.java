package enhance.kac.edu.mng.prof.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.mng.prof.dto.EduMngProfCommonDTO;

/**
 * 교수목록 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduMngProfListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfCommonDTO
     * @return List
     */
    public List findList(EduMngProfCommonDTO eduMngProfCommonDTO, User user);
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id,String compNo);
    
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduMngProfCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduMngProfCommonDTO eduMngProfCommonDTO, User user);

   
}