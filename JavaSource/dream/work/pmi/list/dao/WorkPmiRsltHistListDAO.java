package dream.work.pmi.list.dao;

import java.util.List;

import common.bean.User;
import dream.work.cal.pmrinsyear.dto.WorkCalPmRInsYearCommonDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;

/**
 * 점검결과이력 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkPmiRsltHistListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmiRsltHistListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiRsltHistListDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser);
    /**
     * total count
     * @author  nhkim8548
     * @version $Id: WorkPmiRsltHistListDAO.java,v 1.0 2018/10/10 10:35:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiRsltHistListDTO
     * @param user
     * @return List
     */
    public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User user);
}