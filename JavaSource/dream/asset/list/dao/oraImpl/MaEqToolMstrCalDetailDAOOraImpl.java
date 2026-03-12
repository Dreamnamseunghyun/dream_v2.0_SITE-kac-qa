package dream.asset.list.dao.oraImpl;

import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.asset.list.dao.MaEqToolMstrCalDetailDAO;
import dream.asset.list.dto.MaEqMstrCommonDTO;
import dream.asset.list.dto.MaEqToolMstrCalDetailDTO;

/**
 * 검교정 이력등록 상세 dao
 * @author  euna0207
 * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 2015/12/04 08:10:27 euna0207 Exp $
 * @since   1.0
 * @spring.bean id="maEqToolMstrCalDetailDAOTarget"
 * @spring.txbn id="maEqToolMstrCalDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaEqToolMstrCalDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaEqToolMstrCalDetailDAO
{
    /**
     * detail find
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param equipId
     * @param eqtoolhistId
     * @param compNo
     * @return
     */
    public MaEqToolMstrCalDetailDTO findDetail(String equipId, String compNo, String eqtoolhist_id)
    {
    	QueryBuffer query = new QueryBuffer();
        
    	query.append("SELECT															");
        query.append("x.cal_date 							AS planCalDate				");
        query.append(", x.cal_desc 							AS contents					");
        query.append(", x.cal_no 							AS caliNo					");
        query.append(", x.cal_vendor 						AS caliEnterprise			");
        query.append(", x.equip_id 							AS equipId					");
        query.append(", x.remark 							AS remark					");
        query.append(", x.step_num 							AS stepNum					");
        query.append(", x.is_pass 							AS isPass					");
        query.append(", x.eqtoolhist_id 					AS eqToolHistId				");
        query.append("FROM TAEQTOOLHIST x												");
        query.append("WHERE 1=1															");
        query.append("AND	x.equip_id 				= '"+equipId+"'					");
        query.append("AND	x.comp_no				= '"+compNo+"'					");
        query.append("AND	x.eqtoolhist_id			= '"+eqtoolhist_id+"'				");

        
        MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO = 
        		(MaEqToolMstrCalDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaEqToolMstrCalDetailDTO()));
        
        return maEqToolMstrCalDetailDTO;
    }
    /**
     * detail update
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAEQTOOLHIST SET					");
        query.append("cal_date 			= ?						");
        query.append(",cal_desc 			= ?					");
        query.append(",cal_no 				= ?					");
        query.append(",cal_vendor 			= ?					");
        query.append(",remark 				= ?					");
        query.append(",step_num 			= ?					");
        query.append(",is_pass	 			= ?					");
    	query.append("WHERE equip_id		= ?					");
    	query.append("  AND comp_no			= ?					");
    	query.append("  AND eqtoolhist_id	= ?					");
    	
    	Object[] objects = new Object[] {
    			maEqToolMstrCalDetailDTO.getPlanCalDate()
    			,maEqToolMstrCalDetailDTO.getContents()
    			,maEqToolMstrCalDetailDTO.getCaliNo()
    			,maEqToolMstrCalDetailDTO.getCaliEnterprise()
    			,maEqToolMstrCalDetailDTO.getRemark()
    			,maEqToolMstrCalDetailDTO.getStepNum()
    			,maEqToolMstrCalDetailDTO.getIsPass()
    			,maEqToolMstrCalDetailDTO.getEquipId()
    			,maEqMstrCommonDTO.getCompNo()
    			,maEqToolMstrCalDetailDTO.getEqToolHistId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author euna0207
     * @version $Id: MaEqToolMstrCalDetailDAO.java,v 1.0 20155/12/02 08:25:47 euna0207 Exp $
     * @since   1.0
     * 
     * @param maEqToolMstrCalDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(MaEqToolMstrCalDetailDTO maEqToolMstrCalDetailDTO, MaEqMstrCommonDTO maEqMstrCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEQTOOLHIST				");
    	query.append("	(comp_no,			cal_date,		");
    	query.append("	 cal_desc,			cal_no,			");
    	query.append("	 cal_vendor,		equip_id,		");
    	query.append("	 remark,			step_num,		");
    	query.append("	 is_pass,			eqtoolhist_id	");
    	query.append("	)VALUES								");
    	query.append("	(?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?,					");
    	query.append("	 ?,				?					");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maEqMstrCommonDTO.getCompNo()
    			,maEqToolMstrCalDetailDTO.getPlanCalDate()
    			,maEqToolMstrCalDetailDTO.getContents()
    			,maEqToolMstrCalDetailDTO.getCaliNo()
    			,maEqToolMstrCalDetailDTO.getCaliEnterprise()
    			,maEqMstrCommonDTO.getEquipId()
    			,maEqToolMstrCalDetailDTO.getRemark()
    			,maEqToolMstrCalDetailDTO.getStepNum()
    			,maEqToolMstrCalDetailDTO.getIsPass()
    			,maEqToolMstrCalDetailDTO.getEqToolHistId()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}