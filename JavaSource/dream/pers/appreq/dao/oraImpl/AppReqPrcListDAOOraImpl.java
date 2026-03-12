package dream.pers.appreq.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.pers.appreq.dao.AppReqPrcListDAO;
import dream.pers.appreq.dto.AppReqPrcCommonDTO;

/**
 * 결제요청내역 목록 dao
 * @author  kim21017
 * @version $Id: AppReqPrcListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="appReqPrcListDAOTarget"
 * @spring.txbn id="appReqPrcListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class AppReqPrcListDAOOraImpl extends BaseJdbcDaoSupportOra implements AppReqPrcListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: AppReqPrcListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return List
     */
    public List findApprList(AppReqPrcCommonDTO appReqPrcCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT  												");
        query.append("       '' 							AS seqNo        ");
        query.append("      ,'' 							AS isDelCheck   ");
        query.append("  	,x.req_date						AS reqDate  	");
        query.append("  	,x.apprlist_id 					AS apprNo		");
        query.append("  	,SFACODE_TO_DESC(x.appr_type, 'APPR_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') 		AS apprType 	");
        query.append("  	,SFACODE_TO_DESC(x.appr_status, 'APPR_STATUS', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"') 	AS apprStatus 	");
        query.append("  	,(SELECT a.emp_name            					");
        query.append("      	FROM TAEMP a               					");
        query.append("     	   WHERE a.emp_id = x.req_by)   AS reqBy 		");
        query.append("  	,(SELECT a.description            				");
        query.append("      	FROM TADEPT a               		                ");
        query.append("     	   WHERE a.dept_id = x.object_dept_id )    AS deptDesc  ");
        query.append("		,(SELECT a.description 													");
        query.append("		    FROM TAEQLOC a  												");
        query.append(" 	 	   WHERE a.comp_no = '"+user.getCompNo()+"'		 						");
        query.append(" 		     AND a.eqloc_id  = x.object_eqloc_id  											");
        query.append(" 	 	   )									   AS eqLocDesc 					");
        query.append("       ,(SELECT 																	");
        query.append("                MAX(c.emp_name) KEEP(DENSE_RANK FIRST ORDER BY b.appr_seq DESC)	");
        query.append("         FROM   TAAPPRUSR b 														");
        query.append("             INNER JOIN TAEMP c ON b.appr_by = c.emp_id                     		");
        query.append("         WHERE  1=1                      											");
        query.append("         AND    b.apprlist_id = x.apprlist_id              						");
        query.append("        ) AS apprBy																");
        query.append("  	,x.title  										");
        query.append("  	,x.remark 										");
        query.append("  	,x.object_id 					AS objectId		");
        query.append("  	,x.object_id 					AS appReqNo		");
        query.append("  	,(SELECT param1 FROM TACDSYSD WHERE list_type = 'APPR_TYPE' AND cdsysd_no = x.appr_type) 				AS param1		");
        query.append("  	,(SELECT param2 FROM TACDSYSD WHERE list_type = 'APPR_TYPE' AND cdsysd_no = x.appr_type) 				AS param2		");
        query.append("  	,x.apprlist_id 					AS apprlistId	");
        query.append("FROM  TAAPPRLIST x 									");
        query.append("WHERE 1=1			 									");
        query.append(this.getWhere(appReqPrcCommonDTO, user));
        
        query.getOrderByQuery("x.req_date DESC", appReqPrcCommonDTO.getOrderBy(), appReqPrcCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(appReqPrcCommonDTO.getIsLoadMaxCount(), appReqPrcCommonDTO.getFirstRow()));
    }
   
    public String  findTotalCount(AppReqPrcCommonDTO appReqPrcCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM  TAAPPRLIST x                                        ");
        query.append("WHERE 1 = 1                                               ");
        query.append(this.getWhere(appReqPrcCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: AppReqPrcListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param appReqPrcCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(AppReqPrcCommonDTO appReqPrcCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();

        // 본인이 요청하였거나 결재선에 들어있는 경우만 조회가능
//        query.append("AND EXISTS (SELECT 1           						");
//        query.append("      	    FROM TAAPPRUSR a               			");
//        query.append("     	   	   WHERE a.apprlist_id = x.apprlist_id		");
//        query.append("     	   	     AND a.appr_by = '"+user.getEmpId()+"')	");
//        query.append("OR x.req_by	=	'"+user.getEmpId()+"'				");
        
        // 결재완료만 조회
        query.append("AND x.appr_status = 'C'          					");
        
        if (!"".equals(appReqPrcCommonDTO.getApprlistId()))
        {
            query.getAndQuery("apprlist_id", appReqPrcCommonDTO.getApprlistId());
            return query.toString();
        }
        
        //위치
        /*
        if (!"".equals(appReqPrcCommonDTO.getFilterEqLocId()))
        {
        	query.append("AND EXISTS (SELECT 1															        ");
        	query.append("			    FROM TAEQLOC  c 														");
        	query.append("             START WITH c.eqloc_id = '"+appReqPrcCommonDTO.getFilterEqLocId()+"' 		");
        	query.append("           CONNECT BY PRIOR c.eqloc_id = c.p_eqloc_id  								");
        	query.append("           )                															");
        } else if (!"".equals(appReqPrcCommonDTO.getFilterEqLocDesc())){
        	query.append("AND EXISTS (SELECT 1																					  ");
        	query.append("				FROM TAEQLOC  c 															              ");
        	query.append("             START WITH UPPER(c.full_desc) like UPPER('%"+appReqPrcCommonDTO.getFilterEqLocDesc()+"%')  ");
        	query.append("           CONNECT BY PRIOR c.eqloc_id = c.p_eqloc_id  								                  ");
        	query.append("           )                															                  ");
        }
        */
        query.getEqLocLevelQuery("x.object_eqloc_id", appReqPrcCommonDTO.getFilterEqLocId(), appReqPrcCommonDTO.getFilterEqLocDesc(), user.getCompNo());
        /*
        //부서
        if (!"".equals(appReqPrcCommonDTO.getFilterDeptId()))
        {
        	query.append("AND EXISTS (SELECT 1           					");
            query.append("      	    FROM TAEMP a               			");
            query.append("     	   	   WHERE a.emp_id = x.req_by			");
            query.append("     	   	     AND a.dept_id = '"+appReqPrcCommonDTO.getFilterDeptId()+"')	");
        } else if (!"".equals(appReqPrcCommonDTO.getFilterDeptDesc())){
        	query.append("AND EXISTS (SELECT 1           					");
            query.append("      	    FROM TAEMP a, TADEPT b             	");
            query.append("     	   	   WHERE a.dept_id = b.dept_id			");
            query.append("     	   	   	 AND a.emp_id = x.req_by			");
            query.append("     	   	   	 AND UPPER(a.dept_desc) like UPPER('%"+appReqPrcCommonDTO.getFilterDeptDesc()+"%')	");
            query.append(" 			  )										");
        }*/
        query.getCodeLikeQuery("x.object_dept_id", "(SELECT description FROM TADEPT a WHERE a.comp_no = x.comp_no AND a.dept_id = x.object_dept_id)", appReqPrcCommonDTO.getFilterDeptId(), appReqPrcCommonDTO.getFilterDeptDesc());
        
        // 결재번호
        query.getLikeQuery("x.apprlist_id", appReqPrcCommonDTO.getFilterApprNo());
        // 결재요청번호
        query.getLikeQuery("x.object_id", appReqPrcCommonDTO.getFilterAppReqNo());
        //위치
//        query.getEqLocLevelQuery("h.eqloc_id", appReqPrcCommonDTO.getFilterEqLocId(), appReqPrcCommonDTO.getFilterEqLocDesc(), user.getCompNo());
        //부서
//        query.getCodeLikeQuery("x.dept_id", "(SELECT description FROM TADEPT WHERE comp_no = x.comp_no AND dept_id = x.dept_id)", appReqPrcCommonDTO.getFilterDeptId(), appReqPrcCommonDTO.getFilterDeptDesc());
        // 제목
        query.getLikeQuery("x.title", appReqPrcCommonDTO.getTitle());
        // 내용
        query.getLikeQuery("x.remark", appReqPrcCommonDTO.getRemark());
        // 요청타입
    	query.getSysCdQuery("x.appr_type", appReqPrcCommonDTO.getFilterApprType(), appReqPrcCommonDTO.getFilterApprTypeDesc(), "APPR_TYPE", user.getCompNo(),user.getLangId());
    	// 요청상태
    	query.getSysCdQuery("x.appr_status", appReqPrcCommonDTO.getFilterApprStatus(), appReqPrcCommonDTO.getFilterApprStatusDesc(), "APPR_STATUS", user.getCompNo(),user.getLangId());
    	// 요청자
    	query.getCodeLikeQuery("x.req_by", "(SELECT emp_name FROM TAEMP WHERE comp_no = x.comp_no AND emp_id = x.req_by)", appReqPrcCommonDTO.getFilterApprReqBy(), appReqPrcCommonDTO.getFilterApprReqByDesc());
    	// 요청일자
    	query.getAndDateQuery("x.req_date", appReqPrcCommonDTO.getFilterStartDate(), appReqPrcCommonDTO.getFilterEndDate());

        return query.toString();
    }
}