package dream.work.pm.past.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.pm.past.dto.WorkCalPmPastDInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 service
 * @author  kim21017
 * @version $Id: WorkCalPmPastDInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmPastDInsMonthListService
{
    public List findSchedList(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user);
    public String findTotalCount(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user);
    public String[][] findSchedule(WorkCalPmPastDInsMonthCommonDTO workCalPmPastDInsMonthCommonDTO, User user) throws IOException;
}
