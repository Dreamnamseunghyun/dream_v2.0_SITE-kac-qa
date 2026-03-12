package dream.work.cal.pmyear.dao;

import java.util.List;

import common.bean.User;
import dream.work.cal.pmyear.dto.MaWoYearSchedCommonDTO;

/**
 * 연간작업일정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoYearSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoYearSchedCommonDTO
     * @return List
     */
    public List findSchedList(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user);
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoYearSchedCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO, User user);
    
    public List findSchedule2(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoYearSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo);

    public String findTotalCount(MaWoYearSchedCommonDTO maWoYearSchedCommonDTO,User user);
}