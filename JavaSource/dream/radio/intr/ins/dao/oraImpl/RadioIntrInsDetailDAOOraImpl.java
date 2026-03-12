package dream.radio.intr.ins.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.ins.dao.RadioIntrInsDetailDAO;
import dream.radio.intr.ins.dto.RadioIntrInsDetailDTO;
import dream.radio.intr.ins.dto.RadioIntrInsListDTO;

/**
 * 전파혼신관리-점검일자 상세 dao
 * @author  kim21017
 * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="radioIntrInsDetailDAOTarget"
 * @spring.txbn id="radioIntrInsDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RadioIntrInsDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements RadioIntrInsDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportRwyId
     * @param compNo
     * @return
     */
    public RadioIntrInsDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, RadioIntrInsListDTO radioIntrInsListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	 query.append("SELECT 																	");
         query.append("        x.comp_no          				compNo							");
         query.append("       ,X.RADIOINTRINS_ID  				radiointrinsId					");
         query.append("       ,x.radiointrmng_id          		radiointrmngId					");
         query.append("       ,X.INS_DATE             			insDate							");
         query.append("       ,x.ins_remark             			insRemark					");
         query.append("FROM TARADIOINTRINS x													");
         query.append("WHERE 1=1																");                                            
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.radiointrins_id", radioIntrInsListDTO.getRadiointrinsId());
        
        RadioIntrInsDetailDTO radioIntrInsDetailDTO = 
        		(RadioIntrInsDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new RadioIntrInsDetailDTO()));
        
        return radioIntrInsDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO,RadioIntrCommonDTO radioIntrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TARADIOINTRINS SET						");
    	query.append("        ins_date            	=       ?		");
    	query.append("        ,ins_remark         	=       ?		");
    	query.append("WHERE 1=1										");
    	query.append("AND comp_no         			=		?		");
    	query.append("AND radiointrins_id           =		?		");

    	Object[] objects = new Object[] {
    			radioIntrInsDetailDTO.getInsDate()
    			,radioIntrInsDetailDTO.getInsRemark()
    			,radioIntrCommonDTO.getCompNo()
    			,radioIntrInsDetailDTO.getRadiointrinsId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrInsDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrInsDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(RadioIntrInsDetailDTO radioIntrInsDetailDTO,RadioIntrCommonDTO radioIntrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.append("INSERT INTO TARADIOINTRINS 												");
    	query.append("(   comp_no             	,radiointrins_id        ,radiointrmng_id		");
    	query.append("    ,ins_date             ,ins_remark										");
    	query.append(")VALUES(																	");
    	query.append("    ?                     ,?                      ,?						");
    	query.append("    ,?                    ,?												");
    	query.append(")																			");


    	
    	Object[] objects = new Object[] {
    	       radioIntrCommonDTO.getCompNo()
    	       ,radioIntrInsDetailDTO.getRadiointrinsId()
    	       ,radioIntrCommonDTO.getRadiointrmngId()
    	       ,radioIntrInsDetailDTO.getInsDate()
    	       ,radioIntrInsDetailDTO.getInsRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}