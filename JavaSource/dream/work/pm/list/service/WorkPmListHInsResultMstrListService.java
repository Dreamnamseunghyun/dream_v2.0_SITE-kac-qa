package dream.work.pm.list.service;

import java.util.List;

import common.bean.User;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;

/**
 * WorkPmListHInsResultMstr Page - List Service
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrListService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface WorkPmListHInsResultMstrListService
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
     * @param deleteRows
     * @param user
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, User user) throws Exception;
    
    /**
     * find Total Count
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param workPmListHInsResultMstrCommonDTO
     * @return
     */
    public String findTotalCount(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception;
}
