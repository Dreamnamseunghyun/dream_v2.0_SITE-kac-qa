package dream.asset.loc.run.dao.sqlImpl;

import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.asset.loc.run.dao.MaLineRunPlanDetailDAO;
import dream.asset.loc.run.dto.MaLineRunPlanDetailDTO;

/**
 * 라인가동계획 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="maLineRunPlanDetailDAOTarget"
 * @spring.txbn id="maLineRunPlanDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaLineRunPlanDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaLineRunPlanDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param lnWrkTimeId
     * @return
     */
    public MaLineRunPlanDetailDTO findDetail(String compNo, String lnWrkTimeId)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT																");
        query.append("       x.lnwrktime_id							lnWrkTimeId,			");
        query.append("       x.plant								plantId,				");
        query.append("       dbo.SFAPLANTTODESC(x.comp_no, x.plant) plantDesc,	");
        query.append("       x.wrk_date								wrkDate,				");
        query.append("       x.eqloc_id								lineId,					");
        query.append("       (SELECT a.full_desc											");
        query.append("          FROM TAEQLOC a												");
        query.append("         WHERE a.comp_no = x.comp_no									");
        query.append("           AND a.eqloc_id = x.eqloc_id)		lineDesc,				");
        query.append("       x.dtime								dayRunTime, 			");
        query.append("       x.ntime								nightRunTime,			");
        query.append("       x.etime								evenRunTime,			");
        query.append("       x.remark								remark					");
        query.append("FROM   TALNWRKTIME x													");
        query.append("WHERE  x.comp_no      = '"+compNo+"'									");
        query.append("  AND  x.lnwrktime_id = '"+lnWrkTimeId+"'								");
    
        MaLineRunPlanDetailDTO maLineRunPlanDetailDTO = 
        		(MaLineRunPlanDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaLineRunPlanDetailDTO()));
        
        return maLineRunPlanDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public int insertDetail(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TALNWRKTIME(									");
    	query.append("   comp_no,      lnwrktime_id,    plant,   wrk_date,		");
    	query.append("   eqloc_id,     dtime,           ntime,   etime, remark  ");
    	query.append(")VALUES(							                        ");
    	query.append("	 ?,			   ?,		   ?,		    ?,              ");
    	query.append("	 ?,			   ?,		   ?,		    ?,      ?       ");
    	query.append(")													        ");
    	
    	Object[] objects = new Object[] {
    			maLineRunPlanDetailDTO.getCompNo(),
    			maLineRunPlanDetailDTO.getLnWrkTimeId(),
    			maLineRunPlanDetailDTO.getPlantId(),
    			maLineRunPlanDetailDTO.getWrkDate(),
    			maLineRunPlanDetailDTO.getLineId(),
    			maLineRunPlanDetailDTO.getDayRunTime(),
    			maLineRunPlanDetailDTO.getNightRunTime(),
    			maLineRunPlanDetailDTO.getEvenRunTime(),
    			maLineRunPlanDetailDTO.getRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public int updateDetail(MaLineRunPlanDetailDTO  maLineRunPlanDetailDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TALNWRKTIME SET	            ");
    	query.append("	     plant          = ?,	        ");
        query.append("       wrk_date       = ?,            ");
        query.append("       eqloc_id       = ?,            ");
        query.append("       dtime          = ?,            ");
        query.append("       ntime          = ?,            ");
        query.append("       etime          = ?,            ");
        query.append("       remark         = ?             ");
    	query.append("WHERE  comp_no        = ?	            ");
    	query.append("  AND  lnwrktime_id   = ?	            ");
    	
    	Object[] objects = new Object[] {
                maLineRunPlanDetailDTO.getPlantId(),
                maLineRunPlanDetailDTO.getWrkDate(),
                maLineRunPlanDetailDTO.getLineId(),
                maLineRunPlanDetailDTO.getDayRunTime(),
                maLineRunPlanDetailDTO.getNightRunTime(),
                maLineRunPlanDetailDTO.getEvenRunTime(),
                maLineRunPlanDetailDTO.getRemark(),
                maLineRunPlanDetailDTO.getCompNo(),
                maLineRunPlanDetailDTO.getLnWrkTimeId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * valid check
     * @author 
     * @version $Id:  $
     * @since   1.0
     * 
     * @param maLineRunPlanDetailDTO
     * @return
     */
    public String validLineRunPlan(MaLineRunPlanDetailDTO maLineRunPlanDetailDTO)
    {
        
    	QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT COUNT(*)                                           			");
        query.append("FROM   TALNWRKTIME x                                        			");
        query.append("WHERE  x.comp_no   = '" + maLineRunPlanDetailDTO.getCompNo()   + "'	");
        query.append("  AND  x.plant= '" + maLineRunPlanDetailDTO.getPlantId()+ "'			");
        query.append("  AND  x.wrk_date= '" + maLineRunPlanDetailDTO.getWrkDate()+ "'		");
        query.append("  AND  x.eqloc_id= '" + maLineRunPlanDetailDTO.getLineId()+ "'		");
        
        return QuerySqlBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    
    }
}