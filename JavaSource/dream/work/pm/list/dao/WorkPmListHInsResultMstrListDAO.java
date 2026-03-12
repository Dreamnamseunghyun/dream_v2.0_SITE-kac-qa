package dream.work.pm.list.dao;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;

/**
 * WorkPmListHInsResultMstr Page - List DAO
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListDAO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public interface WorkPmListHInsResultMstrListDAO
{
    /**
     * FIND LIST
     * @param workPmListHInsResultMstrCommonDTO
     * @param user
     * @return
     * @throws Exception
     */

    
    public List findList(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception;
    
    /**
     * DELETE LIST
     * @param id
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception;
    /**
     * FIND TOTAL LIST
     * @param workPmListHInsResultMstrCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String findTotalCount(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception;
    
}
