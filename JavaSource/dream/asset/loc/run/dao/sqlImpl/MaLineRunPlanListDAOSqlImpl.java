package dream.asset.loc.run.dao.sqlImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.asset.loc.run.dao.MaLineRunPlanListDAO;
import dream.asset.loc.run.dto.MaLineRunPlanCommonDTO;

/**
 * 라인가동계획 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="maLineRunPlanListDAOTarget"
 * @spring.txbn id="maLineRunPlanListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaLineRunPlanListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaLineRunPlanListDAO
{
    /**
     * grid find
     * @author kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanCommonDTO
     * @return List
     */
    public List findList(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer();
       
        query.append("SELECT ''                                       seqNo,				");
        query.append("       ''                                       isDelCheck,			");
        query.append("       x.lnwrktime_id                           lnWrkTimeId,			");
        query.append("       dbo.SFAPLANTTODESC(x.comp_no, x.plant) plantDesc,	");
        query.getDate("x.wrk_date", "wrkDate,");
        query.append("       (SELECT full_desc                                   			");
        query.append("          FROM TAEQLOC                                       			");
        query.append("         WHERE comp_no = x.comp_no									");
        query.append("           AND eqloc_id = x.eqloc_id)           lineDesc,				");
        query.append("       x.dtime dayRunTime,											");
        query.append("       x.ntime nightRunTime,											");
        query.append("       x.etime extraRunTime,											");
        query.append("       x.remark remark												");
        query.append("FROM   TALNWRKTIME x                                                  ");
    	query.append("WHERE  x.comp_no = '"+maLineRunPlanCommonDTO.getCompNo()+"'");
        query.append(this.getWhere(maLineRunPlanCommonDTO));
    	query.append("ORDER  BY x.plant, wrk_date, eqloc_id                                           ");
        
        return getJdbcTemplate().queryForList(query.toString());
    } 
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param maLineRunPlanCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaLineRunPlanCommonDTO maLineRunPlanCommonDTO)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(maLineRunPlanCommonDTO.getLnWrkTimeId()))
        {
            query.getAndQuery("x.lnwrktime_id", maLineRunPlanCommonDTO.getLnWrkTimeId());
            return query.toString();
        }
        //일자
        query.getAndDateQuery("x.wrk_date", maLineRunPlanCommonDTO.getFilterStartWrkDate(), maLineRunPlanCommonDTO.getFilterEndWrkDate());
        // 공장 
        query.getPlantCdQuery("x.plant", maLineRunPlanCommonDTO.getFilterPlantId(), maLineRunPlanCommonDTO.getFilterPlantDesc(), maLineRunPlanCommonDTO.getCompNo());
        
        //라인
        query.getEqLocLevelQuery("x.eqloc_id", maLineRunPlanCommonDTO.getFilterLineId(), maLineRunPlanCommonDTO.getFilterLineDesc(), maLineRunPlanCommonDTO.getCompNo());
        
//      if(!"".equals(maLineRunPlanCommonDTO.getFilterLineId())){
//      	query.getAndQuery("x.eqloc_id", maLineRunPlanCommonDTO.getFilterLineId());
//      }else if(!"".equals(maLineRunPlanCommonDTO.getFilterLineDesc())){
//      	String eqLocDesc = "";
//      	if(maLineRunPlanCommonDTO.getFilterLineDesc().indexOf("=")!= -1){
//      		eqLocDesc = "= '"+maLineRunPlanCommonDTO.getFilterLineDesc()+"'";
//      	}else{
//      		eqLocDesc = "like '%"+maLineRunPlanCommonDTO.getFilterLineDesc()+"%'";
//      	}
//      	
//      	query.append("AND x.eqloc_id IN (SELECT a.eqloc_id			");
//      	query.append("					FROM TAEQLOC a				");
//      	query.append("					WHERE a.comp_no = '"+maLineRunPlanCommonDTO.getCompNo()+"'");
//      	query.append("					AND a.full_desc "+eqLocDesc);
//      	query.append("					AND a.eqloc_lvl_type = 'LVL_3'	");
//      	query.append("					)							");
//      }
        return query.toString();
    }

    /**
     * 삭제
     * @author  ssong
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param id
     * @return
     */
    public int deleteList(String compNo, String id)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TALNWRKTIME                                          ");
        query.append("WHERE  comp_no      = ?                                     ");
        query.append("  AND  lnwrktime_id = ?                                     ");
        
        Object[] objects = new Object[] {   
                compNo,
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}