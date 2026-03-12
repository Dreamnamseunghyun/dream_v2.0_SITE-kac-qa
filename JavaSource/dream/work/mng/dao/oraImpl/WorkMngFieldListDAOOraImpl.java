package dream.work.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngFieldListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장 목록 dao
 * @author  kim21017
 * @version $Id: WorkMngFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngFieldListDAOTarget"
 * @spring.txbn id="workMngFieldListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngFieldListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngFieldListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMngFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param workMngFieldListDTO
     * @param loginUser
     * @return List
     */
    public List findList(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT            ");
        query.append("        ''                            isDelCheck                  ");
        query.append("        ,''                           seqNo                       ");
        query.append("        ,x.comp_no                    compNo                      ");
        query.append("        ,x.mnginsfield_id             mnginsfieldId               ");
        query.append("        ,x.mnginslst_id               mnginslstId                 ");
        query.append("        ,x.mnginsfield_status         mnginsfieldStatus           ");
        query.append("        ,SFACODE_TO_DESC(x.mnginsfield_status,'MNGINSFIELD_STATUS','SYS',?,'ko')  mnginsfieldStatusDesc");
        query.append("        ,x.aploc_id                   aplocId                     ");
        query.append("        ,x.fdloc_id                   fdlocId                     ");
        query.append("		  ,aLoc.description    			aplocDesc                   ");
        query.append("        ,(SELECT description 										");
        query.append("            FROM TAEQLOC a 										");
        query.append("           WHERE a.comp_no = x.comp_no 							");
        query.append("             AND a.eqloc_id  = tLoc.p_eqloc_id 					");
        query.append("         ) 							teamDesc                	");
        query.append("        ,tLoc.full_desc 				fdlocDesc   				");
        query.append("        ,x.start_date                 startDate                   ");
        query.append("        ,x.end_date                   endDate                     ");
        query.append("        ,x.REMARK                     REMARK                      ");
        query.append("FROM TAMNGINSFIELD x                                              ");
        query.append("	INNER JOIN TAEQLOC tLoc ON x.comp_no = tLoc.comp_no AND x.fdloc_id = tLoc.eqloc_id  ");
        query.append("  INNER JOIN TAEQLOC aLoc ON x.comp_no = aLoc.comp_no AND x.aploc_id = aLoc.eqloc_id 	");
        query.append("where 1=1                                                         ");
        query.getAndQuery("x.mnginslst_id", workMngCommonDTO.getMnginslstId());
        query.append(this.getWhere(workMngCommonDTO,workMngFieldListDTO,loginUser));
        
        Object[] objects = new Object[] {
                loginUser.getCompNo()
        };
        
        query.getOrderByQuery("x.mnginsfield_id DESC", workMngCommonDTO.getOrderBy(), workMngCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMngFieldListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAMNGINSFIELD          ");
    	query.append("WHERE 1=1                    ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("mnginsfield_id", id);

    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	if(!"".equals(workMngFieldListDTO.getMnginsfieldId())&&workMngFieldListDTO.getMnginsfieldId()!=null){
    	query.getAndQuery("x.mnginsfield_id", workMngFieldListDTO.getMnginsfieldId());
    	}
    	
    	return query.toString();
    }
}