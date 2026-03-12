package dream.radio.intr.req.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.req.dao.RadioIntrReqListDAO;
import dream.radio.intr.req.dto.RadioIntrReqListDTO;

/**
 * 전파혼신관리-긴급출동 목록 dao
 * @author  kim21017
 * @version $Id: RadioIntrReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="radioIntrReqListDAOTarget"
 * @spring.txbn id="radioIntrReqListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RadioIntrReqListDAOOraImpl extends BaseJdbcDaoSupportOra implements RadioIntrReqListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrReqListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO	
     * @param radioIntrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrReqListDTO radioIntrReqListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT																");
        query.append("        ''                      				isDelCheck				");
        query.append("        ,''                     				seqNo					");
        query.append("       ,x.comp_no        						compNo					");
        query.append("       ,x.radiointrreq_id               		radiointrreqId			");
        query.append("       ,x.radiointrmng_id                 	radiointrmngId			");
        query.append("       ,x.woreq_id                          	woreqId					");
        query.append("       ,y.woreq_no                          	woreqNo					");
        query.append("       ,y.req_date                          	reqDate					");
        query.append("       ,y.description                       	description				");
        query.append("       ,y.woreq_status                      	woreqStatus				");
        query.append("       ,SFACODE_TO_DESC(y.woreq_status,'WOREQ_STATUS','SYS','','ko')    woreqStatusDesc      		");
        query.append("       ,y.req_emp_id                        	reqEmpId				");
        query.append("       ,(SELECT a.emp_name											");
        query.append("       FROM TAEMP a 													");
        query.append("       WHERE a.comp_no =y.comp_no										");
        query.append("       AND a.emp_id=y.req_emp_id)          	reqEmpName				");
        query.append("FROM TARADIOINTRREQ x INNER JOIN TAWOREQ  y 							");
        query.append("ON x.comp_no=y.comp_no AND x.woreq_id=y.woreq_id						");
        query.append("WHERE 1=1		");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());

        if(!"".equals(radioIntrReqListDTO.getRadiointrreqId())&&radioIntrReqListDTO.getRadiointrreqId()!=null){
        	query.getAndQuery("x.radiointrreq_Id", radioIntrReqListDTO.getRadiointrreqId());
        }
        
        query.getOrderByQuery("x.radiointrreq_Id DESC", radioIntrCommonDTO.getOrderBy(), radioIntrCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(radioIntrCommonDTO.getIsLoadMaxCount(), radioIntrCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = radioIntrCommonDTO.getCompNo();
        
        query.append("SELECT                                                    			");
        query.append("      count(1)                                           		 		");
        query.append("FROM TARADIOINTRREQ x INNER JOIN TAWOREQ  y 							");
        query.append("ON x.comp_no=y.comp_no AND x.woreq_id=y.woreq_id						");
        query.append("WHERE 1=1																");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RadioIntrReqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TARADIOINTRREQ          ");
    	query.append("WHERE 1=1                   	 ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("radiointrreq_Id", id);

    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}