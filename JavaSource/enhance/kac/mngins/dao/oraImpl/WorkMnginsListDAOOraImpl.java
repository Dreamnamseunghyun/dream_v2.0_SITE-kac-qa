package enhance.kac.mngins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.mngins.dao.WorkMnginsListDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;

/**
 * 관리검사 dao
 * @author  kim21017
 * @version $Id: WorkMnginsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMnginsListDAOTarget"
 * @spring.txbn id="workMnginsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMnginsListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMnginsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMnginsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @return List
     */
    public List findBuyList(WorkMnginsCommonDTO workMnginsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT  		");
        query.append("       '' AS seqNo                                        		");
        query.append("       ,'' AS isDelCheck                                   		");
        query.append("       ,x.description description		");
        query.append("       ,(SELECT y.description FROM TAEQUIPMENT y WHERE x.comp_no= y.comp_no AND x.equip_id=y.equip_id)  equipName		");
        query.append("       ,(SELECT y.full_desc FROM TAEQLOC y WHERE x.comp_no= y.comp_no AND x.eqloc_id=y.eqloc_id)  equipLoc   		");
        query.append("		 ,SFACODE_TO_DESC(x.mnginslst_status,'MNGINSLST_STATUS','SYS','','"+user.getLangId()+"') 			MNGINSLSTSTATUS	");	
        query.append("		 ,SFACODE_TO_DESC(x.mngins_status,'MNGINS_STATUS','SYS','','"+user.getLangId()+"') 			mngInsStatus	");	
        query.append("		 ,SFACODE_TO_DESC(x.mngins_grade,'MNGINS_GRADE','SYS','','"+user.getLangId()+"') 			mngInsGrade	");	
        query.append("	     ,(SELECT description															");
        query.append("		   FROM TADEPT																");
        query.append("		  WHERE comp_no = x.comp_no													");
        query.append("			AND dept_id = x.dept_id)	dept		");
        query.append("       ,x.team_leader                               teamLeader   ");
        query.append("       ,(SELECT user_name                                                             ");
        query.append("           FROM TAUSER                                                                 ");
        query.append("          WHERE comp_no = x.comp_no                                                     ");
        query.append("            AND user_id = x.reg_id)                               regId   ");
        query.append("       ,x.remark remark		");
        query.append("       ,x.mnginslst_id mnginslstId		");
        query.append("       ,(SELECT y.eqloc_id FROM TAEQLOC y WHERE x.comp_no= y.comp_no AND x.eqloc_id=y.eqloc_id)  eqlocId   		");
        query.append("FROM TAMNGINSLST x		");
        query.append("WHERE  1=1               								");
        query.append(this.getWhere(workMnginsCommonDTO, user));
        
        query.getOrderByQuery("x.mnginslst_id DESC", workMnginsCommonDTO.getOrderBy(), workMnginsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workMnginsCommonDTO.getIsLoadMaxCount(), workMnginsCommonDTO.getFirstRow()));
    }
    public String  findTotalCount(WorkMnginsCommonDTO workMnginsCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workMnginsCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TAMNGINSLST x       ");
        query.append("WHERE  1=1                                            ");
        query.append(this.getWhere(workMnginsCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: WorkMnginsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkMnginsCommonDTO workMnginsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = workMnginsCommonDTO.getCompNo();
        
        query.getAndQuery("x.comp_no", compNo);
        if (!"".equals(workMnginsCommonDTO.getMngInsLstId()))
        {
            query.getAndQuery("x.mnginslst_id", workMnginsCommonDTO.getMngInsLstId());
            return query.toString();
        }
        query.getLikeQuery("x.description", workMnginsCommonDTO.getFilterMnginsDesc());

        query.getLikeQuery("x.regulation", workMnginsCommonDTO.getFilterRegulation());
        
        query.getAndQuery("x.equip_id", workMnginsCommonDTO.getFilterEquipId());
        
        query.getAndQuery("x.eqloc_id", workMnginsCommonDTO.getFilterEqLocId());
        
        query.getAndQuery("x.dept_id", workMnginsCommonDTO.getFilterDeptId());

        query.getLikeQuery("x.mnginslst_status", workMnginsCommonDTO.getFilterMngInsLstStatusId());
        
        query.getLikeQuery("x.mngins_status", workMnginsCommonDTO.getFilterMngInsStatusId());
        
        

        return query.toString();
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMnginsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * s
     * @param id
     * @return
     */
    public int deleteBuy(String id, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("DELETE FROM TAMNGINSLST					");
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