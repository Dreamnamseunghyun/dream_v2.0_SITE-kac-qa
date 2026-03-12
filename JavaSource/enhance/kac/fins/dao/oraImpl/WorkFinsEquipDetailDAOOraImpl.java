package enhance.kac.fins.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.fins.dao.WorkFinsEquipDetailDAO;
import enhance.kac.fins.dto.WorkFinsEquipDetailDTO;
import enhance.kac.fins.dto.WorkFinsCommonDTO;
import enhance.kac.fins.dto.WorkFinsEquipListDTO;

/**
 * 비행검사 item 상세 dao
 * @author  kim21017
 * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workFinsEquipDetailDAOTarget"
 * @spring.txbn id="workFinsEquipDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkFinsEquipDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkFinsEquipDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipListDTO
     * @param workFinsCommonDTO
     * @return
     */
    public WorkFinsEquipDetailDTO findDetail(WorkFinsEquipListDTO workFinsEquipListDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = workFinsCommonDTO.getCompNo();
        
        query.append("SELECT											");
        query.append("       x.finseqlst_id			AS finsEqlstId		");
        query.append("       ,y.description			AS equipDesc		");
        query.append("       ,(SELECT z.full_desc FROM TAEQLOC z WHERE y.eqloc_id= z.eqloc_id AND x.comp_no=y.comp_no)	AS eqLocDesc	");
        query.append("       ,(SELECT z.full_desc FROM TAEQCTG z WHERE y.eqctg_id= z.eqctg_id AND x.comp_no=y.comp_no)	AS eqTypeDesc	");
        query.append("       ,x.pre_ins_date	    AS preInsDate		");
        query.append("       ,x.pos_ins_date		AS posInsDate		");
        query.append("       ,x.rslt_ins_date		AS rsltInsDate		");
        query.append("       ,x.remark		        AS remark			");
        query.append("       ,x.equip_id	    	AS equipId			");
        query.append("       ,x.is_fail	    		AS isFail			");
        query.append("FROM TAFINSEQLST x, TAEQUIPMENT y					");
        query.append("WHERE x.equip_id= y.equip_id						");
        query.append("AND x.comp_no= y.comp_no							");
        query.append("AND x.comp_no = '"+compNo+"'						");
        
        query.getAndQuery("x.finslst_id", workFinsCommonDTO.getFinslstId());
        query.getAndQuery("x.finseqlst_id", workFinsEquipListDTO.getFinsEqLstId());
    
        WorkFinsEquipDetailDTO workFinsEquipDetailDTO1 = 
        		(WorkFinsEquipDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkFinsEquipDetailDTO()));
        
        return workFinsEquipDetailDTO1;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int updateDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAFINSEQLST SET				");
    	query.append("	pre_ins_date				= ?,	");
    	query.append("	pos_ins_date			    = ?,	");
    	query.append("	rslt_ins_date				= ?,	");
    	query.append("	remark				     	= ?,	");
    	query.append("	is_fail				     	= ?,	");
    	query.append("	equip_id					= ?		");
    	query.append("WHERE finslst_id 				= ?		");
    	query.append("  AND finseqlst_id			= ? 	");
    	query.append("  AND comp_no					= ? 	");
    	
    	Object[] objects = new Object[] {
    			workFinsEquipDetailDTO.getPreInsDate()
    			,workFinsEquipDetailDTO.getPosInsDate()
    			,workFinsEquipDetailDTO.getRsltInsDate()
    			,workFinsEquipDetailDTO.getRemark()
    			,workFinsEquipDetailDTO.getIsFail()
    			,workFinsEquipDetailDTO.getEquipId()
    			,workFinsCommonDTO.getFinslstId()
    			,workFinsEquipDetailDTO.getFinsEqlstId()
    			,workFinsCommonDTO.getCompNo()
    			
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkFinsEquipDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workFinsEquipDetailDTO
     * @param workFinsCommonDTO
     * @return
     */
    public int insertDetail(WorkFinsEquipDetailDTO workFinsEquipDetailDTO, WorkFinsCommonDTO workFinsCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query.append("INSERT INTO TAFINSEQLST (								");
    	query.append("	comp_no,		finseqlst_id,	    finslst_id,		");
    	query.append("	equip_id,     	pre_ins_date,		pos_ins_date,	");
    	query.append("	rslt_ins_date,	remark,             eqloc_id,		");
    	query.append("	is_fail												");
    	query.append("	)	VALUES				(							");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					?,				");
    	query.append("	?,				?,					(SELECT y.eqloc_id FROM TAEQUIPMENT y WHERE y.comp_no=? AND y.equip_id=?),	");
    	query.append("	?													");
    	query.append("	)													");
    	
    	Object[] objects = new Object[] {
    			workFinsCommonDTO.getCompNo()
    			,workFinsEquipDetailDTO.getFinsEqlstId()
    			,workFinsCommonDTO.getFinslstId()
    			,workFinsEquipDetailDTO.getEquipId()
    			,workFinsEquipDetailDTO.getPreInsDate()
    			,workFinsEquipDetailDTO.getPosInsDate()
    			,workFinsEquipDetailDTO.getRsltInsDate()
    			,workFinsEquipDetailDTO.getRemark()
    			,workFinsCommonDTO.getCompNo()
    			,workFinsEquipDetailDTO.getEquipId()
    			,workFinsEquipDetailDTO.getIsFail()
    			
    			
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
	@Override
	public void deleteGarbageLocation(WorkFinsEquipDetailDTO workFinsEquipDetailDTO,
			WorkFinsCommonDTO workFinsCommonDTO) {
		QueryBuffer query = new QueryBuffer();

		query.append("DELETE						");
		query.append("FROM  TAFINSEQLST x			");
		query.append("WHERE x.eqloc_id 		!= ?	");
		query.append("AND   x.finslst_id	= ?		");
		query.append("AND   x.comp_no		= ?		");


    	
    	Object[] objects = new Object[] {
    			workFinsCommonDTO.getEqlocId()
    			,workFinsCommonDTO.getFinslstId()
    			,workFinsCommonDTO.getCompNo()
    	};
    	getJdbcTemplate().update(query.toString(), objects);
		
	}
}