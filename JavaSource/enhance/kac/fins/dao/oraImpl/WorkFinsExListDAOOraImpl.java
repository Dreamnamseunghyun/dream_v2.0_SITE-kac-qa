package enhance.kac.fins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.fins.dao.WorkFinsExListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsExListDTO;

/**
 * 비행검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkFinsExListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsExListDAOTarget"
 * @spring.txbn id="workFinsExListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsExListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsExListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkFinsExListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @param workFinsExListDTO
     * @return List
     */
    public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsExListDTO workFinsExListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();

        query.append("SELECT 		");
        query.append("       '' seqNo                                            		");
        query.append("       ,'' isDelCheck          		");
        query.append("        ,y.user_name empName		");
        query.append("         ,(SELECT description                                                            		");
        query.append("           FROM TADEPT                                                                		");
        query.append("          WHERE comp_no = x.comp_no                                                    		");
        query.append("            AND dept_id = (SELECT z.dept_id FROM TAEMP z WHERE y.emp_id=z.emp_id))    deptName        		");
        query.append("         ,x.remark		");
        query.append("         ,x.tafinsexer_id finsExerId		");
        query.append("         ,x.finslst_id finsLstId		");
        query.append("FROM TAFINSEXER x, TAUSER y		");
        query.append("WHERE x.examemp_id = y.emp_id		");
        query.append("AND x.comp_no=y.comp_no		");


        query.append("AND x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(workFinsCommonDTO,workFinsExListDTO));
        query.append("ORDER BY x.tafinsexer_id								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsExListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt)
    {
    	QueryBuffer query = new QueryBuffer();

    	String finsex_id=deleteRow;
    	String finslst_id=deleteRowsExt;
    	
    	query.append("DELETE FROM TAFINSEXER						");
    	query.append("WHERE tafinsexer_id 	= '"+finsex_id+"'		");
    	query.append("  AND finslst_id 	= '"+finslst_id+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsExListDTO workFinsExListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.finslst_id", workFinsCommonDTO.getFinslstId());
    	
    	//query.getAndQuery("x.eqloc_id", workFinsCommonDTO.getEqlocId());
    	if (!"".equals(workFinsExListDTO.getFinsExId()))
        {
            query.getAndQuery("x.tafinsexer_id", workFinsExListDTO.getFinsExId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}