package dream.work.pmi.func.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pmi.func.dao.WorkPmiFuncUserListDAO;
import dream.work.pmi.func.dto.WorkPmiFuncUserCommonDTO;

/**
 * WorkPmiFuncUser Page - List DAO implements
 * @author hyosung
 * @version $Id: WorkPmiFuncUserListDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiFuncUserListDAOTarget"
 * @spring.txbn id="workPmiFuncUserListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiFuncUserListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiFuncUserListDAO
{
	public List findWorkPmiFuncUserList(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception
	{ 
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT                                                                  			");
		query.append("        ''                                        isDelCheck             			");
		query.append("        ,''                                       seqNo                 			");
		query.append("        ,x.comp_no                                compNo                 			");
		query.append("        ,x.pmifuncuser_id                         pmifuncuserId         			");
		query.append("        ,x.eqctg_id                               eqctgId                 		");
		query.append("        ,x.emp_id                                 empId                 			");
		query.append("        ,(SELECT description                                         				");
		query.append("          FROM   TACDSYSD                                                      	");
		query.append("          WHERE list_type = 'AIRPORT_CODE'   										");
		query.append("          AND cdsysd_no = z.airport_code                                 			");
		query.append("         ) airportDesc        													");
		query.append("        ,z.eqloc_id  								eqlocId 						");
		query.append("        ,z.full_desc 								eqlocDesc                       ");
		query.append("        ,(SELECT                                                          		");
		query.append("                 description enames                                     			");
		query.append("          FROM   TAEQCTG y                                             			");
		query.append("          WHERE  eqctg_lvl_type = 'EQ'                                 			");
		query.append("          AND  ROWNUM = 1                                             			");
		query.append("          START WITH y.eqctg_id = x.eqctg_id                             			");
		query.append("          CONNECT BY PRIOR y.p_eqctg_id = y.eqctg_id                     			");
		query.append("         ) 										eqDesc                          ");
		query.append("        ,(SELECT                                                          		");
		query.append("                 MIN(REV_STRING(SUBSTR(SYS_CONNECT_BY_PATH(REV_STRING(description), '>'), 2))) enames	");
		query.append("          FROM   TAEQCTG y                                             			");
		query.append("          WHERE 1= 1                                                     			");
		query.append("          START WITH y.eqctg_id = x.eqctg_id                             			");
		query.append("          CONNECT BY PRIOR y.p_eqctg_id = y.eqctg_id AND y.eqctg_lvl_type = 'CTG'	");
		query.append("         ) 										eqctgDesc                       ");
		query.append("        ,(SELECT A.emp_name                                              			");
		query.append("        	FROM TAEMP A                                                      		");
		query.append("        	WHERE A.comp_no=x.comp_no                                         		");
		query.append("        	AND A.emp_id=x.emp_id)                  empName             			");
		query.append("        ,x.remark                                 remark           				");
		query.append("FROM TAPMIFUNCUSER x      														");
		query.append("    INNER JOIN TAEDUWORKTABLE y ON x.comp_no = y.comp_no AND x.emp_id = y.emp_id 	");
		query.append("          AND  y.worktable_id = (SELECT b.worktable_id          					");
		query.append("                                 FROM   TADAILYWORKTABLE b                        ");
		query.append("                                 WHERE  1=1                             			");
		query.append("                                 AND    b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')");
		query.append("                                 AND    b.emp_id = x.emp_id             			");
		query.append("                                 AND    b.comp_no = x.comp_no           			");
		query.append("                                ) 												");
		query.append("    INNER JOIN TAEQLOC z ON y.comp_no = z.comp_no AND y.eqloc_id = z.eqloc_id		");
		query.append("WHERE 1=1                                                                 		");

//		query.append("SELECT 																");
//		query.append("        ''                          				isDelCheck			");
//		query.append("        ,''                         				seqNo				");
//		query.append("        ,x.comp_no           						compNo				");
//		query.append("        ,x.pmifuncuser_id      					pmifuncuserId		");
//		query.append("        ,x.eqctg_id                 				eqctgId				");
//		query.append("        ,x.emp_id               					empId				");
//		query.append("        ,(SELECT y.description										");
//		query.append("          FROM   TAEQLOC c INNER JOIN TACDSYSD y 						");
//		query.append("          	ON c.airport_code = y.cdsysd_no							");
//		query.append("          WHERE  c.eqloc_id = x.eqloc_id								");
//		query.append("         ) airportDesc     											");
//		query.append("        ,(SELECT a.eqloc_id                                   		");
//        query.append("        FROM   TAEDUWORKTABLE a                               		");
//        query.append("        WHERE  1=1                                            		");
//        query.append("        AND    a.emp_id = x.emp_id        							");
//        query.append("        AND    a.worktable_id = (SELECT b.worktable_id FROM TADAILYWORKTABLE b        ");
//        query.append("                                 WHERE 1=1        					");
//        query.append("                                 AND   b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')     ");
//        query.append("                                 AND   b.emp_id = x.emp_id        	");
//        query.append("                                 AND   b.comp_no = x.comp_no      	");
//        query.append("                                 )        							");
//        query.append("        ) AS eqlocId              									");
//        query.append("      ,(SELECT b.full_desc                                    		");
//        query.append("        FROM   TAEDUWORKTABLE a INNER JOIN TAEQLOC b          		");
//        query.append("          ON a.comp_no = b.comp_no                            		");
//        query.append("          AND a.eqloc_id = b.eqloc_id                         		");
//        query.append("        WHERE 1=1                                             		");
//        query.append("        AND   a.emp_id = x.emp_id     								");
//        query.append("        AND    a.worktable_id = (SELECT b.worktable_id FROM TADAILYWORKTABLE b        ");
//        query.append("                                 WHERE 1=1        					");
//        query.append("                                 AND   b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')     ");
//        query.append("                                 AND   b.emp_id = x.emp_id        	");
//        query.append("                                 AND   b.comp_no = x.comp_no      	");
//        query.append("                                 )        							");
//        query.append("        ) AS eqlocDesc               								");
//		query.append("        ,(SELECT 														");
//		query.append("                 description enames									");
//		query.append("          FROM   TAEQCTG y											");
//		query.append("          WHERE  eqctg_lvl_type = 'EQ'								");
//		query.append("            AND  ROWNUM = 1											");
//		query.append("          START WITH y.eqctg_id = x.eqctg_id							");
//		query.append("          CONNECT BY PRIOR y.p_eqctg_id = y.eqctg_id					");
//		query.append("         ) eqDesc      												");
//		query.append("        ,(SELECT 														");
//		query.append("                 MIN(REV_STRING(SUBSTR(SYS_CONNECT_BY_PATH(REV_STRING(description), '>'), 2))) enames		");
//		query.append("          FROM   TAEQCTG y											");
//		query.append("          WHERE 1= 1													");
//		query.append("          START WITH y.eqctg_id = x.eqctg_id							");
//		query.append("          CONNECT BY PRIOR y.p_eqctg_id = y.eqctg_id AND y.eqctg_lvl_type = 'CTG' 		");
//		query.append("         ) eqctgDesc    												");
//		query.append("        ,(SELECT A.emp_name 											");
//		query.append("        FROM TAEMP A 													");
//		query.append("        WHERE A.comp_no=x.comp_no										");
//		query.append("        AND A.emp_id=x.emp_id)    				 empName			");
//		query.append("        ,x.remark				    				 remark				");
//		query.append("FROM TAPMIFUNCUSER x													");
//		query.append("WHERE 1=1																");

		query.append(this.getWhere(workPmiFuncUserCommonDTO, user));
		
		query.getOrderByQuery("y.eqloc_id,x.eqctg_id,x.emp_id Desc", workPmiFuncUserCommonDTO.getOrderBy(), workPmiFuncUserCommonDTO.getDirection());
		
		return getJdbcTemplate().queryForList(query.toString(workPmiFuncUserCommonDTO.getIsLoadMaxCount(), workPmiFuncUserCommonDTO.getFirstRow()));
	} 

	private String getWhere(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user)
	{        
		QueryBuffer query = new QueryBuffer();

		query.getStringEqualQuery("x.comp_no", user.getCompNo());
		
		if(!"".equals(workPmiFuncUserCommonDTO.getPmifuncuserId()))
		{
			query.getAndQuery("x.pmifuncuser_id", workPmiFuncUserCommonDTO.getPmifuncuserId());
			return query.toString();
		}
		
		//현장명
		// query.getEqLocLevelQuery("x.eqloc_id", workPmiFuncUserCommonDTO.getFilterEqlocId(), workPmiFuncUserCommonDTO.getFilterEqlocDesc(), user.getCompNo());
		//설비종류
		query.getEqCtgLevelQuery("x.eqctg_id", workPmiFuncUserCommonDTO.getFilterEqctgId(), workPmiFuncUserCommonDTO.getFilterEqctgDesc(), user.getCompNo());
		//담당자
      	query.getCodeLikeQuery("x.emp_id", "(SELECT a.emp_name FROM TAEMP a WHERE a.comp_no=x.comp_no and a.emp_id=x.emp_id)", workPmiFuncUserCommonDTO.getFilterEmpId(),workPmiFuncUserCommonDTO.getFilterEmpName());
		
		if(!"".equals(workPmiFuncUserCommonDTO.getFilterEqlocId()))
		{
			query.append("START WITH z.eqloc_id = '"+workPmiFuncUserCommonDTO.getFilterEqlocId()+"'	");
			query.append("CONNECT BY PRIOR z.eqloc_id = z.p_eqloc_id                                ");
			
//			query.append("AND x.emp_id IN ( SELECT A.emp_id 								");
//			query.append("                    FROM TAEDUWORKTABLE A INNER JOIN TAEQLOC b 	");
//			query.append("                         ON A.comp_no = b.comp_no 				");
//			query.append("                         AND A.eqloc_id = b.eqloc_id  			");
//			query.append("                   WHERE b.comp_no = '"+user.getCompNo()+"' 		");
//			query.append("                   START WITH b.eqloc_id = '"+workPmiFuncUserCommonDTO.getFilterEqlocId()+"' 			");
//			query.append("                   CONNECT BY PRIOR b.eqloc_id = b.p_eqloc_id		");
//			query.append("                 ) 												");
		}
		else if(!"".equals(workPmiFuncUserCommonDTO.getFilterEqlocDesc()))
		{
			query.append("START WITH UPPER(z.full_desc) LIKE UPPER('%"+workPmiFuncUserCommonDTO.getFilterEqlocDesc()+"%')	");
			query.append("CONNECT BY PRIOR z.eqloc_id = z.p_eqloc_id                                     					");
			
//			query.append("AND x.emp_id IN ( SELECT A.emp_id 								");
//			query.append("                    FROM TAEDUWORKTABLE A INNER JOIN TAEQLOC b 	");
//			query.append("                         ON A.comp_no = b.comp_no 				");
//			query.append("                         AND A.eqloc_id = b.eqloc_id  			");
//			query.append("                   WHERE b.comp_no = '"+user.getCompNo()+"' 		");
//			query.append("                   START WITH UPPER(b.full_desc) LIKE UPPER('%"+workPmiFuncUserCommonDTO.getFilterEqlocDesc()+"%')	");
//			query.append("                   CONNECT BY PRIOR b.eqloc_id = b.p_eqloc_id		");
//			query.append("                 ) 												");
		}
		
		return query.toString();
	}

	public int deleteWorkPmiFuncUserList(String id, User user) throws Exception
	{
		QueryBuffer query = new QueryBuffer();
		int rtnValue  = 0;

		query.append("DELETE TAPMIFUNCUSER                      ");
		query.append("WHERE 1=1                                 ");
		query.append("AND comp_no             =        ?        ");
		query.append("AND pmifuncuser_id      =        ?        ");
		Object[] objects = new Object[] {   
				user.getCompNo()
				,id
		};
		rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
		
		return rtnValue;
	}


	public String findTotalCount(WorkPmiFuncUserCommonDTO workPmiFuncUserCommonDTO, User user) throws Exception
	{
		QueryBuffer query = new QueryBuffer();
		query.append("SELECT                        ");
		query.append("      count (1)               ");
		query.append("FROM TAPMIFUNCUSER x      														");
		query.append("    INNER JOIN TAEDUWORKTABLE y ON x.comp_no = y.comp_no AND x.emp_id = y.emp_id 	");
		query.append("          AND  y.worktable_id = (SELECT b.worktable_id          					");
		query.append("                                 FROM   TADAILYWORKTABLE b                        ");
		query.append("                                 WHERE  1=1                             			");
		query.append("                                 AND    b.work_date = TO_CHAR(SYSDATE, 'YYYYMMDD')");
		query.append("                                 AND    b.emp_id = x.emp_id             			");
		query.append("                                 AND    b.comp_no = x.comp_no           			");
		query.append("                                ) 												");
		query.append("    INNER JOIN TAEQLOC z ON y.comp_no = z.comp_no AND y.eqloc_id = z.eqloc_id		");
		query.append("WHERE 1=1                     ");

		query.append(this.getWhere(workPmiFuncUserCommonDTO, user));

		List resultList=  getJdbcTemplate().queryForList(query.toString());
		return QueryBuffer.listToString(resultList);
	}
}