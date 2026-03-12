package dream.invt.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtChargerListDAO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 항공안전무선시설 목록 dao
 * @author  kim21017
 * @version $Id: InvtChargerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtChargerListDAOTarget"
 * @spring.txbn id="invtChargerListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtChargerListDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtChargerListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtChargerListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param invtChargerListDTO
     * @param loginUser
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT                                                        ");
        query.append("       ''                         isDelCheck              	");
        query.append("       ,''                        seqNo                   	");
        query.append("       ,x.comp_no                 compNo                  	");
        query.append("       ,x.invtcharger_id          invtchargerId        		");
        query.append("       ,x.invtlist_id             invtlistId               	");
        query.append("      ,x.emp_id               	empId          				");
        query.append("      ,x.emp_no                   empNo               		");
        query.append("      ,x.emp_name                	empName               		");
        query.append("      ,x.position                 position                	");
        query.append("      ,x.mobile_phone             mobilePhone               	");
        query.append("      ,x.REMARK                   REMARK                  	");
        query.append("FROM TAINVTCHARGER x                                       	");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.invtlist_id", invtCommonDTO.getInvtlistId());
        query.append(this.getWhere(invtCommonDTO,invtChargerListDTO,loginUser));
        query.getOrderByQuery("x.invtcharger_id DESC", invtCommonDTO.getOrderBy(), invtCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: InvtChargerListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAINVTCHARGER          ");
    	query.append("WHERE 1=1                     ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("invtcharger_id", id);

    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	if(!"".equals(invtChargerListDTO.getInvtchargerId())&&invtChargerListDTO.getInvtchargerId()!=null){
    		query.getAndQuery("x.invtcharger_id", invtChargerListDTO.getInvtchargerId());
    	}
    	
    	return query.toString();
    }
}