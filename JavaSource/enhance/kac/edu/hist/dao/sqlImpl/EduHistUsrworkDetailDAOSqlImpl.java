package enhance.kac.edu.hist.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrworkDetailDAO;
import enhance.kac.edu.hist.dto.EduHistUsrworkDetailDTO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;

/**
 * 교육훈련기록 업무이력 상세 dao
 * @author  kim21017
 * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrworkDetailDAOTarget"
 * @spring.txbn id="eduHistUsrworkDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrworkDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduHistUsrworkDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param pmId
     * @param pmEquipId
     * @param compNo
     * @return
     */
    public EduHistUsrworkDetailDTO findDetail(String eduUsrworkId, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT														");
        query.append("       x.dept_id									deptId		");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?)	deptDesc   	");
        query.append("       ,x.equip_id								equipId		");
        query.append("       ,(SELECT description 									");
        query.append("       	 FROM TAEQUIPMENT 									");
        query.append("       	WHERE comp_no = x.comp_no							");
        query.append("       	  AND equip_id = x.equip_id)			equipDesc	");
        query.append("      ,x.start_date								startDate	");
        query.append("      ,x.end_date									endDate		");
        query.append("      ,x.remark 												");
        query.append("      ,x.eduusrwork_id 							eduUsrworkId");
        query.append("FROM   TAEDUUSRWORK x 										");
        query.append("WHERE  x.comp_no			= ?									");
        query.append("  AND  x.eduusrwork_id	= ?									");
    
        Object[] objects = new Object[] {   
        		user.getCompNo()
        		,user.getCompNo()
        		,eduUsrworkId
                };
        
        EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO = 
        		(EduHistUsrworkDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new EduHistUsrworkDetailDTO()));
        
        return eduHistUsrworkDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int updateDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TAEDUUSRWORK SET			");
    	query.append("	equip_id				= ?,	");
    	query.append("	dept_id					= ?,	");
    	query.append("	start_date				= ?,	");
    	query.append("	end_date				= ?,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE eduusrwork_id		= ?	    ");
    	query.append("  AND comp_no			    = ?		");
    	
    	Object[] objects = new Object[] {
    			eduHistUsrworkDetailDTO.getEquipId()
    			,eduHistUsrworkDetailDTO.getDeptId()
    			,eduHistUsrworkDetailDTO.getStartDate()
    			,eduHistUsrworkDetailDTO.getEndDate()
    			,eduHistUsrworkDetailDTO.getRemark()
    			,eduHistUsrworkDetailDTO.getEduUsrworkId()
    			,eduHistCommonDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: EduHistUsrworkDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistUsrworkDetailDTO
     * @param eduHistCommonDTO
     * @return
     */
    public int insertDetail(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEDUUSRWORK					");
    	query.append("	(comp_no,	eduusrwork_id,	emp_id,		");
    	query.append("	 equip_id,	start_date,		end_date,	");
    	query.append("	 dept_id,	remark						");
    	query.append("	)VALUES									");
    	query.append("	(?,			?,				?,			");
    	query.append("	 ?,			?,				?,			");
    	query.append("	 ?,			?							");
    	query.append("	)										");
    	
    	Object[] objects = new Object[] {
    			eduHistCommonDTO.getCompNo()
    			,eduHistUsrworkDetailDTO.getEduUsrworkId()
    			,eduHistCommonDTO.getEmpId()
    			,eduHistUsrworkDetailDTO.getEquipId()
    			,eduHistUsrworkDetailDTO.getStartDate()
    			,eduHistUsrworkDetailDTO.getEndDate()
    			,eduHistUsrworkDetailDTO.getDeptId()
    			,eduHistUsrworkDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    public int insertUsrplan(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEDUUSRPLAN 									");
    	query.append("		(comp_no, 		eduusrplan_id, 		educrslst_id,  	");
    	query.append("		 description, 	educrslst_type, 	edu_inst, 		");
    	query.append("		 emp_id, 		eduplan_status	 				) 	");
    	query.append("SELECT  													");
    	query.append("    	 ? 													");
    	query.append("    	,NEXT VALUE FOR SQAEDUUSRPLAN_ID					");
    	query.append("    	,x.educrslst_id 									");
    	query.append("    	,z.description 										");
    	query.append("    	,z.educrslst_type 									");
    	query.append("    	,z.edu_inst 										");
    	query.append("    	,? 													");
    	query.append("    	,?													");
    	query.append("FROM 	TAEDUCRSEQ x INNER JOIN TAEQUIPMENT y 				");
    	query.append("        	ON x.comp_no = y.comp_no     					");
    	query.append("        	AND x.eqctg_id = y.eqctg_id 					");
    	query.append("    	INNER JOIN TAEDUCRSLST z 							");
    	query.append("        	ON x.comp_no = z.comp_no 						");
    	query.append("        	AND x.educrslst_id = z.educrslst_id   			");
    	query.append("WHERE 1=1 												");
    	query.append("AND 	y.comp_no  = ? 										");
    	query.append("AND 	y.equip_id = ? 										");

    	
    	Object[] objects = new Object[] {
    			eduHistCommonDTO.getCompNo()
    			,eduHistCommonDTO.getEmpId()
    			,"PL"
    			,eduHistCommonDTO.getCompNo()
    			,eduHistUsrworkDetailDTO.getEquipId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    public int insertUsrcert(EduHistUsrworkDetailDTO eduHistUsrworkDetailDTO, EduHistCommonDTO eduHistCommonDTO)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TAEDUUSRCERT 									");
    	query.append("		(comp_no, eduusrcert_id, educrscert_id, emp_id) 	");
    	query.append("SELECT  													");
    	query.append("       ? 													");
    	query.append("      ,NEXT VALUE FOR SQAEDUUSRCERT_ID					");
    	query.append("      ,z.educrscert_id 									");
    	query.append("      ,? 													");
    	query.append("FROM 	TAEDUCRSEQ x INNER JOIN TAEQUIPMENT y 				");
    	query.append("     		ON x.comp_no = y.comp_no     					");
    	query.append("        	AND x.eqctg_id = y.eqctg_id 					");
    	query.append("    	INNER JOIN TAEDUCRSCERT z 							");
    	query.append("        	ON x.comp_no = z.comp_no 						");
    	query.append("        	AND x.educrslst_id = z.educrslst_id    			");
    	query.append("WHERE 1=1 												");
    	query.append("AND 	y.comp_no  = ? 										");
    	query.append("AND 	y.equip_id = ? 										");

    	
    	Object[] objects = new Object[] {
    			eduHistCommonDTO.getCompNo()
    			,eduHistCommonDTO.getEmpId()
    			,eduHistCommonDTO.getCompNo()
    			,eduHistUsrworkDetailDTO.getEquipId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}