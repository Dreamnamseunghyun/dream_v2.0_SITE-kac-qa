package enhance.kac.mngins.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsDetailDTO;

/**
 * 관리검사 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 */
public interface WorkMnginsDetailDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @return
     */
    public WorkMnginsDetailDTO findDetail(WorkMnginsCommonDTO workMnginsCommonDTO,User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertDetail(WorkMnginsDetailDTO workMnginsDetailDTO);
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int updateDetail(WorkMnginsDetailDTO workMnginsDetailDTO);
    
    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int confirmDetail(WorkMnginsDetailDTO workMnginsDetailDTO);

    /**
     * detail confirm
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int createDetail(WorkMnginsDetailDTO workMnginsDetailDTO);
    /**
     * detail check
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public String checkDetail(WorkMnginsDetailDTO workMnginsDetailDTO);
    
    public List findEquipList(WorkMnginsDetailDTO workMnginsDetailDTO);
    
    public List findStdList(WorkMnginsDetailDTO workMnginsDetailDTO, String eqCtgId, String workKind);
    
    public String findPmList(WorkMnginsDetailDTO workMnginsDetailDTO, String equipId, String workKind);
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId, String workKind,User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmEquipDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId,String pmEquipId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmPointDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String stwrkId,String pmEquipId, User user);
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int insertPmSchedDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId, String workKind,String schedId,User user);

    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public void mergePmPointDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String stwrkId, String workKind,String pmEquipId,User user);
    
    public int createPmSchedule(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,User user) throws Exception;

    public int createWorkOrder(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,User user) throws Exception;
    
    public int updateMnginsEq(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId,String workKind,String schedId ,String equipId, User user,String firInsDate,String secInsDate,String perfInsDate) throws Exception;
    
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsDetailDTO
     * @return
     */
    public int updatePmDetail(WorkMnginsDetailDTO workMnginsDetailDTO, String pmId, String equipId, String workKind,User user);
}