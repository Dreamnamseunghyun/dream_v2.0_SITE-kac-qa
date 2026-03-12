package enhance.ottogi.mawo.manst.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import enhance.ottogi.mawo.manst.dao.MaNstGoalListDAO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;

/**
 * 무정지목표율 - 목록 
 * @author  kim21017
 * @version $Id: MaNstGoalListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maNstGoalListDAOTarget"
 * @spring.txbn id="maNstGoalListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaNstGoalListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaNstGoalListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaNstGoalListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalCommonDTO
     * @return List
     */
    public List findNstGoalList(MaNstGoalCommonDTO maNstGoalCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("SELECT															");
        query.append("		''										AS seqNo			");
        query.append("		,''										AS isDelCheck		");
        query.append("		,'"+maNstGoalCommonDTO.getFilterYyyy()+"' AS year			");
        query.append("		,dbo.SFAPLANTTODESC('"+maNstGoalCommonDTO.getCompNo()+"', x.pop_plant) as popPlantNo	");
        query.append("		,y.plant_rate AS plantRate									");
        query.append("		,(SELECT description FROM TADEPT WHERE dept_no = x.pop_dept_no and comp_no = '"+maNstGoalCommonDTO.getCompNo()+"') AS popDeptNo	");
        query.append("		,y.gw_rate AS gwRate										");
        query.append("		,x.pop_line_no AS popLineNo									");
        query.append("		,y.line_rate AS lineRate									");
        query.append("		,x.m_pop_line_no AS mainLineNo								");
        query.append("		,y.m_line_rate AS mainLineRate								");
        query.append("      ,x.pop_plant as popPlantCode                                ");
        query.append("      ,x.pop_dept_no as popDeptCode                               ");
        query.append("FROM TAPOPLINE x LEFT OUTER JOIN									");
        query.append("		(SELECT comp_no, pop_plant, pop_dept_no,pop_line_no,		");
        query.append("		m_pop_line_no, plant_rate, gw_rate, line_rate, m_line_rate	");
        query.append("		FROM TAPOPLNRUNRATE											");
        query.append("		WHERE 1=1													");
        query.getAndQuery("comp_no", maNstGoalCommonDTO.getCompNo());
        query.getAndQuery("yyyy", maNstGoalCommonDTO.getFilterYyyy());
        query.append("		) y															");
        query.append(" ON x.comp_no = y.comp_no									");
        query.append("AND x.pop_plant = y.pop_plant									");
        query.append("AND x.pop_dept_no = y.pop_dept_no								");
        query.append("AND x.pop_line_no = y.pop_line_no								");
        query.append("AND CASE x.m_pop_line_no WHEN NULL THEN '1' ELSE x.m_pop_line_no END = CASE y.m_pop_line_no WHEN NULL THEN '1' ELSE y.m_pop_line_no END	");
        query.append("WHERE 1=1									");

        query.append(this.getWhere(maNstGoalCommonDTO));
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaNstGoalListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaNstGoalCommonDTO maNstGoalCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.getAndQuery("x.comp_no", maNstGoalCommonDTO.getCompNo());
        // List의 한 Row만을 재조회
        if (!"".equals(maNstGoalCommonDTO.getPopPlantNo())
        	&&!"".equals(maNstGoalCommonDTO.getPopDeptNo())
        	&&!"".equals(maNstGoalCommonDTO.getPopLineNo())
        	&&!"".equals(maNstGoalCommonDTO.getMainLineNo()))
        {
            query.getAndQuery("x.pop_plant", maNstGoalCommonDTO.getPopPlantNo());
            query.getAndQuery("x.pop_dept_no", maNstGoalCommonDTO.getPopDeptNo());
            query.getAndQuery("x.pop_line_no", maNstGoalCommonDTO.getPopLineNo());
            query.getAndQuery("x.m_pop_line_no", maNstGoalCommonDTO.getMainLineNo());
            return query.toString();
        }
        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaNstGoalListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param maNstGoalCommonDTO
     * @return
     */
    public int deleteNstGoal(String id, MaNstGoalCommonDTO maNstGoalCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
//    	String popLineId = id;
//    	String compNo = maNstGoalCommonDTO.getCompNo();
//    	
//    	query.append("DELETE FROM TAPOPLINE					");
//    	query.append("WHERE pop_line_id = '"+popLineId+"'	");
//    	query.append("  AND comp_no	 = '"+compNo+"'			");
//    	rtnValue = this.getJdbcTemplate().update(query.toString());
//
//    	query = new QuerySqlBuffer();
//    	query.append("DELETE FROM TAPOPLNRUNRATE			");
//    	query.append("WHERE pop_line_id = '"+popLineId+"'	");
//    	query.append("  AND comp_no	 = '"+compNo+"'			");
//    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}