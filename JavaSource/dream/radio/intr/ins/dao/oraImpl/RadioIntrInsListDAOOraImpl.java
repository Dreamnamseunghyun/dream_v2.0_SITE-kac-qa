package dream.radio.intr.ins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dao.RadioIntrInsListDAO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 목록 dao
 * @author  kim21017
 * @version $Id: RadioIntrInsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="radioIntrInsListDAOTarget"
 * @spring.txbn id="radioIntrInsListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RadioIntrInsListDAOOraImpl extends BaseJdbcDaoSupportOra implements RadioIntrInsListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrInsListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maEqMstrCommonDTO
     * @param radioIntrCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT 																	");
        query.append("       ''              					isDelCheck						");
        query.append("       ,''            			 		seqNo							");
        query.append("       ,x.comp_no          				compNo							");
        query.append("       ,X.RADIOINTRINS_ID  				radiointrinsId					");
        query.append("       ,x.radiointrmng_id          		radiointrmngId					");
        query.append("       ,X.INS_DATE             			insDate							");
        query.append("       ,x.ins_remark             			insRemark						");
        query.append("FROM TARADIOINTRINS x														");
        query.append("WHERE 1=1																	");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());
        
        if(!"".equals(radioIntrInsListDTO.getRadiointrinsId())&&radioIntrInsListDTO.getRadiointrinsId()!=null){
        	query.getAndQuery("x.radiointrins_Id", radioIntrInsListDTO.getRadiointrinsId());
        }

        query.getOrderByQuery("x.radiointrins_Id DESC", radioIntrCommonDTO.getOrderBy(), radioIntrCommonDTO.getDirection());
        return getJdbcTemplate().queryForList(query.toString(radioIntrCommonDTO.getIsLoadMaxCount(), radioIntrCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = radioIntrCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM TARADIOINTRINS x										");
        query.append("WHERE 1=1													");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: RadioIntrInsListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteSpecList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("DELETE TARADIOINTRINS          ");
    	query.append("WHERE 1=1                   	 ");
    	query.getAndQuery("comp_no", compNo);
    	query.getAndQuery("radiointrins_Id", id);

    	
    	return this.getJdbcTemplate().update(query.toString());
    }
}