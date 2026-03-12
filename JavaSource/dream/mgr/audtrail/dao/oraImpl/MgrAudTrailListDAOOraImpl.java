package dream.mgr.audtrail.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.audtrail.dao.MgrAudTrailListDAO;
import dream.mgr.audtrail.dto.MgrAudTrailCommonDTO;

/**
 * Audit Trail DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="mgrAudTrailListDAOTarget"
 * @spring.txbn id="mgrAudTrailListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrAudTrailListDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrAudTrailListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: MgrAudTrailListDAO.java,v 1.0 2015/12/02 09:14:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param mgrAudTrailListDTO
     * @return List
     */
    public List findList(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT  								");
        query.append("      '' 					seqNo 		");
        query.append("    , TO_CHAR(TO_DATE(x.update_time,'YYYYMMDDHH24MISS'),'YYYY-MM-DD HH24:MI:SS')   UPDTIME	");
        query.append("    , x.datachangelog_id    TRACELOGID	");
        query.append("    , (SELECT a.emp_name FROM TAEMP a WHERE a.comp_no = x.comp_no AND a.emp_no = x.emp_no) UPDBYDESC		");
        query.append("    , (SELECT a.description FROM TADEPT a WHERE a.comp_no = x.comp_no AND a.dept_no = x.dept_no) DEPTDESC		");
        query.append("    , SFACODE_TO_DESC(x.proc_sub_type, 'PROC_SUB_TYPE', 'SYS', '',  '"+user.getLangId()+"') 	DATACUDTYPEDESC		");
        query.append("	  ,( SELECT							                             								");
        query.append(" 				REGEXP_REPLACE(LISTAGG( c.key_name || ',' ) WITHIN GROUP ( ORDER BY c.key_name), '([^,]+)(,\\1)+', '\\1') 	");
        query.append("         FROM TADATACHANGELOGDTL A  																");
        query.append("            INNER JOIN TADATACHANGELOGDTL b    													");
        query.append("                    ON A.field_id = b.field_id  													");
        query.append("                   AND A.object_dtl_id = b.object_dtl_id  										");
        query.append("            INNER JOIN TALANG c 																	");
        query.append("                    ON c.key_type = A.key_type            										");
        query.append("                   AND c.key_no = A.key_no                 										");
        query.append("                   AND c.lang = '"+user.getLangId()+"' 											");
        query.append("        WHERE 1=1   																				");
        query.append("        	AND 1 = (CASE WHEN NVL(A.field_value,-1) != nvl(b.field_value,-1) THEN 1 ELSE 2 END)	");
        query.append("          AND A.datachangelog_id = x.datachangelog_id                                     		");
        query.append("          AND b.datachangelog_id = x.prev_datachangelog_id              							");
        query.append("     ) 													AS CHANGEPOINTDESC   					");
        query.append("    , x.change_reason    CHANGEREASON																");
        query.append("FROM (SELECT A.* 																					");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 																	");
        query.append("      ) x 																						");
        query.append("WHERE 1=1 							");
        query.append(this.getWhere(mgrAudTrailCommonDTO, user));
        
        query.getOrderByQuery("x.update_time DESC", mgrAudTrailCommonDTO.getOrderBy(), mgrAudTrailCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(mgrAudTrailCommonDTO.getIsLoadMaxCount(), mgrAudTrailCommonDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrAudTrailListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.object_id", mgrAudTrailCommonDTO.getObjectId());
        query.getAndQuery("x.proc_type", mgrAudTrailCommonDTO.getProcType());
        query.getAndQuery("x.proc_sub_type", mgrAudTrailCommonDTO.getProcSubType());
        
        return query.toString();
    }

	public String findTotalCount(MgrAudTrailCommonDTO mgrAudTrailCommonDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                           																	");
        query.append("       COUNT(1)                  																	");
        query.append("FROM (SELECT A.* 																					");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 																	");
        query.append("      ) x 																						");
        query.append("WHERE 1=1 					   																	");
        query.append(this.getWhere(mgrAudTrailCommonDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}