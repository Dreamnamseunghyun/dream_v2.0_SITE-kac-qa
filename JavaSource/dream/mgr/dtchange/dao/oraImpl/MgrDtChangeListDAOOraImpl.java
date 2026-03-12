package dream.mgr.dtchange.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.mgr.dtchange.dao.MgrDtChangeListDAO;
import dream.mgr.dtchange.dto.MgrDtChangeCommonDTO;

/**
 * Audit Trail DAO
 * @author  youngjoo38
 * @version $Id$
 * @since   1.0
 * @spring.bean id="mgrDtChangeListDAOTarget"
 * @spring.txbn id="mgrDtChangeListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MgrDtChangeListDAOOraImpl extends BaseJdbcDaoSupportOra implements MgrDtChangeListDAO
{
    /**
     * grid find
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrDtChangeListDTO
     * @return List
     */
    public List findList(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 														");
        query.append("       ''                     			AS IsDelCheck 		");
        query.append("     	,''                      			AS seqNo            ");
        query.append("    	,TO_CHAR(TO_DATE(x.update_time,'YYYYMMDDHH24MISS'),'YYYY-MM-DD HH24:MI:SS')   UPDTIME     ");
        query.append("     	,(SELECT full_desc 										");
        query.append("          FROM TAEQLOC 										");
        query.append("         WHERE comp_no = x.comp_no 							");
        query.append("           AND eqloc_id = eq.eqloc_id) 	AS EQLOCDESC 		");
        query.append("     	,eq.description  					AS EQDESC 			");
        query.append("     	,SFACODE_TO_DESC(x.proc_sub_type, 'PROC_SUB_TYPE', 'SYS', '',  '"+user.getLangId()+"')	AS PROCSUBTYPEDESC ");
        query.append("     	,ins.pmDesc                      	AS PMDESC 			");
//        query.append("     	,(SELECT A.key_name 									");
//        query.append("     		FROM TALANG A      									");
//        query.append("     	   WHERE A.lang = '"+user.getLangId()+"'    			");
//        query.append("     	   	 AND A.key_no = y.key_no       						");
//        query.append("     	   	 AND A.key_type = y.key_type)   AS CHANGEPOINTDESC  ");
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
        query.append("        WHERE  1=1   																				");
        query.append("        	AND 1 = (CASE WHEN NVL(A.field_value,-1) != nvl(b.field_value,-1) THEN 1 ELSE 2 END)	");
        query.append("        	AND A.datachangelog_id = x.datachangelog_id 											");
        query.append("        	AND b.datachangelog_id = x.prev_datachangelog_id										");
        query.append("     ) 	AS CHANGEPOINTDESC   																	");
        query.append("     	,x.change_reason           			AS CHANGEREASON 	");
        query.append("     	,(SELECT A.emp_name  									");
        query.append("     		FROM TAEMP A 										");
        query.append("     	   WHERE A.comp_no = x.comp_no 							");
        query.append("     		 AND A.emp_no = x.emp_no) 		AS UPDBYDESC 		");
        query.append("     	,x.object_id                      	AS OBJECTID 		");
        query.append("     	,x.datachangelog_id         		AS DATACHANGELOGID 	");
//        query.append("     	,y.datachangelogdtl_id         		AS DATACHANGELOGDTLID 	");
        query.append("FROM (SELECT A.* 												");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 								");
        query.append("      ) x 													");
//        query.append("    INNER JOIN TADATACHANGELOGDTL y 							");
//        query.append("    		ON x.datachangelog_id = y.datachangelog_id 			");
        query.append("    INNER JOIN ( 												");
        query.append("    SELECT 													");
        query.append("            A.pminslist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,nvl(b.work_kind, 'RINS')   	AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc  			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged 	");
        query.append("     FROM TAPMINSLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no  					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("    UNION ALL 												");
        query.append("    SELECT 													");
        query.append("            A.pminsdlist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,'DINS'   					AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc 			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged	");
        query.append("     FROM TAPMINSDLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("     ) ins 													");
        query.append("          ON  x.object_id = ins.pmInsId 						");
        query.append("          AND X.PROC_SUB_TYPE = ins.workKind 					");
        query.append("     INNER JOIN TAEQUIPMENT eq 								");
        query.append("     		ON ins.compNo = eq.comp_no							");
        query.append("     		AND ins.equipId = eq.equip_id 						");
//        query.append("     INNER JOIN TADATACHANGELOGDTL py                         ");
//        query.append("          ON y.field_id = py.field_id                         ");
//        query.append("          AND y.object_dtl_id = py.object_dtl_id 				");
//        query.append("  		AND x.prev_datachangelog_id = py.datachangelog_id   ");
        query.append("WHERE 1=1                       								");
        query.append(this.getWhere(mgrDtChangeCommonDTO, user));
        query.getOrderByQuery("x.update_time DESC", mgrDtChangeCommonDTO.getOrderBy(), mgrDtChangeCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(mgrDtChangeCommonDTO.getIsLoadMaxCount(), mgrDtChangeCommonDTO.getFirstRow()));

    }
    
    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param mgrDtChangeListDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.append("  AND ins.isDatachanged = 'Y'                										");
        query.append("  AND x.datachangelog_id IN (SELECT y.datachangelog_id 							");
        query.append("                               FROM TADATACHANGELOGDTL y                          ");
        query.append("                               	INNER JOIN TADATACHANGELOGDTL py                ");
        query.append("                                  	ON y.field_id = py.field_id                 ");
        query.append("                                      AND y.object_dtl_id = py.object_dtl_id		");
        query.append("                                      AND 1 = (CASE WHEN NVL(y.field_value,-1) != nvl(py.field_value,-1) THEN 1 ELSE 2 END) ");
        query.append("                              )   												");
        
//      query.append("	AND 1 = (CASE WHEN NVL(y.field_value,-1) != nvl(py.field_value,-1) THEN 1 ELSE 2 END)  ");
        
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.datachangelog_id", mgrDtChangeCommonDTO.getDatachangelogId());
        // 점검항목
        query.getLikeQuery("ins.pmDesc", mgrDtChangeCommonDTO.getFilterPmDesc());
        // 시설
        query.getCodeLikeQuery("eq.equip_id", "eq.description", mgrDtChangeCommonDTO.getFilterEquipId(), mgrDtChangeCommonDTO.getFilterEquipDesc());
        // 시설위치
        query.getEqLocLevelQuery("eq.eqloc_id", mgrDtChangeCommonDTO.getFilterEqlocId(), mgrDtChangeCommonDTO.getFilterEqlocDesc(), user.getCompNo());
        // 점검종류
        query.getSysCdQuery("x.proc_sub_type", mgrDtChangeCommonDTO.getFilterProcSubTypeId(), mgrDtChangeCommonDTO.getFilterProcSubTypeDesc(), "PROC_SUB_TYPE", user.getCompNo(), user.getLangId());
        // 조회기간
        query.getAndDateQuery("substr(x.update_time,1,8)", mgrDtChangeCommonDTO.getFilterFromDate(), mgrDtChangeCommonDTO.getFilterToDate());
        
        // 변경자
//        query.getCodeLikeQuery("x.emp_no", "(SELECT a.emp_name FROM TAEMP a WHERE a.comp_no = x.comp_no AND a.emp_no = x.emp_no)", mgrDtChangeCommonDTO.getFilterUpdById(), mgrDtChangeCommonDTO.getFilterUpdByDesc());
        
        
        return query.toString();
    }

	public String findTotalCount(MgrDtChangeCommonDTO mgrDtChangeCommonDTO, User user) throws Exception 
	{
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                           								");
        query.append("       COUNT(1)                  								");
        query.append("FROM (SELECT A.* 												");
        query.append("            ,lag(A.datachangelog_id) OVER (PARTITION BY A.object_id ORDER BY A.datachangelog_id) AS prev_datachangelog_id 	");
        query.append("        FROM TADATACHANGELOG A 								");
        query.append("      ) x 													");
//        query.append("    INNER JOIN TADATACHANGELOGDTL y 							");
//        query.append("    		ON x.datachangelog_id = y.datachangelog_id 			");
        query.append("    INNER JOIN ( 												");
        query.append("    SELECT 													");
        query.append("            A.pminslist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,nvl(b.work_kind, 'RINS')   	AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc  			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged 	");
        query.append("     FROM TAPMINSLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no  					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("    UNION ALL 												");
        query.append("    SELECT 													");
        query.append("            A.pminsdlist_id 				AS pmInsId 			");
        query.append("            ,b.pm_id        				AS pmId 			");
        query.append("            ,A.equip_id 					AS equipId 			");
        query.append("            ,'DINS'   					AS workKind 		");
        query.append("            ,A.comp_no        			AS compNo 			");
        query.append("            ,b.description      			AS pmDesc 			");
        query.append("            ,NVL(A.is_datachanged, 'N') 	AS isDatachanged	");
        query.append("     FROM TAPMINSDLIST A 										");
        query.append("            INNER JOIN TAPMLST b 								");
        query.append("            		ON A.comp_no = b.comp_no					");
        query.append("            		AND A.pm_id = b.pm_id  						");
        query.append("     ) ins 													");
        query.append("          ON  x.object_id = ins.pmInsId 						");
        query.append("          AND X.PROC_SUB_TYPE = ins.workKind 					");
        query.append("     INNER JOIN TAEQUIPMENT eq 								");
        query.append("     		ON ins.compNo = eq.comp_no							");
        query.append("     		AND ins.equipId = eq.equip_id 						");
//        query.append("     INNER JOIN TADATACHANGELOGDTL py                         ");
//        query.append("          ON y.field_id = py.field_id                         ");
//        query.append("          AND y.object_dtl_id = py.object_dtl_id 				");
//        query.append("  		AND x.prev_datachangelog_id = py.datachangelog_id   ");
        query.append("WHERE 1=1                       								");
        query.append(this.getWhere(mgrDtChangeCommonDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}