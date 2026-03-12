package dream.work.cal.pmdinsmonth.dao;

import common.bean.User;

import dream.work.cal.pmdinsmonth.dto.WorkCalPmDInsMonthDetailDTO;

/**
 * 월간예방일정 - 상세 dao
 *
 * @author kim21017
 * @version $Id: WorkCalPmDInsMonthDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface WorkCalPmDInsMonthDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkCalPmDInsMonthDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param buttonId
     * @return
     */
    public WorkCalPmDInsMonthDetailDTO findDetail(String pmInsDSchedId, User user);

    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkCalPmDInsMonthDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmDInsMonthDetailDTO
     * @return
     */
    public int updateDetail(WorkCalPmDInsMonthDetailDTO workCalPmDInsMonthDetailDTO);
}