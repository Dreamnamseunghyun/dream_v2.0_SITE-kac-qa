package dream.work.pmi.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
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
public class WorkPmiPointListDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkPmiPointListDAO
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
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																	");
        query.append("		''					 				isDelCheck						");
        query.append("		,'' 								seqNo							");
        query.append("		,x.pminspoint_id 					pmInsPointId					");
        query.append("		,y.step_num 						stepNum							");
        query.append("		,(SELECT description												");
        query.append("		   FROM TAEQASMB													");
        query.append("		  WHERE comp_no = y.comp_no											");
        query.append("			AND eqasmb_id = y.eqasmb_id)	eqAsmbDesc						");
        query.append("		,y.check_point 						'CHECKPOINT'					");
        query.append("		,y.check_method 					checkMethod						");
        query.append("		,y.fit_basis 						fitBasis						");
        query.append("		,dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') 						checkTypeDesc	");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"') 	rsltStatusDesc	");
        query.append("		,x.result_value 					resultValue						");
        query.append("		,y.check_min 						checkMin						");
        query.append("		,y.check_basis_val 					checkBasisVal					");
        query.append("		,y.check_max 						checkMax						");
        query.append("		,y.uom 								uom								");
        query.append("		,y.is_active 						isActive						");
        query.append("FROM TAPMINSPOINT x RIGHT OUTER JOIN TAPMPOINT y							");
        query.append("	ON x.comp_no = y.comp_no												");
        query.append(" AND x.pm_point_id = y.pm_point_id										");
        query.getAndNumKeyQuery("x.pminslist_id", workPmiCommonDTO.getPminslistId());
        query.append("WHERE 1=1																	");
        query.append(this.getWhere(workPmiCommonDTO,workPmiPointListDTO,loginUser));
        query.append("ORDER BY y.step_num														");
        
        return getJdbcTemplate().queryForList(query.toString());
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
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("DELETE FROM TAPMINSPOINT						");
    	query.append("WHERE  pminslist_id 		= '"+id+"'			");
    	query.append("  AND  comp_no			= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getStringEqualQuery("y.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(workPmiCommonDTO.getPminslistId()))
        {
    		query.append("AND y.pm_id = (SELECT pm_id 													");
    		query.append("				   FROM TAPMINSLIST 											");
    		query.append("				  WHERE comp_no 	 = '"+loginUser.getCompNo()+"'				");
    		query.append("				    AND pminslist_id = '"+workPmiCommonDTO.getPminslistId()+"'	");
    		query.append("				 )																");
        }
    	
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
	public String checkFlyRslt(String equipId, String compNo) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public String findTotalCount(WorkPmiCommonDTO workPmiCommonDTO, WorkPmiPointListDTO workPmiPointListDTO,
			User loginUser) {
		// TODO Auto-generated method stub
		return null;
	}
}