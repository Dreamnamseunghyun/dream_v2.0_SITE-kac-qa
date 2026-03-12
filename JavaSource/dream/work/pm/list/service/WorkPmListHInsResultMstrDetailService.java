package dream.work.pm.list.service;

import common.bean.User;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrCommonDTO;
import dream.work.pm.list.dto.WorkPmListHInsResultMstrDetailDTO;

/**
 * WorkPmListHInsResultMstr Page - Detail Service
 * @author youngjoo38
 * @version $Id: WorkPmListHInsResultMstrDetailService.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 */
public interface WorkPmListHInsResultMstrDetailService
{
    /**
     * FIND DETAIL
     * @param workPmListHInsResultMstrCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public WorkPmListHInsResultMstrDetailDTO findDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, User user) throws Exception;
    /**
     * INSERT 
     * @param workPmListHInsResultMstrDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkPmListHInsResultMstrCommonDTO workPmListHInsResultMstrCommonDTO, WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user) throws Exception;
    /** 
     * UPDATE 
     * @param workPmListHInsResultMstrDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkPmListHInsResultMstrDetailDTO workPmListHInsResultMstrDetailDTO, User user) throws Exception;
}
