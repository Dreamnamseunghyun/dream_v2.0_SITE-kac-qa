package dream.note.dayrpt.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.LovPmiRstListDAO;
import dream.note.dayrpt.dto.LovPmiRstListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovPmiRstListDAOTarget"
 * @spring.txbn id="lovPmiRstListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPmiRstListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovPmiRstListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovPmiRstListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovPmiRstListDTO lovPmiRstListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','ko')       AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pminslist_id||'^'||x.pm_type                                   	AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMINSLIST x INNER JOIN TAPMLST y														");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','ko')       AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmInsdlist_id||'^'||x.pm_type                                 	AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= 'PMI_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMINSDLIST x INNER JOIN TAPMLST y													");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,x.wo_type||'_TYPE','SYS','','ko')       AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmptrlrsltlist_id||'^'||x.pm_type                               AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y												");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        
        return getJdbcTemplate().queryForList(query.toString());
        
    }

	@Override
	public List findStdCheckPointAcList(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pminslist_id||'^'||x.pm_type                                    AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMINSLIST x INNER JOIN TAPMLST y														");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmInsdlist_id||'^'||x.pm_type                                   AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= 'PMI_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMINSDLIST x INNER JOIN TAPMLST y													");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         			");
        query.append("SELECT                                                                         				");
        query.append("       ''                                                           		AS seqNo         	");
        query.append("       ,''                                                           		AS isDelCheck     	");
        query.append("       ,x.description                                                              			");
        query.append("       ,x.wkor_date                                               		AS wkorDate         ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TAEQUIPMENT                                                     				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND equip_id = x.equip_id)                             			AS equipDesc        ");
        query.append("       ,(SELECT description                                                     				");
        query.append("         FROM TADEPT                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                             				");
        query.append("         AND dept_id = x.dept_id)                               			AS deptDesc     	");
        query.append("       ,SFACODE_TO_DESC(x.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       ");
        query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')	AS pmSchedStatus	");
        query.append("       ,(SELECT emp_name                                                         				");
        query.append("         FROM TAEMP                                                             				");
        query.append("         WHERE comp_no = x.comp_no                                                 			");
        query.append("         AND emp_id = x.emp_id)                                    		AS empDesc 			");
        query.append("       ,x.pmptrlrsltlist_id||'^'||x.pm_type                               AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y												");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        
        conditionMap.clear();
        
//        return getJdbcTemplate().queryForList(query.toString());
        return getJdbcTemplate().queryForList(query.toString(lovPmiRstListDTO.getIsLoadMaxCount(), lovPmiRstListDTO.getFirstRow()));

	}
	
	private String getWhere(LovPmiRstListDTO lovPmiRstListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("x.comp_no", user.getCompNo());
		query.getCodeLikeQuery("pmsched_status", "SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getCompNo()+"')", lovPmiRstListDTO.getFilterPmStatus(), lovPmiRstListDTO.getFilterPmStatusDesc());
        //부서
        query.getDeptLevelQuery("x.dept_id", lovPmiRstListDTO.getFilterDeptId(), lovPmiRstListDTO.getFilterDeptDesc(), user.getCompNo());
        //작업일자
        query.getAndDateQuery("x.wkor_date", lovPmiRstListDTO.getFilterStartDate(), lovPmiRstListDTO.getFilterEndDate());
        
        query.getAndQuery("y.is_stopeq", lovPmiRstListDTO.getIsEqStop());
        
        if(!"".equals(lovPmiRstListDTO.getFilterPmNo()))
        {
        	query.append("AND x.pm_id = (SELECT a.pm_id					");
        	query.append("				 FROM 	TAPMLST a				");
        	query.append("				 WHERE 	a.is_last_version = 'Y'	");
        	query.append("				 AND	a.pm_no = '"+lovPmiRstListDTO.getFilterPmNo()+"'	");
        	query.append("				)								");
        }
        
        //운영중지
        query.getAndQuery("x.pm_type", lovPmiRstListDTO.getFilterPmTypeId());
        //작업분류
    	query.getSysCdQuery("y.work_kind", lovPmiRstListDTO.getFilterWorkKindId(), lovPmiRstListDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo() ,user.getLangId());
        
    	if("RINS".equals(lovPmiRstListDTO.getFilterParam1()))
        {
    		query.append("AND y.work_kind IS NULL								");
        }
    	else if(!"".equals(lovPmiRstListDTO.getFilterParam1()))
        {
    		query.append("AND y.work_kind IN (SELECT cdsysd_no					");
        	query.append("				 		FROM TACDSYSD a					");
        	query.append("				 	   WHERE a.list_type = 'WORK_KIND'	");
        	query.append("				 		 AND a.param1 = '"+lovPmiRstListDTO.getFilterParam1()+"'	");
        	query.append("					 )									");
        }
    	
    	if(!"".equals(lovPmiRstListDTO.getFilterEqLocId())||!"".equals(lovPmiRstListDTO.getFilterEqLocDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("b.eqloc_id", lovPmiRstListDTO.getFilterEqLocId(), lovPmiRstListDTO.getFilterEqLocDesc(), user.getCompNo());
            query.append("				  )										");
        }
    	
        return query.toString();
    }

	@Override
	public void mergePmList(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap) 
	{
		String wrkdayrptId = String.valueOf(conditionMap.get("wrkDayRptId"));
		
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAWRKDAYRPTPM A                                                        		");
		query.append("USING( 						 															");
		query.append("		 SELECT x.comp_no 	compNo 															");
		query.append("              ,?  wrkDayRptId                                                    			");
		query.append("              ,x.pminslist_id pminsId                                            			");
		query.append("              ,x.pm_type pmType                                                      		");
		query.append("       FROM TAPMINSLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id   					");
		query.append("       WHERE 1 = 1																		");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append("		 UNION All				 															");
		query.append("		 SELECT x.comp_no compNo 															");
		query.append("              ,?  wrkDayRptId                                                    			");
		query.append("              ,x.pminsdlist_id pminsId                                            		");
		query.append("              ,x.pm_type pmType                                                       	");
		query.append("       FROM TAPMINSDLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id   					");
		query.append("       WHERE 1 = 1																		");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append("		 UNION All				 															");
		query.append("		 SELECT x.comp_no compNo 															");
		query.append("              ,?  wrkDayRptId                                                    			");
		query.append("              ,x.pmptrlrsltlist_id pminsId                                            	");
		query.append("              ,x.pm_type pmType                                                       	");
		query.append("       FROM TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id   				");
		query.append("       WHERE 1 = 1																		");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append("       ) b                                                             					");
		query.append("ON( A.comp_no          = b.compNo                                                 		");
		query.append("    AND A.wrkdayrpt_id = b.wrkDayRptId                                            		");
		query.append("    AND A.pmins_id     = b.pminsId                                                 		");
		query.append("    AND A.pm_type      = b.pmType )                                                 		");
		query.append("WHEN NOT MATCHED THEN                                                             		");
		query.append("    INSERT (comp_no,    wrkdayrptpm_id,    wrkdayrpt_id,    pmins_id,    pm_type)        	");
		query.append("    VALUES (b.compNo, SQAWRKDAYRPTPM_ID.NEXTVAL,  b.wrkDayRptId,  b.pminsId,  b.pmType )  ");
		
		/*query.append("INSERT INTO TAWRKDAYRPTPM (													");
		query.append("	SELECT A.compNo																");
		query.append("       , SQAWRKDAYRPTPM_ID.NEXTVAL 											");
		query.append("       , A.wrkDayRptId														");
		query.append("       , A.pmInsId															");
		query.append("       , A.pmType 															");
		query.append("	  FROM (                                  									");
		query.append("			SELECT x.comp_no			compNo                              	");
		query.append(" 				 , ?  					wrkDayRptId                         	");
		query.append(" 				 , x.pminslist_id 		pminsId                             	");
		query.append(" 				 , x.pm_type 			pmType                              	");
		query.append(" 		  	  FROM TAPMINSLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id		");
		query.append(" 		   	 WHERE 1 = 1														");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append(" 			 UNION ALL															");
		query.append("      	SELECT x.comp_no			compNo                              	");
		query.append("          	 , ?  					wrkDayRptId                         	");
		query.append("          	 , x.pminsdlist_id 		pminsId                             	");
		query.append("          	 , x.pm_type 			pmType                              	");
		query.append("         	  FROM TAPMINSDLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id  	");
		query.append("       	 WHERE 1 = 1 														");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append("			 UNION ALL                                                      	");
		query.append("      	SELECT x.comp_no 			compNo                              	");
		query.append("          	 , ?  					wrkDayRptId                         	");
		query.append("          	 , x.pmptrlrsltlist_id 	pminsId                             	");
		query.append("          	 , x.pm_type 			pmType                              	");
		query.append("        	  FROM TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id	");
		query.append("       	 WHERE 1 = 1														");
		query.append(this.getWhere(lovPmiRstListDTO, user));
		query.append("	 	   ) A																	");
		query.append("	)																			");*/
    	
    	Object[] objects = new Object[] {
    			 wrkdayrptId
    		   , wrkdayrptId
    		   , wrkdayrptId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public String findTotalCount(LovPmiRstListDTO lovPmiRstListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT SUM(tot.cnt)  																		");
		query.append("FROM ( 																					");
		query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                   	");   
		query.append("FROM   TAPMINSLIST x INNER JOIN TAPMLST y                                           		");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         		");
        query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                   	");   
		query.append("FROM   TAPMINSDLIST x INNER JOIN TAPMLST y                                           		");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append("UNION ALL                                                                         		");
        query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                   	");   
		query.append("FROM   TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y                                           	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiRstListDTO, user));
        query.append(") tot 																					");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}
