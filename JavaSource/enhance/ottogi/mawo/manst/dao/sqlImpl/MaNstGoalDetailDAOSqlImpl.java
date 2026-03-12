package enhance.ottogi.mawo.manst.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.ottogi.mawo.manst.dao.MaNstGoalDetailDAO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalCommonDTO;
import enhance.ottogi.mawo.manst.dto.MaNstGoalDetailDTO;

/**
 * 무정지목표율 - 상세
 * 
 * @author kim21017
 * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maNstGoalDetailDAOTarget"
 * @spring.txbn id="maNstGoalDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaNstGoalDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaNstGoalDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eqLocId
     * @param compNo
     * @return
     */
    public MaNstGoalDetailDTO findDetail(MaNstGoalCommonDTO maNstGoalCommonDTO, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT															");
        query.append("		dbo.SFAPLANTTODESC('"+loginUser.getCompNo()+"', x.pop_plant) AS popPlantDesc");
        query.append("      ,x.pop_plant AS popPlantNo                                  ");
        query.append("		,y.plant_rate AS plantRate									");
        query.append("		,(SELECT description FROM TADEPT WHERE dept_no = x.pop_dept_no and comp_no = '"+loginUser.getCompNo()+"') AS popDeptDesc	");
        query.append("      ,x.pop_dept_no AS popDeptNo                                 ");
        query.append("		,y.gw_rate AS gwRate										");
        query.append("		,x.pop_line_no AS popLineNo									");
        query.append("		,y.line_rate AS lineRate									");
        query.append("		,x.m_pop_line_no AS mainLineNo								");
        query.append("		,y.m_line_rate AS mainLineRate								");
        query.append("		,'"+maNstGoalCommonDTO.getYear()+"' AS yyyy					");
        query.append("FROM TAPOPLINE x LEFT OUTER JOIN 									");
        query.append("		(SELECT comp_no, pop_plant, pop_dept_no,pop_line_no,yyyy,	");
        query.append("		m_pop_line_no, plant_rate, gw_rate, line_rate, m_line_rate	");
        query.append("		FROM TAPOPLNRUNRATE											");
        query.append("		WHERE 1=1													");
        query.getAndQuery("comp_no", loginUser.getCompNo());
        query.getAndQuery("yyyy", maNstGoalCommonDTO.getYear());
        query.append("		) y															");
        query.append(" ON x.comp_no = y.comp_no											");
        query.append("AND x.pop_plant = y.pop_plant										");
        query.append("AND x.pop_dept_no = y.pop_dept_no									");
        query.append("AND x.pop_line_no = y.pop_line_no									");
        query.append("AND CASE x.m_pop_line_no WHEN NULL THEN '1' ELSE x.m_pop_line_no END = CASE y.m_pop_line_no WHEN NULL THEN '1' ELSE y.m_pop_line_no END	");
        query.append("WHERE 1=1									");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.pop_plant", maNstGoalCommonDTO.getPopPlantNo());
        query.getAndQuery("x.pop_dept_no", maNstGoalCommonDTO.getPopDeptNo());
        query.getAndQuery("x.pop_line_no", maNstGoalCommonDTO.getPopLineNo());
        query.getAndQuery("x.m_pop_line_no", maNstGoalCommonDTO.getMainLineNo());  
    
        MaNstGoalDetailDTO maNstGoalDetailDTO = 
        		(MaNstGoalDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaNstGoalDetailDTO()));
        
        return maNstGoalDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int insertDetail(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TAPOPLNRUNRATE							");
    	query.append("	(comp_no,		poplnrunrate_id,	pop_line_id,	");
    	query.append("	 yyyy,			t_rate								");
    	query.append("	)	VALUES											");
    	query.append("	(?,				NEXT VALUE FOR SQAPOPLNRUNRATE_ID,	?,		");
    	query.append("	 ?,				?									");
    	query.append("	)													");
    	Object[] objects = new Object[] {
//    			maNstGoalDetailDTO.getCompNo(),
//    			maNstGoalDetailDTO.getPopLineId(),
//    			maNstGoalDetailDTO.getYyyy(),
//    			maNstGoalDetailDTO.getTrate()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int updateDetail(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAPOPLNRUNRATE a											");
    	query.append("USING (SELECT '"+maNstGoalDetailDTO.getPopPlantNo()+"' pop_plant,		");
    	query.append("				'"+maNstGoalDetailDTO.getPopDeptNo()+"' pop_dept_no,	");
//    	query.append("				'"+maNstGoalDetailDTO.getPopLineNo()+"' pop_line_no,	");
    	query.append("				'"+maNstGoalDetailDTO.getMainLineNo()+"' m_pop_line_no,	");
    	query.append("				'"+maNstGoalDetailDTO.getYyyy()+"' yyyy,				");
    	query.append("				'"+maNstGoalDetailDTO.getCompNo()+"' comp_no			");
    	query.append("		) b													");
    	query.append("ON (a.pop_plant = b.pop_plant											");
    	query.append("	 AND a.pop_dept_no = b.pop_dept_no									");
//    	query.append("	 AND a.pop_line_no = b.pop_line_no									");
    	query.append("	 AND ISNULL(a.m_pop_line_no,1) = ISNULL(b.m_pop_line_no,1)          ");
    	query.append("	 AND a.comp_no = b.comp_no											");
    	query.append("	 AND a.yyyy = b.yyyy)												");
    	query.append("WHEN MATCHED THEN 													");
    	query.append("	UPDATE SET a.m_line_rate = ?	                                    ");
//    	query.append("WHEN NOT MATCHED THEN													");
//    	query.append("	INSERT (a.comp_no, a.pop_plant, a.pop_dept_no, a.pop_line_no, a.m_pop_line_no, a.yyyy, a.plant_rate, a.gw_rate, a.line_rate, a.m_line_rate)	");
//    	query.append("	VALUES (?,			?,			?,				?,				?,				?,		?,				?,			?,			?		)	");
    	
    	Object[] objects = new Object[] {
//    			maNstGoalDetailDTO.getPlantRate(),
//    			maNstGoalDetailDTO.getGwRate(),
//    			maNstGoalDetailDTO.getLineRate(),
    			maNstGoalDetailDTO.getMainLineRate()//,
    			
//    			maNstGoalDetailDTO.getCompNo(),
//    			maNstGoalDetailDTO.getPopPlantNo(),
//    			maNstGoalDetailDTO.getPopDeptNo(),
//    			maNstGoalDetailDTO.getPopLineNo(),
//    			maNstGoalDetailDTO.getMainLineNo(),
//    			maNstGoalDetailDTO.getYyyy(),
//    			maNstGoalDetailDTO.getPlantRate(),
//    			maNstGoalDetailDTO.getGwRate(),
//    			maNstGoalDetailDTO.getLineRate(),
//    			maNstGoalDetailDTO.getMainLineRate()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return rtnValue;
    }
    
    public int checkData(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;

        query = new QuerySqlBuffer();

        query.append("SELECT COUNT(1)           ");
        query.append("FROM TAPOPLNRUNRATE x     ");
        query.append("WHERE 1 = 1               ");
        query.getAndQuery("pop_plant", maNstGoalDetailDTO.getPopPlantNo());
        query.getAndQuery("pop_dept_no", maNstGoalDetailDTO.getPopDeptNo());
        query.getAndQuery("pop_line_no", maNstGoalDetailDTO.getPopLineNo());
//        query.getAndQuery("m_pop_line_no", maNstGoalDetailDTO.getMainLineNo());
        query.getAndQuery("yyyy", maNstGoalDetailDTO.getYyyy());
        query.getAndQuery("comp_no", maNstGoalDetailDTO.getCompNo());
        
        rtnValue = getJdbcTemplate().queryForInt(query.toString());
        return rtnValue;
    }
    
    /**
     * 공장 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int plantUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAPOPLNRUNRATE a											");
    	query.append("USING (SELECT '"+maNstGoalDetailDTO.getPopPlantNo()+"' pop_plant,		");
    	query.append("				'"+maNstGoalDetailDTO.getYyyy()+"' yyyy,				");
    	query.append("				'"+maNstGoalDetailDTO.getCompNo()+"' comp_no			");
    	query.append("		) b													");
    	query.append("ON (a.pop_plant = b.pop_plant											");
    	query.append("	 AND a.comp_no = b.comp_no											");
    	query.append("	 AND a.yyyy = b.yyyy)												");
    	query.append("WHEN MATCHED THEN 													");
    	query.append("	UPDATE SET a.plant_rate = ?											");
    	
    	Object[] objects = new Object[] {
    			maNstGoalDetailDTO.getPlantRate()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return rtnValue;
    }
    
    /**
     * 과 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int gwUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAPOPLNRUNRATE a											");
    	query.append("USING (SELECT '"+maNstGoalDetailDTO.getPopPlantNo()+"' pop_plant,		");
    	query.append("				'"+maNstGoalDetailDTO.getPopDeptNo()+"' pop_dept_no,	");
    	query.append("				'"+maNstGoalDetailDTO.getYyyy()+"' yyyy,				");
    	query.append("				'"+maNstGoalDetailDTO.getCompNo()+"' comp_no			");
    	query.append("		) b													");
    	query.append("ON (a.pop_plant = b.pop_plant											");
    	query.append("	 AND a.pop_dept_no = b.pop_dept_no									");
    	query.append("	 AND a.comp_no = b.comp_no											");
    	query.append("	 AND a.yyyy = b.yyyy)												");
    	query.append("WHEN MATCHED THEN 													");
//    	query.append("	UPDATE SET a.plant_rate = ?, a.gw_rate = ?							");
    	query.append("  UPDATE SET a.gw_rate = ?                                            ");
    	
    	Object[] objects = new Object[] {
//    			maNstGoalDetailDTO.getPlantRate(),
    			maNstGoalDetailDTO.getGwRate()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return rtnValue;
    }

    /**
     * 라인 목표율 전체 업데이트
     * @author kim21017
     * @version $Id: MaNstGoalDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maNstGoalDetailDTO
     * @return
     */
    public int lineUpdate(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;

    	query = new QuerySqlBuffer();

    	query.append("MERGE INTO TAPOPLNRUNRATE a											");
    	query.append("USING (SELECT '"+maNstGoalDetailDTO.getPopPlantNo()+"' pop_plant,		");
    	query.append("				'"+maNstGoalDetailDTO.getPopDeptNo()+"' pop_dept_no,	");
    	query.append("				'"+maNstGoalDetailDTO.getPopLineNo()+"' pop_line_no,	");
    	query.append("				'"+maNstGoalDetailDTO.getYyyy()+"' yyyy,				");
    	query.append("				'"+maNstGoalDetailDTO.getCompNo()+"' comp_no			");
    	query.append("		) b													");
    	query.append("ON (a.pop_plant = b.pop_plant											");
    	query.append("	 AND a.pop_dept_no = b.pop_dept_no									");
    	query.append("	 AND a.pop_line_no = b.pop_line_no									");
    	query.append("	 AND a.comp_no = b.comp_no											");
    	query.append("	 AND a.yyyy = b.yyyy)												");
    	query.append("WHEN MATCHED THEN 													");
//    	query.append("	UPDATE SET a.plant_rate = ?, a.gw_rate = ?, a.line_rate = ?			");
    	query.append("  UPDATE SET a.line_rate = ?                                          ");
    	
    	Object[] objects = new Object[] {
//    			maNstGoalDetailDTO.getPlantRate(),
//    			maNstGoalDetailDTO.getGwRate(),
    			maNstGoalDetailDTO.getLineRate()
    	};
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return rtnValue;
    }

    public void copyPopLine(MaNstGoalDetailDTO maNstGoalDetailDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("INSERT INTO TAPOPLNRUNRATE x (x.comp_no, x.pop_plant, x.pop_dept_no, x.pop_line_no, x.m_pop_line_no, yyyy)            ");
        query.append("SELECT y.comp_no, y.pop_plant, y.pop_dept_no, y.pop_line_no, y.m_pop_line_no, ?      ");
        query.append("FROM   TAPOPLINE y        ");
        query.append("WHERE y.comp_no+ y.pop_plant+y.pop_dept_no+y.pop_line_no+?      ");
        query.append("NOT IN (SELECT x.comp_no+ x.pop_plant+x.pop_dept_no+x.pop_line_no+x.yyyy     ");
        query.append("            FROM TAPOPLNRUNRATE x     ");
        query.append("       )     ");

        Object[] objects = new Object[] {
                maNstGoalDetailDTO.getYyyy(),
                maNstGoalDetailDTO.getYyyy()
        };
        
        this.getJdbcTemplate().update(query.toString(),objects);

    }
}