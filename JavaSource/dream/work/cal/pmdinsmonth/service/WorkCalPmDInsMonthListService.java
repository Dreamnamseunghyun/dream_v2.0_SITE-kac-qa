package dream.work.cal.pmdinsmonth.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthCommonDTO;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 service
 * @author  kim21017
 * @version $Id: WorkCalPmDInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmDInsMonthListService
{
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workCalPmDInsMonthCommonDTO
     * @since   1.0
     *
     * @return 조회 결과
     * @throws Exception
     */
    public List findSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);
    public String findTotalCount(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);

    /**
     *  find schedule
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workCalPmDInsMonthCommonDTO
     * @since   1.0
     *
     * @return 조회 결과
     * @throws Exception
     */
    public String[][] findSchedule(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user) throws IOException;
    
    public int deleteSched(String[] deleteRows, User user) throws Exception;
    
    /**
     * 월단위 확정
     * @author kim21017
     * @version $Id: WorkCalPmDInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return
     * @throws Exception
     */
    public void monthlyScheduled(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user) throws Exception;
}
