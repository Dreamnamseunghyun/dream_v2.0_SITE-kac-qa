package dream.work.pmi.list.service;

import java.util.Map;

import common.bean.User;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;
import dream.work.pm.list.dto.MaPmMstrPointDetailDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;

/**
 * 점검작업 - 상세 service
 * 
 * @author kim21017
 * @version $Id: WorkPmiDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since 1.0
 */
public interface WorkPmiDetailService 
{    
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmiDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return
     * @throws Exception
     */
    public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception;
    public WorkPmiDetailDTO findDetailWithPoint(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception;
    public WorkPmiFInsDetailDTO findFRegInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception;
    public WorkPmiFInsDetailDTO findFRstInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user)throws Exception;
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception;
    public int updateFRegInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO) throws Exception;
    public int updateFRstInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO) throws Exception;
    
    public int completeDetail(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiDetailDTO workPmiDetailDTO, User user, Map auditMap) throws Exception;
    
    /**
     * 점검항목 검사
     * @param maWoResultMstrDetailDTO
     * @param user
     * @return
     */
    public String checkPoint(WorkPmiDetailDTO workPmiDetailDTO,User user) throws Exception;
    
    /**
     * 확정 취소
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailService.java,v 1.0 2018/10/03 08:46:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrDetailDTO
     * @param user
     * @return
     */
    public int cancelComplete(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception;
    
    /**
     * 로그인 유저 location, 시설 location 비교
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public String checkEqLoc(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception;

    public void updatePointLastValue(WorkPmiDetailDTO workPmiDetailDTO, User user) throws Exception;
    public void updatePointLastValueByOne(MaPmMstrPointDetailDTO maPmMstrPointDetailDTO, MaPmMstrCommonDTO maPmMstrCommonDTO, User user) throws Exception;
    public String valWorkResultApprStatus(WorkPmiDetailDTO workPmiDetailDTO,User user);
}
