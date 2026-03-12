package dream.work.pm.list.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.comm.revision.dto.CommRevCommonDTO;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 설비종류 - 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 */
public interface MaPmMstrListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @return List
     */
    public List findList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    public List findWorkList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    public List findInsList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    public List findTrList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    public List findCalList(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User user);
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo);
    public int deletePmPart(String id, String compNo);
    public int deletePmPoint(String id, String compNo);
    public int deleteStEqPoint(String id, String compNo);
    public int deletePmEquip(String id, String compNo);
    public int deletePmEventSched(String id, String compNo);
    
    /**
     * copy
     * @author jung7126
     * @version $Id: MaPmMstrListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param commRevCommonDTO
     * @param user
     * @return
     */
    public int insertCopyDetail(CommRevCommonDTO commRevCommonDTO, String eqlocId, User user, boolean revFlag);
    public int insertCopyEquip(String newId, String oldId, User user);
    public int insertCopyEquip(String newId, String oldId, String copyEquipId, User user);
    public int insertCopyEvtSchd(String newId, String oldId, User user);
    public int insertCopyPoint(String newId, String oldId, User user);
    public int insertCopySched(String newId, String oldId, User user);
    public int insertCopyStEqPoint(String newId, String oldId, User user);

    public int deleteQrCode(User loginUser) throws Exception;
    public int insertQrCode(String id, User loginUser);
    public int insertListQrCode(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser);
    
    public int updateRevStatus(String id, String compNo, String revStatus);
    public String findRevHistId(String id, String compNo);
}