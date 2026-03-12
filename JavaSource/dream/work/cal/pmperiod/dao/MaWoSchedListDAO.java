package dream.work.cal.pmperiod.dao;

import java.util.ArrayList;
import java.util.List;

import common.bean.User;
import dream.work.cal.pmperiod.dto.MaWoSchedCommonDTO;

/**
 * 예방작업일정(기간) - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoSchedCommonDTO
     * @return List
     */
    public List findSchedList(MaWoSchedCommonDTO maWoSchedCommonDTO, User user);
    public String findTotalCount(MaWoSchedCommonDTO maWoSchedCommonDTO, User user);
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public boolean canDeleteWorkOrder(String id, String compNo);
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo);
    
    /**
     * 작업일정계획상태 변경
     * @author kim21017
     * @version $Id: MaWoSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmschedList
     * @param maWoSchedCommonDTO
     * @param type
     * @param id
     * @return
     */
    public int updatePmSchedStatus(ArrayList<String> pmschedList, MaWoSchedCommonDTO maWoSchedCommonDTO, String type, String id);
}