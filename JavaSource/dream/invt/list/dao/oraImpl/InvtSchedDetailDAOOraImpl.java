package dream.invt.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtSchedDetailDAO;
import dream.invt.list.dto.InvtSchedDetailDTO;
import dream.invt.list.dto.InvtSchedListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 일정 상세 dao
 * @author  kim21017
 * @version $Id: InvtSchedDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtSchedDetailDAOTarget"
 * @spring.txbn id="invtSchedDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtSchedDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtSchedDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportLandingId
     * @param compNo
     * @return
     */
    public InvtSchedDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtSchedListDTO invtSchedListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT                                                        ");
        query.append("       x.comp_no                 compNo                  		");
        query.append("       ,x.invtsched_id            invtschedId        			");
        query.append("       ,x.invtlist_id             invtlistId               	");
        query.append("       ,x.ord_no               	ordNo          				");
        query.append("       ,x.description             description               	");
        query.append("       ,x.start_date              startDate               	");
        query.append("       ,x.end_date                endDate                		");
        query.append("       ,x.invtsched_status        invtschedStatus             ");
        query.append("       ,SFACODE_TO_DESC(x.invtsched_status,'INVTSCHED_STATUS','SYS','','"+user.getLangId()+"') invtschedStatusDesc ");
        query.append("       ,x.REMARK                  REMARK                  	");
        query.append("FROM   TAINVTSCHED x                                          ");
        query.append("WHERE 1=1                                                		");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.invtsched_id", invtSchedListDTO.getInvtschedId());

        InvtSchedDetailDTO invtSchedDetailDTO = 
        		(InvtSchedDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new InvtSchedDetailDTO()));
        
        return invtSchedDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(InvtSchedDetailDTO invtSchedDetailDTO,InvtCommonDTO invtCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE  TAINVTSCHED SET          		 ");
    	query.append("      DESCRIPTION     	=   ?        ");
    	query.append("     ,START_DATE          =   ?        ");
    	query.append("     ,END_DATE         	=   ?        ");
    	query.append("     ,INVTSCHED_STATUS    =   ?        ");
    	query.append("     ,ORD_NO          	=   ?        ");
    	query.append("     ,REMARK             	=   ?        ");
    	query.append("WHERE 1=1                              ");
    	query.append("AND comp_no              	=   ?        ");
    	query.append("AND invtsched_id    		=   ?        ");


    	Object[] objects = new Object[] {
    			invtSchedDetailDTO.getDescription()
    			,invtSchedDetailDTO.getStartDate()
    			,invtSchedDetailDTO.getEndDate()
    			,invtSchedDetailDTO.getInvtschedStatus()
    			,invtSchedDetailDTO.getOrdNo()
    			,invtSchedDetailDTO.getRemark()
    			,invtCommonDTO.getCompNo()
    			,invtSchedDetailDTO.getInvtschedId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtSchedDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtSchedDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(InvtSchedDetailDTO invtSchedDetailDTO,InvtCommonDTO invtCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT  INTO TAINVTSCHED(     ");
    	query.append("         comp_no             	");
    	query.append("         ,INVTSCHED_ID  		");
    	query.append("         ,INVTLIST_ID     	");
        query.append("         ,DESCRIPTION         ");
        query.append("         ,START_DATE         	");
        query.append("         ,END_DATE           	");
        query.append("         ,INVTSCHED_STATUS    ");
        query.append("         ,remark             	");
        query.append("         ,ORD_NO       		");
    	query.append(")VALUES(                      ");
    	query.append("         ?                    ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append("         ,?                   ");
    	query.append(")                             ");

    	
    	Object[] objects = new Object[] {
    	      invtCommonDTO.getCompNo()
    	      ,invtSchedDetailDTO.getInvtschedId()
    	      ,invtCommonDTO.getInvtlistId()
    	      ,invtSchedDetailDTO.getDescription()
    	      ,invtSchedDetailDTO.getStartDate()
    	      ,invtSchedDetailDTO.getEndDate()
    	      ,invtSchedDetailDTO.getInvtschedStatus()
    	      ,invtSchedDetailDTO.getRemark(),
    	      invtSchedDetailDTO.getOrdNo()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}