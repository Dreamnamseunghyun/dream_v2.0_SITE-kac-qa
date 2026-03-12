package dream.work.pm.list.dao;

import java.util.List;

import org.apache.commons.collections.map.ListOrderedMap;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;
import dream.work.pm.list.dto.WorkPmiDInsDetailDTO;

/**
 * WorkPmiDIns Page - Detail DAO
 * @author youngjoo38
 * @version $Id: WorkPmiDInsDetailDAO.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 *
 */
public interface WorkPmiDInsDetailDAO extends BaseJdbcDaoSupportIntf       
{
    /**
     * FIND DETAIL
     * @param workPmiDInsCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public WorkPmiDInsDetailDTO findDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception;
    
    /**
     * INSERT DETAIL
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int insertDetail(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception;
    /**
     * UPDATE DETAIL
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     * @throws Exception
     */
    public int updateDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user) throws Exception;
    
    public String checkList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO);
    
    
    // 확정버튼 관련
    public String checkPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO,User user);
    
    public int completeDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO);
    public int completeDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO);
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     */
    public int completeSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO);
    
    /**
     *  SP_PM_UPDATE_LASTCPLT_DATE 프로시져 호출 
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @return
     * @throws Exception
     */
    public int executePmUpdate(WorkPmiDInsDetailDTO workPmiDInsDetailDTO) throws Exception;
    
    /**
     * cancel complete sched
     * @author nhkim8548
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 2018/10/03 11:13:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     */
    public int cancelCompleteSched(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user);
    
    /**
     * cancel complete
     * @author nhkim8548
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 2018/10/03 11:13:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     */
    public int cancelCompleteDetail(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user);
    
    /**
     * cancel complete detail point
     * @author nhkim8548
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 2018/10/03 11:13:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     */
    public int cancelCompleteDetailPoint(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user);
    
    /**
     * level check
     * @author nhkim8548
     * @version $Id: workPmiDInsDetailDAO.java,v 1.0 2018/10/03 23:24:00 nhkim8548 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsDetailDTO
     * @param user
     * @return
     */
    public String checkEqLoc(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user);
    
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

    public List<ListOrderedMap> valWorkResultApprStatus(WorkPmiDInsDetailDTO workPmiDInsDetailDTO, User user);

}
