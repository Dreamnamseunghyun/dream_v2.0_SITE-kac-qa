package dream.work.pmi.list.dao;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiDetailDTO;
import dream.work.pmi.list.dto.WorkPmiFInsDetailDTO;

/**
 * 점검작업 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkPmiDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface WorkPmiDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @return
     */
    public WorkPmiDetailDTO findDetail(WorkPmiCommonDTO workPmiCommonDTO, User user);
    public WorkPmiDetailDTO findDetailWithPoint(WorkPmiCommonDTO workPmiCommonDTO, User user);
    public WorkPmiFInsDetailDTO findFRegInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user);
    public WorkPmiFInsDetailDTO findFRstInsDetail(WorkPmiCommonDTO workPmiCommonDTO, User user);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int updateDetail(WorkPmiDetailDTO workPmiDetailDTO);
    public int updateFRegInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO);
    public int updateFRstInsDetail(WorkPmiDetailDTO workPmiDetailDTO, WorkPmiFInsDetailDTO workPmiFInsDetailDTO);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeDetail(WorkPmiDetailDTO workPmiDetailDTO);
    
    public String checkPoint(WorkPmiDetailDTO workPmiDetailDTO,User user);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int completeSched(WorkPmiDetailDTO workPmiDetailDTO);
    
    /**
     * update Pm Point Rslt
     * @author kim21017
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     */
    public int updatePmPointRslt(WorkPmiDetailDTO workPmiDetailDTO, String Status);
    
    /**
     *  SP_PM_UPDATE_LASTCPLT_DATE 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @return
     * @throws Exception
     */
    public int executePmUpdate(WorkPmiDetailDTO workPmiDetailDTO) throws Exception;
    
    /**
     * cancel complete
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/03 09:08:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int cancelComplete(WorkPmiDetailDTO workPmiDetailDTO, User user);
    
    /**
     * updqte tapminspoint pmsched status 
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/03 09:08:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int updatePmschedStatus(WorkPmiDetailDTO workPmiDetailDTO, User user);
    
    /**
     * cancel complete sched
     * @author  nhkim8548
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 2018/10/03 09:33:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int cancelCompleteSched(WorkPmiDetailDTO workPmiDetailDTO, User user);
    
    /**
     * equip Location check
     * @author  nhkim8548
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 2018/10/03 23:24:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public String checkEqLoc(WorkPmiDetailDTO workPmiDetailDTO, User user);
    
    /**
     * data Change Log
     * @author hankyul
     * @version $Id: WorkPmiDetailDAO.java,v 1.0 20155/12/02 08:25:47 hankyul Exp $
     * @since   1.0
     * 
     * @param workPmiDetailDTO
     * @param user
     * @return
     */
    public int insertDataChangeLog(String objectId, User user, String dataChangeLogId, String dataCudType, String procType, String procSubType, String changeReason);
    
    public List findDataMap(String objectKey, User user);
    public List findDataDtlMap(String objectKey, User user);
    
    public List findFieldLang(String fileName, User user);
    
    public int insertDataChangeLogDtlHdr(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId);
    public int insertDataChangeLogDtlPoint(String dataChangeLogId, String dataTitle, String fieldLocType, String fieldId, String fieldValue, String currantPage, String dtoName, String objectDtlId);
    public List<ListOrderedMap> valWorkResultApprStatus(WorkPmiDetailDTO workPmiDetailDTO, User user);
}