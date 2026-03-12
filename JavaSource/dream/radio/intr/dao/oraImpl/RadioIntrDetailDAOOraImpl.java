package dream.radio.intr.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.radio.intr.dao.RadioIntrDetailDAO;
import dream.radio.intr.dto.RadioIntrCommonDTO;
import dream.radio.intr.dto.RadioIntrDetailDTO;

/**
 * 상세 dao
 * 
 * @author kim21017
 * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="radioIntrDetailDAOTarget"
 * @spring.txbn id="radioIntrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RadioIntrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements RadioIntrDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrCommonDTO
     * @return
     */
    public RadioIntrDetailDTO findDetail(RadioIntrCommonDTO radioIntrCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT 																											");
        query.append("       x.comp_no                           											compNo						");
        query.append("       ,x.radiointrmng_id                  											radiointrmngId				");
        query.append("       ,x.radiointrmng_status            												radiointrmngStatus			");
        query.append("       ,SFACODE_TO_DESC(x.radiointrmng_status,'RADIOINTRMNG_STATUS','SYS',?,'ko') 	radiointrmngStatusDesc   	");
        query.append("       ,x.equip_id                         											equipId						");
        query.append("       ,(SELECT a.description 																					");
        query.append("       FROM TAEQUIPMENT a																							");
        query.append("       WHERE a.comp_no=x.comp_no																					");
        query.append("       AND a.equip_id=x.equip_id)      												equipDesc					");
        query.append("       ,x.eqloc_id                     												eqlocId						");
        query.append("       ,(SELECT a.full_desc																						");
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
        query.append("WHERE  1=1																										");
        query.getAndQuery("x.comp_no",compNo );
        query.getAndQuery("x.radiointrmng_id", radioIntrCommonDTO.getRadiointrmngId());

        Object[] objects = new Object[] {
        		compNo
        };
        
        RadioIntrDetailDTO radioIntrDetailDTO = 
        		(RadioIntrDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new RadioIntrDetailDTO()));
        
        return radioIntrDetailDTO;
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     */
    public int insertDetail(RadioIntrDetailDTO radioIntrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TARADIOINTRMNG															");
    	query.append("(      	comp_no               ,radiointrmng_id        ,radiointrmng_status			");
    	query.append("        ,equip_id               ,eqloc_id               ,freq							");
    	query.append("        ,intr_date              ,ins_gear               ,ins_loc						");
    	query.append("        ,ins_date               ,ins_insti              ,ins_result					");
    	query.append("        ,ins_reason             ,remark												");
    	query.append(")																						");
    	query.append("VALUES																				");
    	query.append("(																						");
    	query.append("        ?                       ,?                      ,?							");
    	query.append("        ,?                      ,?                      ,?							");
    	query.append("        ,?                      ,?                      ,?							");
    	query.append("        ,?                      ,?                      ,?							");
    	query.append("        ,?                      ,?                     								");
    	query.append(")																							");

    	
    	Object[] objects = new Object[] {
    			   radioIntrDetailDTO.getCompNo()
    			   ,radioIntrDetailDTO.getRadiointrmngId()
    			   ,radioIntrDetailDTO.getRadiointrmngStatus()
    			   ,radioIntrDetailDTO.getEquipId()
    			   ,radioIntrDetailDTO.getEqlocId()
    			   ,radioIntrDetailDTO.getFreq()
    			   ,radioIntrDetailDTO.getIntrDate()
    			   ,radioIntrDetailDTO.getInsGear()
    			   ,radioIntrDetailDTO.getInsLoc()
    			   ,radioIntrDetailDTO.getInsDate()
    			   ,radioIntrDetailDTO.getInsInsti()
    			   ,radioIntrDetailDTO.getInsResult()
    			   ,radioIntrDetailDTO.getInsReason()
    			   ,radioIntrDetailDTO.getRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: RadioIntrDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param radioIntrDetailDTO
     * @return
     */
    public int updateDetail(RadioIntrDetailDTO radioIntrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TARADIOINTRMNG SET 						");
    	query.append("       radiointrmng_status      =         ?		");
    	query.append("       ,equip_id                =         ?		");
    	query.append("       ,eqloc_id                =         ?		");
    	query.append("       ,freq                    =       	?		");
    	query.append("       ,intr_date               =       	?		");
    	query.append("       ,ins_gear                =			?		");
    	query.append("       ,ins_loc                 =			?		");
    	query.append("       ,ins_date                =			?		");
    	query.append("       ,ins_insti               =			?		");
    	query.append("       ,ins_result              =			?		");
    	query.append("       ,ins_reason              =			?		");
    	query.append("       ,remark                  =			?		");
    	query.append("WHERE 1=1											");
    	query.append("AND comp_no             		  =       	?		");
    	query.append("AND radiointrmng_id     		  =       	?		");


        
        Object[] objects = new Object[] {
        		radioIntrDetailDTO.getRadiointrmngStatus()
 			   ,radioIntrDetailDTO.getEquipId()
 			   ,radioIntrDetailDTO.getEqlocId()
 			   ,radioIntrDetailDTO.getFreq()
 			   ,radioIntrDetailDTO.getIntrDate()
 			   ,radioIntrDetailDTO.getInsGear()
 			   ,radioIntrDetailDTO.getInsLoc()
 			   ,radioIntrDetailDTO.getInsDate()
 			   ,radioIntrDetailDTO.getInsInsti()
 			   ,radioIntrDetailDTO.getInsResult()
 			   ,radioIntrDetailDTO.getInsReason()
 			   ,radioIntrDetailDTO.getRemark()
 			   ,radioIntrDetailDTO.getCompNo()
			   ,radioIntrDetailDTO.getRadiointrmngId()
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}