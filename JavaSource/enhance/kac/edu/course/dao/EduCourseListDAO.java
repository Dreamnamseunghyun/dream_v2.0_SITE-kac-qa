package enhance.kac.edu.course.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정 - 목록 dao
 * @author  hyosung
 * @version $Id:$
 * @since   1.0
 */
public interface EduCourseListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return List
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user);
    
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
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteCont(String id,String compNo);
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
    public int deleteChild(String id,String compNo);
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
    public int deleteCerti(String id,String compNo);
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
    public int deleteEq(String id,String compNo);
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
    public int deleteManual(String id,String compNo);
    
   
    /**
     * 페이징
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     */

    public String findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user);

    public int insertCopyDetail(String newId, String oldId, String revisionHistId, String revisionStatus, User user, String isCopy);
    public int insertCopyCont(String newId, String oldId, User user);
    public int insertCopyChild(String newId, String oldId, User user);
    public int insertCopyCert(String newId, String oldId, User user);
    public int insertCopyEq(String newId, String oldId, User user);
    public int insertCopyManul(String newId, String oldId, User user);
}