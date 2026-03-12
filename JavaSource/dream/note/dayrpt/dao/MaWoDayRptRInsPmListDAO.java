package dream.note.dayrpt.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptRInsPmListDTO;

/**
 * 성능점검PMLIST-woList - 작업 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 */
public interface MaWoDayRptRInsPmListDAO extends BaseJdbcDaoSupportIntf
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @return List
     */
    public List findList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User user);
    
    /**
     * input
     * @author  kim21017
     * @version $Id: MaWoDayRptRInsPmListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoDayRptCommonDTO
     * @param maWoDayRptRInsPmListDTO
     * @return int
     */
    public int inputList(MaWoDayRptCommonDTO maWoDayRptCommonDTO, MaWoDayRptRInsPmListDTO maWoDayRptRInsPmListDTO, String key);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaWoDayRptRInsPmListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo);
}