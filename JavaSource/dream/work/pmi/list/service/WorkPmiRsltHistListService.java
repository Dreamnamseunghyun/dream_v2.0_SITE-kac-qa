package dream.work.pmi.list.service;

import java.util.List;

import common.bean.User;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiRsltHistListDTO;

/**
 * 점검결과이력 목록
 * @author  kim21017
 * @version $Id: WorkPmiRsltHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface WorkPmiRsltHistListService
{     
    /**
     *  grid find
     * @author  kim21017
     * @version $Id: WorkPmiRsltHistListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiRsltHistListDTO
     * @param loginUser
     * @throws Exception
     */
    public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser);
    /**
     *  total count
     * @author  nhkim8548
     * @version $Id: WorkPmiRsltHistListService.java,v 1.0 2018/10/10 10:32:40 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiRsltHistListDTO
     * @param loginUser
     * @throws Exception
     */
    public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiRsltHistListDTO workPmiRsltHistListDTO, User loginUser);
}
