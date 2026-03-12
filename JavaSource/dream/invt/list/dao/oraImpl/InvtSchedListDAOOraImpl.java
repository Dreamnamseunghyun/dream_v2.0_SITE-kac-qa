package dream.invt.list.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtSchedListDAO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 일정 목록 dao
 * @author  kim21017
 * @version $Id: InvtSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtSchedListDAOTarget"
 * @spring.txbn id="invtSchedListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtSchedListDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtSchedListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: InvtSchedListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param invtSchedListDTO
     * @param loginUser
     * @return List
     */
    public List findList(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                        ");
        query.append("       ''                         isDelCheck              	");
        query.append("       ,''                        seqNo                   	");
        query.append("       ,x.comp_no                 compNo                  	");
        query.append("       ,x.invtsched_id            invtschedId        			");
        query.append("       ,x.invtlist_id             invtlistId               	");
        query.append("      ,x.ord_no               	ordNo          				");
        query.append("      ,x.description              description               	");
        query.append("      ,x.start_date               startDate               	");
        query.append("      ,x.end_date                 endDate                		");
        query.append("      ,SFACODE_TO_DESC(x.invtsched_status,'INVTSCHED_STATUS','SYS','','"+loginUser.getLangId()+"') invtschedStatus ");
        query.append("      ,x.REMARK                   REMARK                  	");
        query.append("FROM TAINVTSCHED x                                       		");
        query.append("WHERE 1=1                                                     ");
        query.getAndQuery("x.invtlist_id", invtCommonDTO.getInvtlistId());
        query.append(this.getWhere(invtCommonDTO,invtSchedListDTO,loginUser));
        query.getOrderByQuery("x.invtsched_id DESC", invtCommonDTO.getOrderBy(), invtCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: InvtSchedListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TAINVTSCHED          	");
    	query.append("WHERE 1=1                    	");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("invtsched_id", id);

    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	if(!"".equals(invtSchedListDTO.getInvtschedId())&&invtSchedListDTO.getInvtschedId()!=null){
    	query.getAndQuery("x.invtsched_id", invtSchedListDTO.getInvtschedId());
    	}
    	
    	return query.toString();
    }
}