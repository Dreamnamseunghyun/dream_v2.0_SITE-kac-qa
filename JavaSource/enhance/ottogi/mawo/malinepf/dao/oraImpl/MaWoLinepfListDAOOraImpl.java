package enhance.ottogi.mawo.malinepf.dao.oraImpl;

import java.util.List;

import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.ottogi.mawo.malinepf.dao.MaWoLinepfListDAO;
import enhance.ottogi.mawo.malinepf.dto.MaWoLinepfCommonDTO;

/**
 * 라인가동내역 - 목록 dao
 * @author  kim21017
 * @version $Id: MaWoLinepfListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maWoLinepfListDAOTarget"
 * @spring.txbn id="maWoLinepfListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoLinepfListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoLinepfListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaWoLinepfListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return List
     */
    public List findWoLinepfList(MaWoLinepfCommonDTO maWoLinepfCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maWoLinepfCommonDTO.getCompNo();
        
        query.append("SELECT							    ");
        query.append("       '' seqNo,					    ");
        query.append("       '' isDelCheck,				    ");
//        query.append("       work_date workDate,			");
        query.getDate("work_date", "workDate,");
        query.append("       SFAPLANTTODESC(comp_no, pop_plant) popPlantDesc,");
        query.append("       (SELECT a.description		    ");
        query.append("        FROM   TADEPT a		        ");
        query.append("        WHERE  a.dept_no = pop_dept_no");
        query.getAndQuery("a.comp_no", compNo);
        query.append("       ) popDeptDesc,		    		");
        query.append("       pop_line_no popLine,			");
        query.append("       plan_time planTime,		    ");
        query.append("       run_time runTime,				");
        query.append("       bm_time bmTime,			 	");  
        query.append("       run_rate runRate,			    ");
        query.append("       bm_cnt bmCnt,				    ");
        query.append("       plan_stime planStime,			");
        query.append("       plan_etime planEtime,			");
        query.append("       is_close isClose,			    ");
        query.append("       poplnrunlist_id poplnrunlistId	");
        query.append("FROM   TAPOPLNRUNLIST					");
        query.append("WHERE  1 = 1							");
        query.append(this.getWhere(maWoLinepfCommonDTO));
        query.append("ORDER by work_date DESC, ord_no       ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaWoLinepfListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maWoLinepfCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoLinepfCommonDTO maWoLinepfCommonDTO)
    {        
        QueryBuffer query = new QueryBuffer();
        
        
      //  List의 한 Row만을 재조회
      if (!"".equals(maWoLinepfCommonDTO.getPoplnrunlistId()))
      {
          query.getAndQuery("poplnrunlist_id", maWoLinepfCommonDTO.getPoplnrunlistId());
          return query.toString();
      }
        
      query.getAndDateQuery("work_date", maWoLinepfCommonDTO.getWorkDateFrom(), maWoLinepfCommonDTO.getWorkDateTo());;
      query.getCodeLikeQuery("(SELECT a.dept_id FROM TADEPT a WHERE a.dept_no = pop_dept_no and a.comp_no = '"+maWoLinepfCommonDTO.getCompNo()+"')", 
    		  "(SELECT a.description FROM   TADEPT a WHERE  a.dept_no = pop_dept_no and a.comp_no ='"+maWoLinepfCommonDTO.getCompNo()+"')", 
    		  maWoLinepfCommonDTO.getPopDeptNo(), maWoLinepfCommonDTO.getPopDeptDesc());
      query.getCodeLikeQuery("pop_plant", "SFAPLANTTODESC(comp_no, pop_plant)", 
    		  maWoLinepfCommonDTO.getPopPlant(), maWoLinepfCommonDTO.getPopPlantDesc());
      
        return query.toString();
    }
}