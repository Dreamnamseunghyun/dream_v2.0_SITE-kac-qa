package dream.work.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.work.list.dao.MaWoResultPointListDAO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;
import dream.work.list.dto.MaWoResultPointListDTO;

/**
 * 작업결과 검사항목 목록 dao
 * @author  kim21017
 * @version $Id: MaWoResultPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoResultPointListDAOTarget"
 * @spring.txbn id="maWoResultPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoResultPointListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoResultPointListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoResultPointListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoResultMstrCommonDTO
     * @param maWoResultPointListDTO
     * @param loginUser
     * @return List
     */
    public List findPointList(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPointListDTO maWoResultPointListDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																	");
        query.append("		''					 			seqNo								");
        query.append("		,'' 							isDelCheck							");
        query.append("		,x.wopoint_id woPointId												");
        query.append("		,y.step_num stepNum													");
        query.append("		,(SELECT description												");
        query.append("		    FROM TAEQASMB													");
        query.append("		   WHERE comp_no = y.comp_no										");
        query.append("			 AND eqasmb_id = y.eqasmb_id) eqAsmbDesc						");
        query.append("		,y.check_point 'CHECKPOINT'											");
        query.append("		,y.check_method checkMethod											");
        query.append("		,y.fit_basis fitBasis												");
        query.append("		,dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') checkTypeDesc	");
        query.append("		,dbo.SFACODE_TO_DESC(x.pm_point_rslt_status,'PM_POINT_RSLT_STATUS','SYS','','"+loginUser.getLangId()+"') rsltStatusDesc	");
        query.append("		,x.result_value resultValue											");
        query.append("		,y.check_min checkMin												");
        query.append("		,y.check_basis_val checkBasisVal									");
        query.append("		,y.check_max checkMax												");
        query.append("		,y.uom uom															");
        query.append("		,y.is_active isActive												");
        query.append("		,y.pm_point_id pmPointId											");
        query.append("FROM TAWOPOINT x RIGHT OUTER JOIN TAPMPOINT y								");
        query.append("	ON x.comp_no = y.comp_no												");
        query.append(" AND x.pm_point_id = y.pm_point_id										");
        query.getAndNumKeyQuery("x.wkor_id", maWoResultMstrCommonDTO.getWkOrId());
        query.append("WHERE 1=1																	");
        query.append(this.getWhere(maWoResultMstrCommonDTO,maWoResultPointListDTO,loginUser));
        query.append("ORDER BY y.step_num														");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaWoResultPointListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deletePointList(String id, String compNo)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	String woPointId=id;
    	
    	query.append("DELETE FROM TAWOPOINT							");
    	query.append("WHERE  wopoint_id 		= '"+woPointId+"'	");
    	query.append("  AND  comp_no			= '"+compNo+"'		");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, MaWoResultPointListDTO maWoResultPointListDTO, User loginUser)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.getStringEqualQuery("y.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(maWoResultMstrCommonDTO.getWkOrId())){
    		query.append("AND y.pm_id = (SELECT pm_id 												");
    		query.append("  			   FROM TAWORKORDER											");
        	query.append(" 				  WHERE comp_no = '"+loginUser.getCompNo()+"'				");
        	query.append(" 				  	AND wkor_id = '"+maWoResultMstrCommonDTO.getWkOrId()+"'	");
        	query.append("  			)															");
    	}
    	
    	if (!"".equals(maWoResultPointListDTO.getWoPointId()))
        {
            query.getAndQuery("x.wopoint_id", maWoResultPointListDTO.getWoPointId());
            return query.toString();
        }
    	else if (!"".equals(maWoResultPointListDTO.getPmPointId())) 
    	{
    		query.getAndQuery("y.pm_point_id", maWoResultPointListDTO.getPmPointId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}