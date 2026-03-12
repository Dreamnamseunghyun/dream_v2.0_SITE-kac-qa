package dream.asset.loc.time.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.asset.loc.time.dao.MaLineTimeListDAO;
import dream.asset.loc.time.dto.MaLineTimeCommonDTO;

/**
 * 가동시간설정 - 목록 
 * @author  kim21017
 * @version $Id: MaLineTimeListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maLineTimeListDAOTarget"
 * @spring.txbn id="maLineTimeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaLineTimeListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaLineTimeListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaLineTimeListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeCommonDTO
     * @return List
     */
    public List findEqLocList(MaLineTimeCommonDTO maLineTimeCommonDTO,User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT a.*, MIN(a.lvl) OVER(ORDER BY a.ordNo) AS MINLVL FROM (        ");
        query.append("SELECT                                                                ");
        query.append("        x.eqloc_id AS ID,                                             ");
        query.append("        ''                                seqNo,                      ");
        query.append("        x.eqloc_id eqLocId,                                           ");
        query.append("        x.ord_no ordNo,                                               ");
        query.append("        x.p_eqloc_id pEqlocId,                                        ");
        query.append("        x.eqloc_no    eqLocNo,                                        ");
        query.append("        x.description eqLocDesc,                                      ");
        query.append("        x.is_operation isOperation,                                   ");
        query.append("    --  MIN(LEVEL) OVER() AS minLvl,                                  ");
        query.append("        LEVEL      lvl                                                ");
        query.append("FROM    TAEQLOC x                                                     ");
        query.append("WHERE	1=1																");
        query.getStringEqualQuery("comp_no", maLineTimeCommonDTO.getCompNo());
        query.getStringEqualQuery("x.is_operation", "Y");
        query.append(this.getWhere(maLineTimeCommonDTO,user));
        query.append(" START WITH p_eqloc_id = '0'                                      ");
        query.append(" CONNECT BY PRIOR eqloc_id = p_eqloc_id                           ");
        query.append(" ORDER SIBLINGS BY ord_no) a        ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaLineTimeListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maLineTimeCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaLineTimeCommonDTO maLineTimeCommonDTO, User loginUser)
    {        
        QueryBuffer query = new QueryBuffer();
        
        // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(maLineTimeCommonDTO.getEqLocId()))
        {
            query.getAndQuery("x.eqloc_id", maLineTimeCommonDTO.getEqLocId());
            return query.toString();
        }
        
        query.getLikeQuery("x.eqloc_no", maLineTimeCommonDTO.getFilterEqLocNo());
        query.getLikeQuery("x.description", maLineTimeCommonDTO.getFilterEqLocDesc());
        return query.toString();
    }
    
}