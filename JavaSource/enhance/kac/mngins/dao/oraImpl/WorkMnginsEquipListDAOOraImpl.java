package enhance.kac.mngins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.mngins.dao.WorkMnginsEquipListDAO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMnginsEquipListDAOTarget"
 * @spring.txbn id="workMnginsEquipListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMnginsEquipListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMnginsEquipListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsCommonDTO
     * @param workMnginsEquipListDTO
     * @return List
     */
    public List findItemList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workMnginsCommonDTO.getCompNo();
        query.append("SELECT 		");
        query.append("       '' seqNo                                    		");
        query.append("       ,'' isDelCheck  		");
        query.append("       ,y.description equipDesc		");
        query.append("       ,(SELECT z.full_desc FROM TAEQLOC z WHERE y.eqloc_id = z.eqloc_id AND x.comp_no=y.comp_no) eqLoc		");
        query.append("       ,(SELECT z.full_desc FROM TAEQCTG z WHERE y.eqctg_id = z.eqctg_id AND x.comp_no=y.comp_no) eqType		");
        query.append("       ,fir_ins_date firInsDate		");
        query.append("       ,sec_ins_date secInsDate		");
        query.append("       ,perf_ins_date	perfInsDate	");
        query.append("       ,mnginseqlst_id mnginseqlstId                                        		");
        query.append("       ,mnginslst_id mnginslstId                                        		");
        query.append("FROM TAMNGINSEQLST x, TAEQUIPMENT y		");
        query.append("WHERE x.equip_id=y.equip_id		");
        query.append("AND x.comp_no = y.comp_no		");

        query.append("AND x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(workMnginsCommonDTO,workMnginsEquipListDTO));
        query.append("ORDER BY y.description								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkMnginsEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt)
    {
    	QueryBuffer query = new QueryBuffer();

    	String mnginseqlst_id=deleteRow;
    	String mnginslst_id=deleteRowsExt;
    	
    	query.append("DELETE FROM TAMNGINSEQLST						");
    	query.append("WHERE mnginseqlst_id 	= '"+mnginseqlst_id+"'		");
    	query.append("  AND mnginslst_id 	= '"+mnginslst_id+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.mnginslst_id", workMnginsCommonDTO.getMngInsLstId());
    	
    	//query.getAndQuery("x.eqloc_id", workMnginsCommonDTO.getEqlocId());
    	if (!"".equals(workMnginsEquipListDTO.getMnginsEqLstId()))
        {
            query.getAndQuery("x.mnginseqlst_id", workMnginsEquipListDTO.getMnginsEqLstId());
            return query.toString();
        }
    	
    	return query.toString();
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmSysEqListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmSysEqDetailDTO
     * @param maPmMstrCommonDTO
     * @return
     */
    public int inputList(WorkMnginsCommonDTO workMnginsCommonDTO, WorkMnginsEquipListDTO workMnginsEquipListDTO, String multiKey)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = workMnginsCommonDTO.getCompNo();

    	query.append("INSERT INTO TAMNGINSEQLST				");
    	query.append("	(comp_no,	mnginseqlst_id,	mnginslst_id,	");
    	query.append("	 equip_id,	eqloc_id					");
    	query.append("	)VALUES								");
    	query.append("	(?,			?,			?,			");
    	query.append("	 ?,									");
    	query.append("	 (SELECT eqloc_id FROM TAEQUIPMENT WHERE comp_no = ? AND equip_id = ?)	");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,workMnginsEquipListDTO.getMnginsEqLstId()
    			,workMnginsCommonDTO.getMngInsLstId()
    			,multiKey
    			,compNo
    			,multiKey
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}