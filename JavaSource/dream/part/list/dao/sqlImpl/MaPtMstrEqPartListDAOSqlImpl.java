package dream.part.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.part.list.dao.MaPtMstrEqPartListDAO;
import dream.part.list.dto.MaPtMstrCommonDTO;

/**
 * 사용설비 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maPtMstrEqPartListDAOTarget"
 * @spring.txbn id="maPtMstrEqPartListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPtMstrEqPartListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPtMstrEqPartListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param maPtMstrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(MaPtMstrCommonDTO maPtMstrCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT											        ");
        query.append("       ''                                      seqNo,		");
        query.append("       ''                                      isDelCheck,");
        query.append("       x.comp_no                               compNo,	");
        query.append("       x.eqpart_id                             eqPartId,  ");
        query.append("       y.description                           equipDesc, ");
        query.append("      (SELECT full_desc FROM TAEQLOC                      ");
        query.append("       WHERE  comp_no  = y.comp_no                        ");
        query.append("         AND  eqloc_id = y.eqloc_id)           eqLocDesc, ");
        query.append("      (SELECT full_desc FROM TAEQCTG                      ");
        query.append("       WHERE  comp_no  = y.comp_no                        ");
        query.append("         AND  eqctg_id = y.eqctg_id)           eqCtgDesc  ");
        query.append("FROM   TAEQPART x, TAEQUIPMENT y                          ");
        query.append("WHERE  x.comp_no  = y.comp_no	                            ");
        query.append("  AND  x.equip_id = y.equip_id	                        ");
        query.append(this.getWhere(maPtMstrCommonDTO,loginUser));
        query.append("ORDER BY x.eqpart_id	                                    ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param eqPartId
     * @param loginUser
     * @return
     */
    public int deleteList(String eqPartId, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TAEQPART                                   ");
    	query.append("WHERE  comp_no   = '"+loginUser.getCompNo()+"'         ");
    	query.append("  AND  eqpart_id = '"+eqPartId+"'			             ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaPtMstrCommonDTO maPtMstrCommonDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	query.getAndQuery("x.part_id", maPtMstrCommonDTO.getPartId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if (!"".equals(maPtMstrCommonDTO.getEqPartId()))
        {
            query.getAndQuery("x.eqpart_id", maPtMstrCommonDTO.getEqPartId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}