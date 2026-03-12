package dream.work.cal.pmrinsmonth.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 service
 * @author  kim21017
 * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmRInsMonthListService
{
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workCalPmRInsMonthCommonDTO
     * @since   1.0
     *
     * @return 조회 결과
     * @throws Exception
     */
    public List findSchedList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user);
    public List findSchedFlyinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user);
    public List findSchedRadioinsList(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user);
    
    public String findTotalCount(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO,User user);
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param deleteRows
     * @param compNo
     * @return
     * @throws Exception
     */
    public int deleteSched(String[] deleteRows, User user) throws Exception;

    /**
     * 월단위 확정
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmRInsMonthCommonDTO
     * @return
     * @throws Exception
     */
    public void monthlyScheduled(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) throws Exception;

    /**
     * 일단위 확정
     * @author kim21017
     * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     *
     * @param fixRows
     * @param workCalPmRInsMonthCommonDTO
     * @return
     * @throws Exception
     */
    public void dailyScheduled(String[] fixRows, WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) throws Exception;

    /**
     *  find schedule
     * @author  kim21017
     * @version $Id: WorkCalPmRInsMonthListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param workCalPmRInsMonthCommonDTO
     * @since   1.0
     *
     * @return 조회 결과
     * @throws Exception
     */
    public String[][] findSchedule(WorkCalPmRInsMonthCommonDTO workCalPmRInsMonthCommonDTO, User user) throws IOException;

    /**
     * 스케줄 조정
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     *
     * @param gridList
     * @param user
     */
    public void updateSchedule(List gridList, User user);
}
