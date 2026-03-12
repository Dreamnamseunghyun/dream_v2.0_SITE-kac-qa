package enhance.kac.fins.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.rcm.system.dto.RcmSysCommonDTO;
import dream.rcm.system.dto.RcmSysEqListDTO;
import enhance.kac.fins.dao.WorkFinsEquipListDAO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사 item 목록 dao
 * @author  kim21017
 * @version $Id: WorkFinsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsEquipListDAOTarget"
 * @spring.txbn id="workFinsEquipListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsEquipListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsEquipListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: WorkFinsEquipListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsCommonDTO
     * @param workFinsEquipListDTO
     * @return List
     */
    public List findItemList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();
        query.append("SELECT 		");
        query.append("       '' seqNo                                    		");
        query.append("       ,'' isDelCheck  		");
        query.append("       ,y.description equipDesc		");
        query.append("       ,(SELECT z.full_desc FROM TAEQLOC z WHERE y.eqloc_id = z.eqloc_id AND x.comp_no=y.comp_no) eqLoc		");
        query.append("       ,(SELECT z.full_desc FROM TAEQCTG z WHERE y.eqctg_id = z.eqctg_id AND x.comp_no=y.comp_no) eqType		");
        query.append("       ,pre_ins_date preInsDate		");
        query.append("       ,pos_ins_date posInsDate		");
        query.append("       ,rslt_ins_date	rsltInsDate	");
        query.append("       ,finseqlst_id finseqlstId                                        		");
        query.append("       ,finslst_id finslstId                                        		");
        query.append("FROM TAFINSEQLST x, TAEQUIPMENT y		");
        query.append("WHERE x.equip_id=y.equip_id		");
        query.append("AND x.comp_no = y.comp_no		");

        query.append("AND x.comp_no = '"+compNo+"'						");
        query.append(this.getWhere(workFinsCommonDTO,workFinsEquipListDTO));
        query.append("ORDER BY y.description								");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: WorkFinsEquipListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRow
     * @param deleteRowsExt 
     * @return
     */
    public int deleteItemList(String deleteRow, String deleteRowsExt)
    {
    	QueryBuffer query = new QueryBuffer();

    	String finseqlst_id=deleteRow;
    	String finslst_id=deleteRowsExt;
    	
    	query.append("DELETE FROM TAFINSEQLST						");
    	query.append("WHERE finseqlst_id 	= '"+finseqlst_id+"'		");
    	query.append("  AND finslst_id 	= '"+finslst_id+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	query.getAndQuery("x.finslst_id", workFinsCommonDTO.getFinslstId());
    	
    	//query.getAndQuery("x.eqloc_id", workFinsCommonDTO.getEqlocId());
    	if (!"".equals(workFinsEquipListDTO.getFinsEqLstId()))
        {
            query.getAndQuery("x.finseqlst_id", workFinsEquipListDTO.getFinsEqLstId());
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
    public int inputList(WorkFinsCommonDTO workFinsCommonDTO, WorkFinsEquipListDTO workFinsEquipListDTO, String multiKey)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo = workFinsCommonDTO.getCompNo();

    	query.append("INSERT INTO TAFINSEQLST				");
    	query.append("	(comp_no,	finseqlst_id,	finslst_id,	");
    	query.append("	 equip_id,	eqloc_id					");
    	query.append("	)VALUES								");
    	query.append("	(?,			?,			?,			");
    	query.append("	 ?,									");
    	query.append("	 (SELECT eqloc_id FROM TAEQUIPMENT WHERE comp_no = ? AND equip_id = ?)	");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			compNo
    			,workFinsEquipListDTO.getFinsEqLstId()
    			,workFinsCommonDTO.getFinslstId()
    			,multiKey
    			,compNo
    			,multiKey
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}