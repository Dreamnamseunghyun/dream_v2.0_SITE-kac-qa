package enhance.kac.edu.hist.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.hist.dao.EduHistUsrworkListDAO;
import enhance.kac.edu.hist.dto.EduHistCommonDTO;
import enhance.kac.edu.hist.dto.EduHistUsrworkListDTO;

/**
 * 교육훈련기록 업무이력  dao
 * @author  kim21017
 * @version $Id: EduHistUsrworkListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduHistUsrworkListDAOTarget"
 * @spring.txbn id="eduHistUsrworkListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduHistUsrworkListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduHistUsrworkListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: EduHistUsrworkListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param eduHistCommonDTO
     * @param loginUser
     * @return List
     */
    public List findList(EduHistCommonDTO eduHistCommonDTO, EduHistUsrworkListDTO eduHistUsrworkListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT													");
        query.append("       '' 								seqNo			");
        query.append("       ,'' 								isDelCheck		");
        query.append("       ,SFAIDTODESC(x.dept_id, '', 'DEPT' , ?) deptDesc   ");
        query.append("       ,(SELECT description 								");
        query.append("       	 FROM TAEQUIPMENT 								");
        query.append("       	WHERE comp_no = x.comp_no						");
        query.append("       	  AND equip_id = x.equip_id)	equipDesc		");
        query.append("       ,x.start_date 						startDate		");
        query.append("       ,x.end_date 						endDate			");
        query.append("       ,x.remark 											");
        query.append("       ,x.eduusrwork_id					eduUsrworkId	");
        query.append("FROM   TAEDUUSRWORK x 	 								");
        query.append("WHERE 1=1													");
        query.append(this.getWhere(eduHistCommonDTO,eduHistUsrworkListDTO,loginUser));
        query.append("ORDER BY x.eduusrwork_id DESC								");
        
        Object[] objects = new Object[] {   
        		loginUser.getCompNo()
                };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: EduHistUsrworkListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAEDUUSRWORK				");
    	query.append("WHERE  eduusrwork_id 	= '"+id+"'		");
    	query.append("  AND  comp_no		= '"+compNo+"'	");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    public int deleteUsrplan(String id, String empId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAEDUUSRPLAN z 																		");
    	query.append("WHERE	 z.comp_no = ? 																				");
    	query.append("AND	 z.emp_id  = ? 																				");
    	query.append("AND 	 z.educrslst_id IN ( 																		");
    	query.append("				SELECT x.educrslst_id  																");
    	query.append("				FROM   TAEDUCRSEQ x INNER JOIN TAEQUIPMENT y 										");
    	query.append("					   	 ON x.comp_no = y.comp_no     												");
    	query.append("        			   	 AND x.eqctg_id = y.eqctg_id   												");
    	query.append("				WHERE  1=1 																			");
    	query.append("				AND    y.equip_id = (SELECT equip_id FROM TAEDUUSRWORK WHERE eduusrwork_id = ?) 	");
    	query.append("		 		) 																					");
    	query.append("AND NOT EXISTS (SELECT 1 FROM TAEDUUSRSCHED aa WHERE aa.eduusrplan_id = z.eduusrplan_id)   		");
    	
    	Object[] objects = new Object[] {   
    			compNo
    			,empId
    			,id
                };

    	return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int deleteUsrcert(String id, String empId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAEDUUSRCERT  																				");
    	query.append("WHERE  comp_no = ? 																						");
    	query.append("AND  	 emp_id = ? 																						");
    	query.append("AND 	 educrscert_id IN ( 																				");
    	query.append("						   SELECT z.educrscert_id  															");
    	query.append("						   FROM   TAEDUCRSEQ x INNER JOIN TAEQUIPMENT y 									");
    	query.append("									ON x.comp_no = y.comp_no     											");
    	query.append("        							AND x.eqctg_id = y.eqctg_id 											");
    	query.append("   							  INNER JOIN  TAEDUCRSCERT z 												");
    	query.append("        							ON x.comp_no = z.comp_no 												");
    	query.append("        							AND X.educrslst_id = z.educrslst_id 									");
    	query.append("						   WHERE  1=1 																		");
    	query.append("						   AND 	  y.equip_id = (SELECT equip_id FROM TAEDUUSRWORK WHERE eduusrwork_id = ?)	");
    	query.append("						   AND NOT EXISTS (SELECT 1 														");
    	query.append("				  						   FROM   TAEDUUSRSCHED aa INNER JOIN TAEDUUSRPLAN bb 				");
    	query.append("													ON aa.comp_no = bb.comp_no			 					");
    	query.append("													AND aa.eduusrplan_id = bb.eduusrplan_id 				");
    	query.append("				  						   WHERE  bb.educrslst_id = x.educrslst_id 							");
    	query.append("				 						  ) 																");
    	query.append("						  ) 																				");
    	
    	Object[] objects = new Object[] {   
    			compNo
    			,empId
    			,id
                };
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

    private String getWhere(EduHistCommonDTO eduHistCommonDTO, EduHistUsrworkListDTO eduHistUsrworkListDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.getAndQuery("x.emp_id", eduHistCommonDTO.getEmpId());
    	query.getAndQuery("x.comp_no", loginUser.getCompNo());
    	
    	if (!"".equals(eduHistUsrworkListDTO.getEduUsrworkId()))
        {
            query.getAndQuery("x.eduusrwork_id", eduHistUsrworkListDTO.getEduUsrworkId());
            return query.toString();
        }
    	
    	return query.toString();
    }
}