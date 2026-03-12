package enhance.ottogi.mawo.malinepf.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfDetailDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfDetailDTO;

/**
 * 라인작동내역 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 2015/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maWoLinepfDetailDAOTarget"
 * @spring.txbn id="maWoLinepfDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoLinepfDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoLinepfDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return
     */
    public MaWoLinepfDetailDTO findDetail(MaWoLinepfCommonDTO maWoLinepfCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT							    ");
        query.append("       '' seqNo,					    ");
        query.append("       '' isDelCheck,				    ");
        query.append("       work_date workDate,	        ");
        query.getDate("work_date", "workDateDesc,");
        query.append("       pop_plant plant,		    	");
        query.append("       dbo.SFAPLANTTODESC(comp_no, pop_plant) plantDesc,		    							");
        query.append("       pop_dept_no deptNo,		    ");
//        query.append("       dbo.SFAIDTODESC(pop_dept_no,'', 'DEPT','"+maWoLinepfCommonDTO.getCompNo()+"') popDeptNo,	    ");
        query.append("       (SELECT a.description		    ");
        query.append("        FROM   TADEPT a		        ");
        query.append("        WHERE  a.dept_no = pop_dept_no");
        query.getAndQuery("a.comp_no", maWoLinepfCommonDTO.getCompNo());
        query.append("       ) popDeptNo,		    		");
        query.append("       pop_line_no popLine,		    ");
        query.append("       plan_time planTime,		    ");
        query.append("       run_time runTime,			    ");
        query.append("       bm_time bmTime,			    ");
        query.append("       run_rate runRate,			    ");
        query.append("       bm_cnt bmCnt,				    ");
        query.append("       plan_stime planStime,		    ");
        query.append("       plan_etime planEtime,			");
        query.append("       is_close isClose,			    ");
        query.append("       poplnrunlist_id poplnrunlistId	");
        query.append("FROM   TAPOPLNRUNLIST					");
        query.append("WHERE  1 = 1							");
        query.getAndQuery("poplnrunlist_id", maWoLinepfCommonDTO.getPoplnrunlistId());

        MaWoLinepfDetailDTO maWoLinepfDetailDTO = 
        		(MaWoLinepfDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaWoLinepfDetailDTO()));
        
        return maWoLinepfDetailDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaWoLinepfDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfDetailDTO
     * @return
     */
    public int updateDetail(MaWoLinepfDetailDTO maWoLinepfDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	int rtnValue  = 0;
    	
    	
    	query.append("UPDATE TAPOPLNRUNLIST SET		");
    	query.append("	plan_time			= ?,	");
    	query.append("	run_time			= ?,	");
    	query.append("	bm_time				= ?,	");
    	query.append("	run_rate			= ?,	");
    	query.append("	bm_cnt				= ?,	");
    	query.append("	plan_stime			= ?,	");
    	query.append("	plan_etime			= ?,	");
    	query.append("	is_close			= ?	    ");
    	query.append("WHERE poplnrunlist_id	= ?		");
    	
    	Object[] objects = new Object[] {
    			maWoLinepfDetailDTO.getPlanTime(),
    			maWoLinepfDetailDTO.getRunTime(),
    			maWoLinepfDetailDTO.getBmTime(),
    			maWoLinepfDetailDTO.getRunRate(),
    			maWoLinepfDetailDTO.getBmCnt(),
    			maWoLinepfDetailDTO.getPlanStime(),
    			maWoLinepfDetailDTO.getPlanEtime(),
    			maWoLinepfDetailDTO.getIsClose(),
    			maWoLinepfDetailDTO.getPoplnrunlistId()
    	};
    	
    	rtnValue = getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}