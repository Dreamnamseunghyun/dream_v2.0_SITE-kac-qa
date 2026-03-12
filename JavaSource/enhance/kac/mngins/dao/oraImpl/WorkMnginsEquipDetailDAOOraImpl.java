package enhance.kac.mngins.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.mngins.dao.WorkMnginsEquipDetailDAO;
import enhance.kac.mngins.dto.WorkMnginsEquipDetailDTO;
import enhance.kac.mngins.dto.WorkMnginsCommonDTO;
import enhance.kac.mngins.dto.WorkMnginsEquipListDTO;

/**
 * 관리검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMnginsEquipDetailDAOTarget"
 * @spring.txbn id="workMnginsEquipDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMnginsEquipDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMnginsEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipListDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public WorkMnginsEquipDetailDTO findDetail(WorkMnginsEquipListDTO workMnginsEquipListDTO, WorkMnginsCommonDTO workMnginsCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workMnginsCommonDTO.getCompNo();
        
        query.append("SELECT												");
        query.append("       x.mnginseqlst_id		AS mnginsEqlstId		");
        query.append("       ,y.description			AS equipDesc			");
        query.append("       ,(SELECT z.full_desc FROM TAEQLOC z WHERE y.eqloc_id= z.eqloc_id AND x.comp_no=y.comp_no)	AS eqLocDesc	");
        query.append("       ,(SELECT z.full_desc FROM TAEQCTG z WHERE y.eqctg_id= z.eqctg_id AND x.comp_no=y.comp_no)	AS eqTypeDesc	");
        query.append("       ,x.fir_ins_date	    AS firInsDate			");
        query.append("       ,x.sec_ins_date		AS secInsDate			");
        query.append("       ,x.perf_ins_date		AS perfInsDate			");
        query.append("       ,x.remark		        AS remark			");
        query.append("       ,x.equip_id	    	AS equipId			");      
        query.append("FROM TAMNGINSEQLST x, TAEQUIPMENT y							");
        query.append("WHERE x.equip_id= y.equip_id								");
        query.append("AND x.comp_no= y.comp_no								");
        query.append("AND x.comp_no = '"+compNo+"'						    ");
        
        query.getAndQuery("x.mnginslst_id", workMnginsCommonDTO.getMngInsLstId());
        query.getAndQuery("x.mnginseqlst_id", workMnginsEquipListDTO.getMnginsEqLstId());
    
        WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO1 = 
        		(WorkMnginsEquipDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkMnginsEquipDetailDTO()));
        
        return workMnginsEquipDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public int updateDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAMNGINSEQLST SET				");
    	query.append("	fir_ins_date					= ?	,	");
    	query.append("	sec_ins_date			    	= ?	,	");
    	query.append("	perf_ins_date					= ?	,	");
    	query.append("	remark				     	= ?,		");
    	query.append("	equip_id					= ?		");
    	query.append("WHERE mnginslst_id 		= ?		");
    	query.append("  AND mnginseqlst_id			= ? 	");
    	query.append("  AND comp_no				= ? 	");
    	
    	Object[] objects = new Object[] {
    			workMnginsEquipDetailDTO.getFirInsDate()
    			,workMnginsEquipDetailDTO.getSecInsDate()
    			,workMnginsEquipDetailDTO.getPerfInsDate()
    			,workMnginsEquipDetailDTO.getRemark()
    			,workMnginsEquipDetailDTO.getEquipId()
    			,workMnginsCommonDTO.getMngInsLstId()
    			,workMnginsEquipDetailDTO.getMnginsEqlstId()
    			,workMnginsCommonDTO.getCompNo()
    			
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMnginsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMnginsEquipDetailDTO
     * @param workMnginsCommonDTO
     * @return
     */
    public int insertDetail(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO, WorkMnginsCommonDTO workMnginsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAMNGINSEQLST (								");
    	query.append("	comp_no,		mnginseqlst_id,	    mnginslst_id,		");
    	query.append("	equip_id,     	fir_ins_date,		sec_ins_date,			");
    	query.append("	perf_ins_date,	remark,             eqloc_id		");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					(SELECT y.eqloc_id FROM TAEQUIPMENT y WHERE y.comp_no=? AND y.equip_id=?)				");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			workMnginsCommonDTO.getCompNo()
    			,workMnginsEquipDetailDTO.getMnginsEqlstId()
    			,workMnginsCommonDTO.getMngInsLstId()
    			,workMnginsEquipDetailDTO.getEquipId()
    			,workMnginsEquipDetailDTO.getFirInsDate()
    			,workMnginsEquipDetailDTO.getSecInsDate()
    			,workMnginsEquipDetailDTO.getPerfInsDate()
    			,workMnginsEquipDetailDTO.getRemark()
    			,workMnginsCommonDTO.getCompNo()
    			,workMnginsEquipDetailDTO.getEquipId()
    			
    			
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
	@Override
	public void deleteGarbageLocation(WorkMnginsEquipDetailDTO workMnginsEquipDetailDTO,
			WorkMnginsCommonDTO workMnginsCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE														");
		query.append("FROM  TAMNGINSEQLST x										");
		query.append("WHERE x.eqloc_id != ?");
		query.append("AND   x.mnginslst_id= ?");
		query.append("AND   x.comp_no= ?");


    	
    	Object[] objects = new Object[] {
    			workMnginsCommonDTO.getEqlocId()
    			,workMnginsCommonDTO.getMngInsLstId()
    			,workMnginsCommonDTO.getCompNo()
    	};
    	getJdbcTemplate().update(query.toString(), objects);
		
	}
}