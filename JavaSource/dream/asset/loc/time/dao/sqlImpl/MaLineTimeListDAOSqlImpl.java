package dream.asset.loc.time.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class MaLineTimeListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaLineTimeListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT a.*, MIN(a.lvl) OVER(ORDER BY a.ordNo) AS MINLVL FROM (        ");
        query.append("SELECT                                                                ");
        query.append("        x.eqloc_id AS ID,                                             ");
        query.append("        ''                                SEQNO,                      ");
        query.append("        x.eqloc_id EQLOCID,                                           ");
        query.append("        x.ord_no ORDNO,                                               ");
        query.append("        x.p_eqloc_id PEQLOCID,                                        ");
        query.append("        x.eqloc_no    EQLOCNO,                                        ");
        query.append("        x.description EQLOCDESC,                                      ");
        query.append("        x.is_operation ISOPERATION,                                   ");
        query.append("    --  MIN(y.lvl) OVER() AS MINLVL,                                  ");
        query.append("        y.lvl      LVL                                                ");
        query.append("FROM    TAEQLOC x                                                     ");
        query.append("		  ,(SELECT * FROM dbo.SFAEQLOC_ALL('"+maLineTimeCommonDTO.getCompNo()+"','0')) y	");
        query.append("WHERE	x.eqloc_id = y.eqloc_id											");
        query.getStringEqualQuery("x.comp_no", maLineTimeCommonDTO.getCompNo());
        query.getStringEqualQuery("x.is_operation", "Y");
        query.append(this.getWhere(maLineTimeCommonDTO,user));
        query.append(" ) a        ");
        query.append(" ORDER BY ISNULL(a.ORDNO, '99999999')       							");
        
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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