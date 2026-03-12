package dream.work.cal.pmrinsyear.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.cal.pmrinsyear.dto.WorkCalPmFInsCreateDTO;

/**
 * 비행점검 일정생성 POP dao
 * @author  kim21017
 * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface WorkCalPmFInsCreateDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * Create Schedule
     * @author kim21017
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param workCalPmFInsCreateDTO
     * @param id
     * @param pmEventSchedId
     * @param user
     * @return
     */
    public int createEvntSched(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String pmId, String pmEventSchedId, User user);
    
    /**
     * Schedule Relation
     * @author kim21017
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param pmEventSchedId
     * @param pmInsSchedId
     * @return
     */
    public int updatePmInsSchedRlt(String pmEventSchedId, String pmInsSchedId, User user);
    
    /**
     * 특별점검 pmId 조회
     * @author hankyul
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param workCalPmFInsCreateDTO
     * @param pmId
     * @return
     */
    public String findEvntPmId(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String equipId, User user);
    
    /**
     * 사전사후결과레포트 생성여부 조회
     * @author hankyul
     * @version $Id: WorkCalPmFInsCreateDAO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param workCalPmFInsCreateDTO
     * @param pmId
     * @return
     */
    public String findEvntPmCount(WorkCalPmFInsCreateDTO workCalPmFInsCreateDTO, String pmInsSchedId, User user);
}