package enhance.kac.fins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.fins.dao.WorkFinsListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;

/**
 * 비행검사 dao
 * @author  kim21017
 * @version $Id: WorkFinsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsListDAOTarget"
 * @spring.txbn id="workFinsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkFinsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @return List
     */
    public List findBuyList(WorkFinsCommonDTO workFinsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                   		");
        query.append("       '' AS seqNo                                			");
        query.append("       ,'' AS isDelCheck                           			");
        query.append("       ,x.description finsDesc								");
        query.append("       ,x.aircraft_type finsType								");
        query.append("       ,(SELECT y.description FROM TAEQUIPMENT y WHERE x.comp_no= y.comp_no AND x.equip_id=y.equip_id)  eqDesc		");
        query.append("       ,(SELECT y.full_desc FROM TAEQLOC y WHERE x.comp_no= y.comp_no AND x.eqloc_id=y.eqloc_id)  eqLoc   		");
        query.append("       ,(SELECT user_name                                 	");
        query.append("          FROM TAUSER a                                		");
        query.append("         WHERE a.comp_no = x.comp_no                    		");
        query.append("           AND a.user_id = x.examiner_id) examBy    			");
        query.append("       ,x.start_date examStartDate        					");
        query.append("       ,x.start_time examStartTime        					");
        query.append("       ,x.end_date examEndDate  								");
        query.append("       ,x.end_time examEndTime        						");
        query.append("		 ,SFACODE_TO_DESC(x.finslst_status,'FINSLST_STATUS','SYS','','"+user.getLangId()+"') 			finsStatus	");	
        query.append("       ,x.finslst_id finslstId								");
        query.append("       ,(SELECT y.eqloc_id FROM TAEQLOC y WHERE x.comp_no= y.comp_no AND x.eqloc_id=y.eqloc_id)  eqlocId   		");
        query.append("FROM   TAFINSLST x      										");
        query.append("WHERE  1=1               										");
        query.append(this.getWhere(workFinsCommonDTO, user));
        
        query.getOrderByQuery("x.finslst_id DESC", workFinsCommonDTO.getOrderBy(), workFinsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workFinsCommonDTO.getIsLoadMaxCount(), workFinsCommonDTO.getFirstRow()));
    }
    public String  findTotalCount(WorkFinsCommonDTO workFinsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TAFINSLST x                                             ");
        query.append("WHERE  1=1                                                    ");
        query.append(this.getWhere(workFinsCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkFinsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkFinsCommonDTO workFinsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();
        
        query.getAndQuery("x.comp_no", compNo);
        if (!"".equals(workFinsCommonDTO.getFinslstId()))
        {
            query.getAndQuery("x.finslst_id", workFinsCommonDTO.getFinslstId());
            return query.toString();
        }
        query.getLikeQuery("x.description", workFinsCommonDTO.getFilterFinsDesc());

        query.getLikeQuery("x.aircraft_type", workFinsCommonDTO.getFilterFinsType());
        
        
        query.getAndQuery("x.equip_id", workFinsCommonDTO.getFilterEquipId());
        
//        query.getAndQuery("x.dept_id", workFinsCommonDTO.getFilterDeptId());
        
        if(!(workFinsCommonDTO.getFilterDeptId() == "" || "null".equals(workFinsCommonDTO.getFilterDeptId())))
        {
            query.append("  AND  x.dept_id IN (   SELECT dept_id                                ");
            query.append("                        FROM TADEPT                                   ");
            query.append("                        WHERE 1 = 1                                   ");
            query.getAndQuery("comp_no", user.getCompNo());
            query.append("                        START WITH dept_id  = "+workFinsCommonDTO.getFilterDeptId()+"    ");
            query.append("                        CONNECT BY PRIOR dept_id = p_dept_id          ");
            query.append("                    )                                                 ");
        }
        
        query.getAndQuery("x.eqloc_id", workFinsCommonDTO.getFilterEqLocId());
        
        query.getAndQuery("x.examiner_id", workFinsCommonDTO.getFilterExamBy());
        
        query.getCodeLikeQuery("x.finslst_status", "SFACODE_TO_DESC(x.finslst_status,'FINSLST_STATUS','SYS','','"+user.getLangId()+"')", workFinsCommonDTO.getFilterFinsStatus(), workFinsCommonDTO.getFilterFinsStatusDesc());
        
        if("Y".equals(workFinsCommonDTO.getIsPlanDateModified()))
        {
        	query.append("AND TO_DATE(plan_update_date,'yyyymmdd')  + 4 > sysdate ");
        }
        

        query.getAndDateQuery("x.start_date", workFinsCommonDTO.getFilterStartDate(), workFinsCommonDTO.getFilterEndDate());

        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * s
     * @param id
     * @return
     */
    public int deleteBuy(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAFINSEQLST					");
    	query.append("WHERE 1=1									");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.append("AND finslst_id ='"+id+"'					");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	query = new QueryBuffer();
    	
    	query.append("DELETE FROM TAFINSLST					");
    	query.append("WHERE 1=1									");
    	query.getAndQuery("comp_no", user.getCompNo());
    	query.append("AND finslst_id ='"+id+"'					");
    	
    	rtnValue = this.getJdbcTemplate().update(query.toString());
    	
    	return rtnValue;
    }
}