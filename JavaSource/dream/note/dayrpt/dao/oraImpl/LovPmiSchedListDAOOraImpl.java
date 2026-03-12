package dream.note.dayrpt.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.LovPmiSchedListDAO;
import dream.note.dayrpt.dto.LovPmiSchedListDTO;

/**
 * 점검결과추가 팝업
 * @author  youngjoo38
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="lovPmiSchedListDAOTarget"
 * @spring.txbn id="lovPmiSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovPmiSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovPmiSchedListDAO
{
    /**
     * 검색
     * @author  youngjoo38
     * @version $Id:$
     * @since   1.0
     * 
     * @param lovPmiSchedListDTO
     * @param loginUser
     * @return
     */
    public List findStdCheckPointList(LovPmiSchedListDTO lovPmiSchedListDTO, User user)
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
        query.append(this.getWhere(lovPmiSchedListDTO, user));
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
        query.append("       ,x.pminsdlist_id||'^'||x.pm_type                                  	AS pminsId 			");
        query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= x.wo_type||'_TYPE' AND cdsysd_no=x.pm_type)	AS param   ");
        query.append("FROM   TAPMINSDLIST x INNER JOIN TAPMLST y													");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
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
        query.append("FROM   TAPMPTRLRSLTLIST x INNER JOIN TAPMLST y													");
        query.append("		ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id											");
        query.append("WHERE  1=1                                                                         			");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        
        
//        return getJdbcTemplate().queryForList(query.toString());
        return getJdbcTemplate().queryForList(query.toString(lovPmiSchedListDTO.getIsLoadMaxCount(), lovPmiSchedListDTO.getFirstRow()));

    }

	@Override
	public List findStdCheckPointAcList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap) {
		QueryBuffer query = new QueryBuffer();
        
		query.append("SELECT                                                                                         		");
		query.append("       ''                                                                 AS seqNo             		");
		query.append("       ,''                                                                AS isDelCheck         		");
		query.append("       ,y.description                                                                          		");
		query.append("       ,x.plan_date                                                       AS wkorDate         		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TAEQUIPMENT                                                                     		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND equip_id = x.equip_id)                                       AS equipDesc        		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TADEPT                                                                             		");
		query.append("         WHERE comp_no = y.comp_no                                                             		");
		query.append("         AND dept_id = y.dept_id)                                         AS deptDesc         		");
		query.append("       ,SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       		");
		query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')  AS pmSchedStatus    		");
		query.append("       ,(SELECT emp_name                                                                         		");
		query.append("         FROM TAEMP                                                                             		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND emp_id = x.check_by)                                         AS empDesc	             	");
		query.append("       ,x.pminssched_id ||'^'||'SCHED'                                    AS pminsId             		");
		query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= y.wo_type||'_TYPE' AND cdsysd_no=y.pm_type)    AS param   		");
		query.append("FROM   TAPMINSSCHED x INNER JOIN TAPMLST y                                                        	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                            	");
		query.append("WHERE  1=1       																						");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        query.append("UNION ALL                                                                         					");
        query.append("SELECT                                                                                         		");
		query.append("       ''                                                                 AS seqNo             		");
		query.append("       ,''                                                                AS isDelCheck         		");
		query.append("       ,y.description                                                                          		");
		query.append("       ,x.plan_date                                                       AS wkorDate         		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TAEQUIPMENT                                                                     		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND equip_id = x.equip_id)                                       AS equipDesc        		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TADEPT                                                                             		");
		query.append("         WHERE comp_no = y.comp_no                                                             		");
		query.append("         AND dept_id = y.dept_id)                                         AS deptDesc         		");
		query.append("       ,SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       		");
		query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')  AS pmSchedStatus    		");
		query.append("       ,(SELECT emp_name                                                                         		");
		query.append("         FROM TAEMP                                                                             		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND emp_id = x.check_by)                                         AS empDesc	             	");
		query.append("       ,x.pminsdsched_id ||'^'||'SCHED'                                   AS pminsId             		");
		query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= y.wo_type||'_TYPE' AND cdsysd_no=y.pm_type)    AS param   		");
		query.append("FROM   TAPMINSDSCHED x INNER JOIN TAPMLST y                                                        	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                            	");
		query.append("WHERE  1=1       																						");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        query.append("UNION ALL                                                                         					");
        query.append("SELECT                                                                                         		");
		query.append("       ''                                                                 AS seqNo             		");
		query.append("       ,''                                                                AS isDelCheck         		");
		query.append("       ,y.description                                                                          		");
		query.append("       ,x.plan_date                                                       AS wkorDate         		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TAEQUIPMENT                                                                     		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND equip_id = x.equip_id)                                       AS equipDesc        		");
		query.append("       ,(SELECT description                                                                     		");
		query.append("         FROM TADEPT                                                                             		");
		query.append("         WHERE comp_no = y.comp_no                                                             		");
		query.append("         AND dept_id = y.dept_id)                                         AS deptDesc         		");
		query.append("       ,SFACODE_TO_DESC(y.pm_type,'PMI_TYPE','SYS','','ko')               AS pmTypeDesc       		");
		query.append("       ,SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','ko')  AS pmSchedStatus    		");
		query.append("       ,(SELECT emp_name                                                                         		");
		query.append("         FROM TAEMP                                                                             		");
		query.append("         WHERE comp_no = x.comp_no                                                             		");
		query.append("         AND emp_id = x.check_by)                                         AS empDesc	             	");
		query.append("       ,x.pmptrlsched_id ||'^'||'SCHED'                                   AS pminsId             		");
		query.append("       ,(SELECT param1 FROM TACDSYSD WHERE list_Type= y.wo_type||'_TYPE' AND cdsysd_no=y.pm_type)    AS param   		");
		query.append("FROM   TAPMPTRLSCHED x INNER JOIN TAPMLST y                                                        	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                            	");
		query.append("WHERE  1=1       																						");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        
        conditionMap.clear();
        
//        return getJdbcTemplate().queryForList(query.toString());
        return getJdbcTemplate().queryForList(query.toString(lovPmiSchedListDTO.getIsLoadMaxCount(), lovPmiSchedListDTO.getFirstRow()));

	}
	
	private String getWhere(LovPmiSchedListDTO lovPmiSchedListDTO, User user)
    {
		QueryBuffer query = new QueryBuffer();
		
		query.getAndQuery("x.comp_no", user.getCompNo());
//		query.getCodeLikeQuery("pmsched_status", "SFACODE_TO_DESC(x.pmsched_status,'PMSCHED_STATUS','SYS','','"+user.getCompNo()+"')", lovPmiSchedListDTO.getFilterPmStatus(), lovPmiSchedListDTO.getFilterPmStatusDesc());
        
		query.getAndQuery("y.is_stopeq", lovPmiSchedListDTO.getIsEqStop());
		query.getLikeQuery("pmsched_status", lovPmiSchedListDTO.getFilterPmStatus());
		//부서
        query.getDeptLevelQuery("y.dept_id", lovPmiSchedListDTO.getFilterDeptId(), lovPmiSchedListDTO.getFilterDeptDesc(), user.getCompNo());
        //작업일자
        query.getAndDateQuery("x.plan_date", lovPmiSchedListDTO.getFilterStartDate(), lovPmiSchedListDTO.getFilterEndDate());
        
        if(!"".equals(lovPmiSchedListDTO.getFilterPmNo()))
        {
        	query.append("AND x.pm_id = (SELECT a.pm_id					");
        	query.append("				 FROM 	TAPMLST a				");
        	query.append("				 WHERE 	a.is_last_version = 'Y'	");
        	query.append("				 AND	a.pm_no = '"+lovPmiSchedListDTO.getFilterPmNo()+"'	");
        	query.append("				)								");
        }
        
        //운영중지
        query.getAndQuery("y.pm_type", lovPmiSchedListDTO.getFilterPmTypeId());
        //작업분류
    	query.getSysCdQuery("y.work_kind", lovPmiSchedListDTO.getFilterWorkKindId(), lovPmiSchedListDTO.getFilterWorkKindDesc(), "WORK_KIND", user.getCompNo() ,user.getLangId());
        
    	if("RINS".equals(lovPmiSchedListDTO.getFilterParam1()))
        {
    		query.append("AND y.work_kind IS NULL								");
        }
    	else if(!"".equals(lovPmiSchedListDTO.getFilterParam1()))
        {
    		query.append("AND y.work_kind IN (SELECT cdsysd_no					");
        	query.append("				 		FROM TACDSYSD a					");
        	query.append("				 	   WHERE a.list_type = 'WORK_KIND'	");
        	query.append("				 		 AND a.param1 = '"+lovPmiSchedListDTO.getFilterParam1()+"'	");
        	query.append("					 )									");
        }
    	
    	if(!"".equals(lovPmiSchedListDTO.getFilterEqLocId())||!"".equals(lovPmiSchedListDTO.getFilterEqLocDesc())){
        	query.append("AND x.pm_id IN (SELECT a.pm_id  						");
        	query.append("					FROM TAPMEQUIP a, TAEQUIPMENT b		");
        	query.append("					WHERE a.comp_no = b.comp_no			");
        	query.append("					  AND a.equip_id = b.equip_id		");
        	query.getStringEqualQuery("a.comp_no", user.getCompNo());
        	query.getEqLocLevelQuery("b.eqloc_id", lovPmiSchedListDTO.getFilterEqLocId(), lovPmiSchedListDTO.getFilterEqLocDesc(), user.getCompNo());
            query.append("				  )										");
        }
    	
        return query.toString();
    }

	@Override
	public void mergePmList(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap) 
	{
		String wrkdayrptId = String.valueOf(conditionMap.get("wrkDayRptId"));
		
		QueryBuffer query = new QueryBuffer();

		query.append("MERGE INTO TAWRKDAYRPTPM A                                                        		");
		query.append("USING( SELECT x.comp_no compNo, 															");
		query.append("              ?  wrkDayRptId,                                                    			");
		query.append("              x.pminssched_id pminsId,                                           			");
		query.append("              'SCHED' pmType                                                       		");
		query.append("       FROM TAPMINSSCHED x INNER JOIN TAPMLST y ON x.pm_id = y.pm_id   					");
		query.append("       WHERE 1 = 1																		");
		query.append(this.getWhere(lovPmiSchedListDTO, user));
		query.append("       ) b                                                             					");
		query.append("ON( A.comp_no          = b.compNo                                                 		");
		query.append("    AND A.wrkdayrpt_id = b.wrkDayRptId                                            		");
		query.append("    AND A.pmins_id     = b.pminsId                                                 		");
		query.append("    AND A.pm_type      = b.pmType )                                                 		");
		query.append("WHEN NOT MATCHED THEN                                                             		");
		query.append("    INSERT (comp_no,    wrkdayrptpm_id,    wrkdayrpt_id,    pmins_id,    pm_type)        	");
		query.append("    VALUES (b.compNo, SQAWRKDAYRPTPM_ID.NEXTVAL,  b.wrkDayRptId,  b.pminsId,  b.pmType )  ");


    	
    	Object[] objects = new Object[] {
    			wrkdayrptId
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
	}

	@Override
	public String findTotalCount(LovPmiSchedListDTO lovPmiSchedListDTO, User user, Map<String, String> conditionMap) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT SUM(tot.cnt)  																		");
		query.append("FROM ( 																					");
		query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                    ");   
		query.append("FROM   TAPMINSSCHED x INNER JOIN TAPMLST y                                           		");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        query.append("UNION ALL                                                                         		");
        query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                    ");   
		query.append("FROM   TAPMINSDSCHED x INNER JOIN TAPMLST y                                           	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        query.append("UNION ALL                                                                         		");
        query.append("SELECT                                                                                    ");
		query.append("       COUNT(1) AS cnt                                                                   	");   
		query.append("FROM   TAPMPTRLSCHED x INNER JOIN TAPMLST y                                           	");
		query.append("        ON x.comp_no = y.comp_no AND x.pm_id = y.pm_id                                    ");
		query.append("WHERE  1=1       																			");
        query.append(this.getWhere(lovPmiSchedListDTO, user));
        query.append(") tot 																					");

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}
