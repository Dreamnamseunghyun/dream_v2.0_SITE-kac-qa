package dream.part.iss.wo.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.part.iss.wo.dao.LovSerialListDAO;
import dream.part.iss.wo.dto.LovSerialListDTO;

/**
 * 질의 팝업
 * @author  hyosung
 * @version $Id: LovSerialListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 * @spring.bean id="lovSerialListDAOTarget"
 * @spring.txbn id="lovSerialListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovSerialListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovSerialListDAO
{
    /**
     * 질의 검색
     * @author  hyosung
     * @version $Id: LovSerialListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovSerialListDTO
     * @param loginUser
     * @return
     */
    public List findSerialList(LovSerialListDTO lovSerialListDTO,User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                		");
        query.append("       A.serial_no    serialNo                                                        		");
        query.append("       ,A.equip_id equipId                                                            		");
        query.append("       ,A.item_no itemNo                                                              		");
        query.append("       ,A.description                                                                 		");
        query.append("       ,(SELECT aa.description                                                        		");
        query.append("          FROM TAEQUIPMENT aa                                                         		");
        query.append("          WHERE aa.equip_id =A.p_equip_id)        pequipDesc                          		");
        query.append("       ,b.part_id partId                                                              		");
        query.append("       ,c.description partDesc                                                        		");
        query.append("       ,c.part_no partNo																		");
        query.append("       ,d.recptstock_id recptstockId          												");
        query.append("       ,(SELECT y.wname																			");
        query.append("        FROM TAWAREHOUSE y 																		");
        query.append("        WHERE y.wcode_id = NVL2(recptstock_id, d.wcode_id , z.wcode_id)) wcodeDesc				");
        query.append("       ,NVL2(recptstock_id, d.wcode_id , z.wcode_id) wcodeId										");
        query.append("       ,NVL2(recptstock_id, 'Y','N') isRecSerialParts                                             ");
        query.append("FROM   TAEQUIPMENT A													 							");
        query.append("		INNER JOIN TAEQDEVICE b ON A.equip_id = b.equip_id 											");
        query.append("      INNER JOIN TAPARTS c ON b.part_id = c.part_id  												");
        query.append("		LEFT OUTER JOIN TARECPTSTOCK d ON d.equip_id = b.equip_id AND d.recptstock_status = 'R'		");
        query.append("      LEFT OUTER JOIN TAPTSERNR z ON  z.part_id = b.part_id AND z.sernr = A.serial_no             ");
        query.append("WHERE  1 = 1  												");
//        query.append("  AND  d.recptstock_status = 'R'  							");
        
        if(conditionMap.containsKey("isRecSerialParts"))
        {
        	query.getAndQuery("NVL2(recptstock_id, 'Y','N')", String.valueOf(conditionMap.get("isRecSerialParts")));
        }

        query.getLikeQuery("serial_no", lovSerialListDTO.getSerialNo());
        query.getCodeLikeQuery("NVL2(recptstock_id, d.wcode_id , z.wcode_id)", "(SELECT y.wname FROM TAWAREHOUSE y WHERE y.wcode_id = NVL2(recptstock_id, d.wcode_id , z.wcode_id))", lovSerialListDTO.getWcodeId(), lovSerialListDTO.getWcodeDesc());
        query.getAndQuery("a.comp_no", conditionMap);
        query.getAndQuery("b.part_id", conditionMap);
        query.getAndQuery("a.eq_status", conditionMap);

        query.append("ORDER BY  1                                                                           ");
        
        
        return getJdbcTemplate().queryForList(query.toString());
    }

  
    
}