package dream.invt.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.invt.list.dao.InvtChargerDetailDAO;
import dream.invt.list.dto.InvtChargerDetailDTO;
import dream.invt.list.dto.InvtChargerListDTO;
import dream.invt.list.dto.InvtCommonDTO;


/**
 * 항공안전무선시설 상세 dao
 * @author  kim21017
 * @version $Id: InvtChargerDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="invtChargerDetailDAOTarget"
 * @spring.txbn id="invtChargerDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class InvtChargerDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements InvtChargerDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportLandingId
     * @param compNo
     * @return
     */
    public InvtChargerDetailDTO findDetail(InvtCommonDTO invtCommonDTO, InvtChargerListDTO invtChargerListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("SELECT                                                        ");
        query.append("       x.comp_no                  compNo                 		");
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
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.invtcharger_id", invtChargerListDTO.getInvtchargerId());
        
        InvtChargerDetailDTO invtChargerDetailDTO = 
        		(InvtChargerDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new InvtChargerDetailDTO()));
        
        return invtChargerDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(InvtChargerDetailDTO invtChargerDetailDTO,InvtCommonDTO invtCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE  TAINVTCHARGER SET              ");
    	query.append("      emp_id     			=   ?        ");
    	query.append("     ,emp_no          	=   ?        ");
    	query.append("     ,emp_name         	=   ?        ");
    	query.append("     ,position           	=   ?        ");
    	query.append("     ,mobile_phone        =   ?        ");
    	query.append("     ,remark             	=   ?        ");
    	query.append("WHERE 1=1                              ");
    	query.append("AND comp_no              	=   ?        ");
    	query.append("AND invtcharger_id    	=   ?        ");


    	Object[] objects = new Object[] {
    	       invtChargerDetailDTO.getEmpId(),
    	       invtChargerDetailDTO.getEmpNo(),
    	       invtChargerDetailDTO.getEmpName(),
    	       invtChargerDetailDTO.getPosition(),
    	       invtChargerDetailDTO.getMobilePhone(),
    	       invtChargerDetailDTO.getRemark(),
    	       invtCommonDTO.getCompNo(),
    	       invtChargerDetailDTO.getInvtchargerId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: InvtChargerDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param invtChargerDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(InvtChargerDetailDTO invtChargerDetailDTO,InvtCommonDTO invtCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT  INTO TAINVTCHARGER(  ");
    	query.append("        	 comp_no           ");
    	query.append("         	,invtcharger_id    ");
    	query.append("         	,invtlist_id       ");
    	query.append("      	,emp_id     	   ");
    	query.append("     		,emp_no            ");
    	query.append("     		,emp_name          ");
    	query.append("     		,position          ");
    	query.append("     		,mobile_phone      ");
    	query.append("     		,remark            ");
    	query.append(")VALUES(                     ");
    	query.append("         ?                   ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append("         ,?                  ");
    	query.append(")                            ");

    	
    	Object[] objects = new Object[] {
    	      invtCommonDTO.getCompNo()
    	      ,invtChargerDetailDTO.getInvtchargerId()
    	      ,invtCommonDTO.getInvtlistId()
    	      ,invtChargerDetailDTO.getEmpId()
    	      ,invtChargerDetailDTO.getEmpNo()
    	      ,invtChargerDetailDTO.getEmpName()
    	      ,invtChargerDetailDTO.getPosition()
    	      ,invtChargerDetailDTO.getMobilePhone()
    	      ,invtChargerDetailDTO.getRemark()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}