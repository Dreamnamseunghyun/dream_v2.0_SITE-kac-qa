package dream.part.rpt.mawopthist.dao;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportIntf;
import dream.part.rpt.mawopthist.dto.MaWoPtHistCommonDTO;

/**
 * 부품사용이력 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 */
public interface MaWoPtHistListDAO extends BaseJdbcDaoSupportIntf
{
    public List findList(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User loginUser);
    public String findTotalCount(MaWoPtHistCommonDTO maWoPtHistCommonDTO, User user);
    
    public int reqHdrPtBuy(String ptprlistId, User user);
    public int reqDtlPtBuy(String ptprlistId, String partId, String issueQty, User user);
}
