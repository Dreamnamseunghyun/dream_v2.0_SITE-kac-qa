package enhance.kac.fins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsDetailDTO;

/**
 * 비행검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface WorkFinsDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsDetailDTO findDetail(WorkFinsCommonDTO workFinsCommonDTO,User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertDetail(WorkFinsDetailDTO workFinsDetailDTO);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int updateDetail(WorkFinsDetailDTO workFinsDetailDTO);
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int confirmDetail(WorkFinsDetailDTO workFinsDetailDTO);

    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int createDetail(WorkFinsDetailDTO workFinsDetailDTO);
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public String checkDetail(WorkFinsDetailDTO workFinsDetailDTO);
    
    public List findEquipList(WorkFinsDetailDTO workFinsDetailDTO);
    
    public List findStdList(WorkFinsDetailDTO workFinsDetailDTO, String eqCtgId, String workKind);
    
    public String findPmList(WorkFinsDetailDTO workFinsDetailDTO, String equipId, String workKind);
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId, String workKind,User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmEquipDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId,String pmEquipId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmPointDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String stwrkId,String pmEquipId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int insertPmSchedDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId, String workKind,String schedId,User user);

    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public void mergePmPointDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String stwrkId, String workKind,String pmEquipId,User user);
    
    public int createPmSchedule(WorkFinsDetailDTO workFinsDetailDTO, String pmId,User user) throws Exception;

    public int createWorkOrder(WorkFinsDetailDTO workFinsDetailDTO, String pmId,User user) throws Exception;
    
    public int updateFinsEq(WorkFinsDetailDTO workFinsDetailDTO, String pmId,String workKind,String schedId ,String equipId, User user) throws Exception;
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsDetailDTO
     * @return
     */
    public int updatePmDetail(WorkFinsDetailDTO workFinsDetailDTO, String pmId, String equipId, String workKind,User user);
}