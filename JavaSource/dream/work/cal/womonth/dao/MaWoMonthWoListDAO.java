package dream.work.cal.womonth.dao;

import java.util.List;

import common.bean.User;
import dream.work.cal.womonth.dto.MaWoMonthWoCommonDTO;

/**
 * 월간작업일정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoMonthWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoMonthWoListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthWoCommonDTO
     * @return List
     */
    public List findSchedList(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User loginUser);
    
    public String findTotalCount(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User user);
    
    /**
     * find Schedule
     * @author  kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthWoCommonDTO
     * @return List
     */
    public String[][] findSchedule(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User user);
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSched(String id, String compNo);
    public int create4wp(String id, String compNo);
    
    /**
     * 리포트 바디
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List findReportWoList(String id, MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);

    /**
     * 리포트 작업자
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List findReportWoCraftList(String id, MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);

    /**
     * 리포트 투입부품
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List findReportWoPartList(String id, MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);
    
    /**
     * 리포트 검사항목
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List findReportWoPointList(String id, MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);
    
    /**
     * 리포트 작업설비항목
     * @author kim21017
     * @version $Id: MaWoMonthWoListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List findReportWoEqList(String id, MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);
}