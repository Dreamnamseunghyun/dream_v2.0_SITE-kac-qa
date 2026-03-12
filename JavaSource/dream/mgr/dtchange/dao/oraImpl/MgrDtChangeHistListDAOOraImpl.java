package dream.mgr.dtchange.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.dtchange.dao.MgrDtChangeHistListDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;
import dream.mgr.dtchange.dto.MgrDtChangeHistListDTO;

/**
 * MgrDtChangeHist Page - List DAO implements
 * @author youngjoo38
 * @version $Id: MgrDtChangeHistListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="mgrDtChangeHistListDAOTarget"
 * @spring.txbn id="mgrDtChangeHistListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrDtChangeHistListDAOOraImpl  extends BaseJdbcDaoSupportOra implements MgrDtChangeHistListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: mgrDtChangeHistListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param mgrDtChangeHistListDTO
     * @return List
     */
    public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                 									");
        query.append("       ''                         AS isDelCheck 											");
        query.append("    	,''                         AS seqNo 												");
//        query.append("    	,TO_CHAR(TO_DATE(y.update_time,'YYYYMMDDHH24MISS'),'YYYY-MM-DD HH24:MI:SS') AS UPDTIME	");
        query.append("      ,x.data_title    			AS dataTitle											");
        query.append("    	,(SELECT A.key_name                                      							");
        query.append("          FROM TALANG A                                           						");
        query.append("         WHERE A.lang = '"+user.getLangId()+"'											");
        query.append("           AND A.key_no = x.key_no                                						");
        query.append("           AND A.key_type = x.key_type)   AS CHANGEPOINTDESC  							");
        query.append("		,py.field_value                     AS BEFOREVALUE 									");
        query.append("  	,x.field_value                 		AS AFTERVALUE         							");
        query.append("	FROM TADATACHANGELOGDTL x  																");
        query.append("		INNER JOIN (SELECT A.* 																");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 															");
        query.append("      ) y 																				");
        query.append("            ON x.datachangelog_id = y.datachangelog_id 									");
        query.append(" 		INNER JOIN TADATACHANGELOGDTL py                          							");
        query.append("            ON x.field_id = py.field_id                          							");
        query.append("            AND x.object_dtl_id = py.object_dtl_id                  						");
        query.append("            AND y.prev_datachangelog_id = py.datachangelog_id     						");
        query.append(" WHERE 1=1        																		");
        query.append(this.getWhere(mgrDtChangeCommonDTO, mgrDtChangeHistListDTO, user));        
        
        query.getOrderByQuery("y.update_time desc", mgrDtChangeCommonDTO.getOrderBy(), mgrDtChangeCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(mgrDtChangeCommonDTO.getIsLoadMaxCount(), mgrDtChangeCommonDTO.getFirstRow()));

    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param mgrDtChangeHistListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.append("AND 1 = (CASE WHEN NVL(x.field_value,-1) != nvl(py.field_value,-1) THEN 1 ELSE 2 END) 	");
        
        query.getStringEqualQuery("y.comp_no", user.getCompNo());
        query.getAndQuery("x.datachangelog_id", mgrDtChangeCommonDTO.getDatachangelogId());
        
        return query.toString();
    }

    public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO,
            MgrDtChangeHistListDTO mgrDtChangeHistListDTO, User user) throws Exception 
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("       COUNT(1)                               ");
        query.append("	FROM TADATACHANGELOGDTL x  																");
        query.append("		INNER JOIN (SELECT A.* 																");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 															");
        query.append("      ) y 																				");
        query.append("            ON x.datachangelog_id = y.datachangelog_id 									");
        query.append(" 		INNER JOIN TADATACHANGELOGDTL py                          							");
        query.append("            ON x.field_id = py.field_id                          							");
        query.append("            AND x.object_dtl_id = py.object_dtl_id                  						");
        query.append("            AND y.prev_datachangelog_id = py.datachangelog_id     						");
        query.append(" WHERE 1=1        																		");
        query.append(this.getWhere(mgrDtChangeCommonDTO, mgrDtChangeHistListDTO, user));        
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}
