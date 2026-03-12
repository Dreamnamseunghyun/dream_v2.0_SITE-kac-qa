package enhance.kac.edu.yearplan.dao;

import java.util.List;

import common.bean.User;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;

/**
 * 교육훈련계획 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface EduYearPlanHdrListDAO
{
    public List findStdPointHdrList(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);
    public String findTotalCount(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser);

    /**
     * 교육훈련계획 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int deleteList(String id, User loginUser);
    
    /**
   	 * copy detail insert
   	 * @param newId
   	 * @param oldId
   	 * @param user
   	 * @return
   	 */
   	public int insertCopyDetail(String newId, String oldId, String revisionHistId, String revisionStatus, User user, String isCopy);
   	public int insertCopyCrs(String newId, String oldId, User user);
}