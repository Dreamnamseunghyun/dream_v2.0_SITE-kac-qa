package dream.work.pm.list.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.work.pm.list.dto.MaPmMstrCommonDTO;

/**
 * 검사항목 목록 dao
 * @author  jung7126
 * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 */
public interface MaPmMstrPointListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePointList(String id, String compNo);
    public int deleteStEqPointList(String id, String compNo);
    
    /**
     * input
     * @author  kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysCommonDTO
     * @param rcmSysEqListDTO
     * @return int
     */
    public int inputList(MaPmMstrCommonDTO maPmMstrCommonDTO ,String multiKey);
    
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maPmMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findStdList(MaPmMstrCommonDTO maPmMstrCommonDTO, String compNo);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaPmMstrPointListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int updateCheckData(String pmpointId, String minVal, String maxVal, String lastpmResult, String compNo);

	public int inputStdPointList(MaPmMstrCommonDTO maPmMstrCommonDTO, String string);

	public int inputFinfoList(MaPmMstrCommonDTO maPmMstrCommonDTO, String string);

    public String findTotalCount(MaPmMstrCommonDTO maPmMstrCommonDTO, User loginUser);
}