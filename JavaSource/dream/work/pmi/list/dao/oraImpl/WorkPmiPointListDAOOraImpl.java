package dream.work.pmi.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pmi.list.dao.WorkPmiPointListDAO;
import dream.work.pmi.list.dto.WorkPmiCommonDTO;
import dream.work.pmi.list.dto.WorkPmiPointListDTO;

/**
 * 점검작업 점검 목록 dao
 * @author  kim21017
 * @version $Id: WorkPmiPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workPmiPointListDAOTarget"
 * @spring.txbn id="workPmiPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPointListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkPmiPointListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkPmiPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workPmiCommonDTO
     * @param workPmiPointListDTO
     * @param loginUser
     * @return List
     */
    
    
    public List findPointList(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT																	");
        query.append("		''					 				isDelCheck						");
        query.append("		,'' 								seqNo							");
        query.append("		,x.pminspoint_id 					pmInsPointId					");
        query.append("		,y.step_num 						stepNum							");
        query.append("		,(SELECT description												");
        query.append("		   FROM TAEQASMB													");
        query.append("		  WHERE comp_no = y.comp_no											");
        query.append("			AND eqasmb_id = y.eqasmb_id)	eqAsmbDesc						");
        query.append("		,y.check_point 						CHECKPOINT						");
        query.append("		,y.check_method 					checkMethod						");
        query.append("		,y.fit_basis 						fitBasis						");
        query.append("		,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') 						checkTypeDesc	");
        query.append("		,SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"') 	rsltStatusDesc	");
        query.append("      ,x.pm_point_rslt_status             pmPointRsltStatus               ");
        query.append("      ,x.result_value						rsltResultValue					");
        query.append("      ,y.last_result_value 				lastResultValue					");
        query.append("      ,CASE WHEN x.pmsched_status = 'C' THEN x.result_value ELSE NVL(x.result_value, y.last_result_value) END     resultValue	");
        query.append("		,y.check_min 						checkMin						");
        query.append("		,y.check_basis_val 					checkBasisVal					");
        query.append("		,y.check_max 						checkMax						");
        query.append("		,y.uom 								uom								");
        query.append("      ,(select aa.emp_name from taemp aa inner join tapminslist bb on aa.comp_no = bb.comp_no and aa.emp_id = bb.appr_by WHERE bb.comp_no = x.comp_no and bb.pminslist_id = x.pminslist_id) as apprCompBy    ");
        query.append("      ,(select bb.appr_date from tapminslist bb WHERE bb.comp_no = x.comp_no and bb.pminslist_id = x.pminslist_id) as apprCompDate   ");        
        query.append("		,y.is_active 						isActive						");
        query.append("		,y.pm_point_id	 					pmPointId						");
        query.append("		,x.equip_id	 					    equipId						    ");
        query.append("		,x.pm_id	 					    pmId 						    ");
        query.append("		,z.pm_no	 					    pmNo 						    ");
        query.append("		,x.pm_point_no	 					pmPointNo					    ");
        query.append("FROM TAPMINSPOINT x 														");
        query.append(" 		INNER JOIN TAPMLST z 									            ");
        query.append("         ON x.comp_no = z.comp_no AND x.pm_id = z.pm_id					");
        query.append("			RIGHT OUTER JOIN TAPMPOINT y									");
        query.append("	ON x.comp_no = y.comp_no												");
        query.append(" AND x.pm_point_id = y.pm_point_id										");
        query.append("WHERE 1=1																	");
        query.append(this.getWhere(workPmiCommonDTO,workPmiPointListDTO,loginUser));
        
        query.getOrderByQuery("y.step_num", workPmiPointListDTO.getOrderBy(), workPmiPointListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiPointListDTO.getIsLoadMaxCount(), workPmiPointListDTO.getFirstRow()));
    }
  
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkPmiPointListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePointList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAPMINSPOINT						");
    	query.append("WHERE  pminslist_id 		= '"+id+"'			");
    	query.append("  AND  comp_no			= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    /**
     * check Fly Ins Rslt
     * @author kim21017
     * @version $Id: WorkPmiPointListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public String checkFlyRslt(String equipId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("SELECT pmInsListId  								");
    	query.append("FROM ( 											");
    	query.append("    	SELECT  									");
    	query.append("        		x.PMINSLIST_ID AS pmInsListId    	");
    	query.append("    	FROM TAPMINSSCHED x INNER JOIN tapmlst y ON x.comp_no=y.comp_no AND x.pm_id=y.pm_id ");
    	query.append("    		INNER JOIN TAPMEQUIP z ON y.comp_no=z.comp_no AND y.pm_id = z.pm_id 	");
    	query.append("    	WHERE 1=1 									");
    	query.append("    	AND x.comp_no = '"+ compNo +"' 				");
    	query.append("   	AND z.equip_id = '"+ equipId +"' 			");
    	query.append("   	AND y.work_kind='FPOSINS' 					");
    	query.append("   	AND x.pmsched_status = 'C' 					");
    	query.append("    	ORDER BY X.ACTUAL_DATE DESC  				");
    	query.append("    	) 											");
    	query.append("WHERE ROWNUM =1 									");

    	
    	return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }
    
    private String getWhere(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getStringEqualQuery("y.comp_no", loginUser.getCompNo());
    	query.getAndNumKeyQuery("x.pminslist_id", workPmiCommonDTO.getPminslistId());
        query.getAndQuery("y.is_active", "Y");

        if (!"".equals(workPmiPointListDTO.getPmInsPointId()))
        {
            query.getAndQuery("x.pminspoint_id", workPmiPointListDTO.getPmInsPointId());
            return query.toString();
        } 
    	else if (!"".equals(workPmiPointListDTO.getPmPointId())) 
    	{
    		query.getAndQuery("y.pm_point_id", workPmiPointListDTO.getPmPointId());
            return query.toString();
        }
    	
    	return query.toString();
    }

	@Override
	public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser) {

    	QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                    ");
        query.append("       COUNT(1)                                           ");
        query.append("FROM TAPMINSPOINT x 														");
        query.append(" 		INNER JOIN TAPMLST z 									            ");
        query.append("         ON x.comp_no = z.comp_no AND x.pm_id = z.pm_id					");
        query.append("			RIGHT OUTER JOIN TAPMPOINT y									");
        query.append("	ON x.comp_no = y.comp_no												");
        query.append(" AND x.pm_point_id = y.pm_point_id										");
        query.append("WHERE 1=1																	");
        query.append(this.getWhere(workPmiCommonDTO,workPmiPointListDTO,loginUser));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
	}
}