package dream.work.cal.pmdinsmonth.dao;

import java.util.List;

import common.bean.User;
import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthCommonDTO;
import dream.work.cal.pmrinsmonth.dto.WorkCalPmRInsMonthCommonDTO;

/**
 * 월간예방일정 - 목록 dao
 * @author  kim21017
 * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmDInsMonthListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return List
     */
    public List findSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);
    public String findTotalCount(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return List
     */
    public String[][] findSchedule(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);
    
    
    public int deleteSched(String id, User user);
    
    /**
     * 다음 스케쥴 생성할 리스트
     * @author kim21017
     * @version $Id: WorkCalPmDInsMonthListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthCommonDTO
     * @return
     */
    public String[] nextSchedList(WorkCalPmDInsMonthCommonDTO workCalPmDInsMonthCommonDTO, User user);

    public void SP_PM_MAKE_TO_PMIDAY(String pminsdschedId, User user) throws Exception;
}