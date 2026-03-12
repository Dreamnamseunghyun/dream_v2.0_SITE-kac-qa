package dream.work.cal.womonth.service;

import java.io.IOException;
import java.util.List;

import common.bean.User;
import dream.work.cal.womonth.dto.MaWoMonthWoCommonDTO;

/**
 * 월간작업일정 - 목록 service
 * @author  kim21017
 * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface MaWoMonthWoListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maWoMonthWoCommonDTO
     * @param 
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findSchedList(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User loginUser );    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param compNo
     * @return
     * @throws Exception
     */
    public int deleteSched(String[] deleteRows, String compNo) throws Exception;
    
    /**
     *  find schedule
     * @author  kim21017
     * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param maWoMonthWoCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public String[][] findSchedule(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO, User user) throws IOException;
    /**
     * report
     * @author kim21017
     * @version $Id: MaWoMonthWoListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoMonthWoCommonDTO
     * @return
     */
    public List getReportView(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO);
    
    public String findTotalCount(MaWoMonthWoCommonDTO maWoMonthWoCommonDTO,User user);
}
