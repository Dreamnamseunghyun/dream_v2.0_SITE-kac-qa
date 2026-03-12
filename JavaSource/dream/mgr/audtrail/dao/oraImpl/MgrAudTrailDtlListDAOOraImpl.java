package dream.mgr.audtrail.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.audtrail.dao.MgrAudTrailDtlListDAO;
import dream.mgr.audtrail.dto.MgrAudTrailCommonDTO;
import dream.mgr.audtrail.dto.MgrAudTrailDtlListDTO;

/**
 * MgrAudTrailDtl Page - List DAO implements
 * @author youngjoo38
 * @version $Id: MgrAudTrailDtlListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="mgrAudTrailDtlListDAOTarget"
 * @spring.txbn id="mgrAudTrailDtlListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrAudTrailDtlListDAOOraImpl  extends BaseJdbcDaoSupportOra implements MgrAudTrailDtlListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: mgrAudTrailDtlListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param mgrAudTrailDtlListDTO
     * @return List
     */
    public List findList(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, MgrAudTrailDtlListDTO mgrAudTrailDtlListDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       ''                     seqNo           ");
        query.append("  , x.datachangelogdtl_id 	TRACELOGDTLID	");
        query.append("  , x.datachangelog_id 		TRACELOGID		");
        query.append("  , (SELECT b.key_name FROM TALANG b	        ");
        query.append("      WHERE b.key_type = x.key_type           ");
        query.append("        AND b.key_no = x.key_no			    ");
        query.append("        AND b.lang = '"+user.getLangId()+"' 	");
        query.append("    ) ITEMDESC                                ");
        query.append("  , x.field_id   				FIELDID			");
        query.append("  , x.data_title 				DATATITLE		");
        query.append("  , '"+mgrAudTrailDtlListDTO.getPrevTracelogId()+"'	prevTracelogId 	");
        query.append("  , (SELECT a.field_value FROM TADATACHANGELOGDTL a WHERE a.datachangelog_id = '"+mgrAudTrailDtlListDTO.getPrevTracelogId()+"' AND a.field_id = x.field_id AND A.object_dtl_id = x.object_dtl_id) BEFORECHANGE		");
        query.append("  , x.field_value 			AFTERCHANGE		");
        query.append("FROM TADATACHANGELOGDTL x INNER JOIN TADATACHANGELOG y	");
        query.append("ON x.datachangelog_id = y.datachangelog_id 				");
        query.append("WHERE  1=1                                    ");
        query.append(this.getWhere(mgrAudTrailCommonDTO, mgrAudTrailDtlListDTO, user));        
        
        query.getOrderByQuery("x.datachangelogdtl_id", mgrAudTrailCommonDTO.getOrderBy(), mgrAudTrailCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(mgrAudTrailCommonDTO.getIsLoadMaxCount(), mgrAudTrailCommonDTO.getFirstRow()));

    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param mgrAudTrailDtlListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, MgrAudTrailDtlListDTO mgrAudTrailDtlListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("y.comp_no", user.getCompNo());
        query.getAndQuery("x.datachangelog_id", mgrAudTrailCommonDTO.getTracelogId());
        
        String prevKeyId = mgrAudTrailDtlListDTO.getPrevTracelogId();
        
        if(!"".equals(prevKeyId))
        	query.append("AND 1 = (CASE WHEN NVL(x.field_value,-1) != (SELECT NVL(a.field_value,-1) FROM TADATACHANGELOGDTL a WHERE a.datachangelog_id = '"+prevKeyId+"' AND a.field_id = x.field_id AND A.object_dtl_id = x.object_dtl_id) THEN 1 ELSE 2 END)");
        
        return query.toString();
    }

    public String findTotalCount(MgrAudTrailCommonDTO mgrAudTrailCommonDTO,
            MgrAudTrailDtlListDTO mgrAudTrailDtlListDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("FROM TADATACHANGELOGDTL x INNER JOIN TADATACHANGELOG y	");
        query.append("ON x.datachangelog_id = y.datachangelog_id 				");
        query.append("WHERE  1=1                                    ");
        query.append(this.getWhere(mgrAudTrailCommonDTO, mgrAudTrailDtlListDTO, user));        
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

	@Override
	public String findPrevKeyId(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, User user) {
		
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT 							");
		query.append("    b.datachangelog_id					");
		query.append("FROM (							");
		query.append("    SELECT 						");
		query.append("        row_number() OVER(ORDER BY a.datachangelog_id DESC) 	rno		");
		query.append("      , a.datachangelog_id				");
		query.append("    FROM TADATACHANGELOG a				");
		query.append("    WHERE a.comp_no 	 = ?		");
		query.append("    AND a.datachangelog_id <= ?		");
		query.append("    AND a.object_id    = ? 		");
		query.append(") b								");
		query.append("WHERE b.rno = 2					");

        Object[] objects = new Object[] {
                user.getCompNo()
              , mgrAudTrailCommonDTO.getTracelogId()
              , mgrAudTrailCommonDTO.getObjectId()
        };
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString(), objects));
	}    
}
