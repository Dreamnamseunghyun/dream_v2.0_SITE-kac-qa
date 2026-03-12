package dream.work.list.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import dream.work.list.dao.WorkListGnlCaEqDetailDAO;
import dream.work.list.dto.WorkListGnlCaEqDetailDTO;
import dream.work.list.dto.MaWoResultMstrCommonDTO;

/**
 * 작작업상세  - 검교정 - 측정값 상세 dao
 * @author  kim21017
 * @version $Id: WorkListGnlCaEqDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workListGnlCaEqDetailDAOTarget"
 * @spring.txbn id="workListGnlCaEqDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkListGnlCaEqDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements WorkListGnlCaEqDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkListGnlCaEqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param wkOrId
     * @param woCalibValueId
     * @param compNo
     * @return
     */
    public WorkListGnlCaEqDetailDTO findDetail(MaWoResultMstrCommonDTO maWoResultMstrCommonDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT											");
        query.append("       x.wkor_id 				wkOrId,				");
        query.append("       x.wocalibetcvalue_id		woCalibValueId,		");
        query.append("       x.set_value 			setVal,				");
        query.append("		 x.basis_value			basisVal,			");
        query.append("		 x.before_value			befVal,				");
        query.append("		 x.before_diff_value	befDiffVal,			");
        query.append("		 x.after_value			aftVal,				");
        query.append("       x.after_diff_value 	aftDiffVal,			");
        query.append("       x.remark 				remark				");
        query.append("FROM   TAWOCALIBETCVALUE x							");
//        query.append("WHERE	 x.wocalibetcvalue_id 	= '"+woCalibValueId+"'	");
//        query.append("  AND  x.comp_no			= '"+compNo+"'			");
    
        WorkListGnlCaEqDetailDTO workListGnlCaEqDetailDTO = 
        		(WorkListGnlCaEqDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkListGnlCaEqDetailDTO()));
        
        return workListGnlCaEqDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkListGnlCaEqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workListGnlCaEqDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkListGnlCaEqDetailDTO workListGnlCaEqDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAWOCALIBETCVALUE SET			");
    	query.append("	set_value				= ?,	");
    	query.append("	basis_value				= ?,	");
    	query.append("	before_value			= ?,	");
    	query.append("	before_diff_value		= ?,	");
    	query.append("	after_value				= ?,	");
    	query.append("	after_diff_value		= ?,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE wocalibetcvalue_id		= ?		");
    	query.append("  AND comp_no				= ?		");
    	
    	Object[] objects = new Object[] {
//    			workListGnlCaEqDetailDTO.getSetVal(),
//    			workListGnlCaEqDetailDTO.getBasisVal(),
//    			workListGnlCaEqDetailDTO.getBefVal(),
//    			workListGnlCaEqDetailDTO.getBefDiffVal(),
//    			workListGnlCaEqDetailDTO.getAftVal(),
//    			workListGnlCaEqDetailDTO.getAftDiffVal(),
//    			workListGnlCaEqDetailDTO.getRemark(),
//    			workListGnlCaEqDetailDTO.getWoCalibValueId(),
    			maWoResultMstrCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkListGnlCaEqDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workListGnlCaEqDetailDTO
     * @param maWoResultMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkListGnlCaEqDetailDTO workListGnlCaEqDetailDTO, MaWoResultMstrCommonDTO maWoResultMstrCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAWOCALIBETCVALUE					");
    	query.append("	(comp_no,				wocalibetcvalue_id,	");
    	query.append("	 wkor_id,				set_value,			");
    	query.append("	 basis_value,			before_value,		");
    	query.append("	 before_diff_value,		after_value,		");
    	query.append("	 after_diff_value,		remark				");
    	query.append("	)	VALUES									");
    	query.append("	(?,						?,					");
    	query.append("	 ?,						?,					");
    	query.append("	 ?,						?,					");
    	query.append("	 ?,						?,					");
    	query.append("	 ?,						?					");
    	query.append("	)											");
    	
    	Object[] objects = new Object[] {
    			maWoResultMstrCommonDTO.getCompNo(),
//    			workListGnlCaEqDetailDTO.getWoCalibValueId(),
//    			maWoResultMstrCommonDTO.getWkOrId(),
//    			workListGnlCaEqDetailDTO.getSetVal(),
//    			workListGnlCaEqDetailDTO.getBasisVal(),
//    			workListGnlCaEqDetailDTO.getBefVal(),
//    			workListGnlCaEqDetailDTO.getBefDiffVal(),
//    			workListGnlCaEqDetailDTO.getAftVal(),
//    			workListGnlCaEqDetailDTO.getAftDiffVal(),
//    			workListGnlCaEqDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
}