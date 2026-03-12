package dream.radio.intr.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.radio.intr.dao.RadioIntrListDAO;
import dream.radio.intr.dto.RadioIntrCommonDTO;


/**
 * dao
 * @author  kim21017
 * @version $Id: RadioIntrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="radioIntrListDAOTarget"
 * @spring.txbn id="radioIntrListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RadioIntrListDAOOraImpl extends BaseJdbcDaoSupportOra implements RadioIntrListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: RadioIntrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @return List
     */
    public List findList(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo	  = user.getCompNo();
        query.append("SELECT 																											");
        query.append("        ''                           													isDelCheck					");
        query.append("       ,''                           													seqNo						");
        query.append("       ,x.comp_no                           											compNo						");
        query.append("       ,x.radiointrmng_id                  											radiointrmngId				");
        query.append("       ,x.radiointrmng_status            												radiointrmngStatus			");
        query.append("       ,SFACODE_TO_DESC(x.radiointrmng_status,'RADIOINTRMNG_STATUS','SYS',?,'ko') 	radiointrmngStatusDesc   	");
        query.append("       ,x.equip_id                         											equipId						");
        query.append("       ,(SELECT a.description 																					");
        query.append("       FROM TAEQUIPMENT a																							");
        query.append("       WHERE a.comp_no=x.comp_no																					");
        query.append("       AND a.equip_id=x.equip_id)      												equipDesc					");
        query.append("       ,x.eqloc_id                     												eqlocId						");
        query.append("       ,(SELECT a.description																						");
        query.append("       FROM TAEQLOC a																								");
        query.append("       WHERE a.comp_no=x.comp_no																					");
        query.append("       AND a.eqloc_id=X.EQLOC_ID) 													eqlocDesc					");
        query.append("       ,x.freq                             											freq						");
        query.append("       ,X.INTR_DATE                													intrDate					");
        query.append("       ,x.ins_gear                         											insGear						");
        query.append("       ,x.ins_loc                               										insLoc						");
        query.append("       ,x.ins_date                        											insDate						");
        query.append("       ,x.ins_insti                            										insInsti					");
        query.append("       ,x.ins_result                           										insResult					");
        query.append("       ,x.ins_reason                       											insReason					");
        query.append("       ,x.remark                               										remark						");
        query.append("FROM TARADIOINTRMNG x																								");
        query.append("WHERE 1=1																								");
        query.append(this.getWhere(radioIntrCommonDTO, user));
        
        query.getOrderByQuery("x.radiointrmng_id DESC", radioIntrCommonDTO.getOrderBy(), radioIntrCommonDTO.getDirection());
        
        Object[] objects = new Object[] {   
        				compNo
                };
        return getJdbcTemplate().queryForList(query.toString(radioIntrCommonDTO.getIsLoadMaxCount(), radioIntrCommonDTO.getFirstRow()),objects);
    }
    
    
    public String  findTotalCount(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = radioIntrCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TARADIOINTRMNG x 					 				");
        query.append("WHERE  1 = 1                                              ");
        query.append(this.getWhere(radioIntrCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: RadioIntrListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.getAndQuery("comp_no", compNo);
        if (!"".equals(radioIntrCommonDTO.getRadiointrmngId()))
        {
        	query.getAndNumKeyQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());
            return query.toString();
        }

        //피혼신국명
        query.getCodeLikeQuery("x.equip_id", "(SELECT a.description FROM TAEQUIPMENT a WHERE a.comp_no=x.comp_no AND a.equip_id = x.equip_id)",radioIntrCommonDTO.getFilterEquipid(), radioIntrCommonDTO.getFilterEquipDesc());
        //전파혼신상태
        query.getCodeLikeQuery("x.radiointrmng_status", "SFACODE_TO_DESC(x.radiointrmng_status,'RADIOINTRMNG_STATUS','SYS','"+compNo+"','ko')", radioIntrCommonDTO.getFilterRadiointrmngStatus(), radioIntrCommonDTO.getFilterRadiointrmngStatusDesc());
        //주파수
        query.getLikeQuery("x.freq", radioIntrCommonDTO.getFilterFreq());
        //위치
        query.getEqLocLevelQuery("x.eqloc_id", radioIntrCommonDTO.getFilterEqlocId(), radioIntrCommonDTO.getFilterEqlocDesc(), user.getCompNo());
        //혼신발생일자
        query.getAndDateQuery("x.INTR_DATE", radioIntrCommonDTO.getFilterIntrStartDate(), radioIntrCommonDTO.getFilterIntrEndDate());
        //조사결과
        query.getLikeQuery("x.ins_result", radioIntrCommonDTO.getFilterInsResult());
        //추진경위
        query.getLikeQuery("x.ins_reason", radioIntrCommonDTO.getFilterInsReason());
        
        return query.toString();
    }

	@Override
	public int deleteRadioIntrList(String radiointrmngId, User loginUser) {
		
        int rtnValue  = 0;
        String compNo=loginUser.getCompNo();
        QueryBuffer query = new QueryBuffer();
        query.append("DELETE TARADIOINTRINS          			");
        query.append("WHERE  comp_no  			= ?             ");
        query.append("  AND  radiointrmng_id  	= ?             ");      
        Object[] objects1 = new Object[] {   
        		compNo,
                radiointrmngId
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects1);
        
        query = new QueryBuffer();
        query.append("DELETE TARADIOINTRREQ                     ");
        query.append("WHERE  comp_no  			= ?             ");
        query.append("  AND  radiointrmng_id  	= ?             ");      
        
        Object[] objects3 = new Object[] {   
        		compNo,
                radiointrmngId
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects3);
        
        query = new QueryBuffer();
        query.append("DELETE TARADIOINTRMNG                     ");
        query.append("WHERE  comp_no  			= ?             ");
        query.append("  AND  radiointrmng_id  	= ?             ");      
        
        Object[] objects = new Object[] {   
        		compNo,
                radiointrmngId
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
	}
  
}