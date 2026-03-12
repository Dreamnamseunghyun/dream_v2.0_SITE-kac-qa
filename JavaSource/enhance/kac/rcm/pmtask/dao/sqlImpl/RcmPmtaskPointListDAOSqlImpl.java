package enhance.kac.rcm.pmtask.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.rcm.pmtask.dto.RcmPmtaskCommonDTO;
import enhance.kac.rcm.pmtask.dao.RcmPmtaskPointListDAO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * RCM 예방업무적용 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="rcmPmtaskPointListDAOTarget"
 * @spring.txbn id="rcmPmtaskPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskPointListDAOSqlImpl extends BaseJdbcDaoSupportSql implements RcmPmtaskPointListDAO
{
	/**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param rcmPmtaskPointListDTO
     * @param loginUser
     * @return List
     */
    public List findRcmPmtaskPointList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser)
    { 
        QuerySqlBuffer query = new QuerySqlBuffer(); 
       
        query.append("SELECT																	");
        query.append("		''	 						seqNo									");
        query.append("		,'' 						isDelCheck								");
        query.append("		,x.stwrk_no 				stwrkNo									");
        query.append("		,x.stwrk_point_no 			stwrkPointNo							");
        query.append("		,y.cycle||dbo.SFACODE_TO_DESC(y.period_type, 'PERIOD_TYPE', 'SYS', ?, ?)	cycle		");
        query.append("      ,(SELECT description FROM TAEQASMB WHERE comp_no = x.comp_no AND eqasmb_id =y.eqasmb_id)	eqAsmbDesc 	");
        query.append("		,y.check_point 				checkPoint								");
        query.append("		,y.check_method 			checkMethod								");
        query.append("		,y.fit_basis 				fitBasis								");
        query.append("		,dbo.SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS', '', ?) checkTypeDesc	");
        query.append("		,y.check_min 				checkMin								");
        query.append("		,y.check_basis_val 			checkBasisVal							");
        query.append("		,y.check_max 				checkMax								");
        query.append("		,y.uom 						uom										");
        query.append("		,y.is_active 				isActive								");
        query.append("		,x.rcmpmtaskpoint_id 		rcmpmtaskPointId						");
        query.append("FROM  TARCMPMTASKPOINT x INNER JOIN  TASTWRKPOINT y						");
        query.append("		ON	x.comp_no = y.comp_no											");
        query.append("		AND	x.stwrk_point_no = y.stwrk_point_no								");
        query.append("		AND	y.is_active = 'Y'												");
        query.append("	INNER JOIN TASTWRKLST z 												");
        query.append("		ON	x.comp_no = z.comp_no											");
        query.append("		AND	x.stwrk_no = z.stwrk_no											");
        query.append("		AND	z.is_last_version = 'Y'											");
        query.append("WHERE 1=1                            										"); 
        query.append(this.getWhere(rcmPmtaskCommonDTO,rcmPmtaskPointListDTO,loginUser));
         
        Object[] objects = new Object[] {
        		loginUser.getCompNo()
        		,loginUser.getLangId()
        		,loginUser.getLangId()
        };
        
        return getJdbcTemplate().queryForList(query.toString(), objects);
    } 
    
    /**
     * Filter 조건
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param rcmPmtaskPointListDTO
     * @param user
     * @return
     * @throws Exception
     */
    private String getWhere(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.rcmpmtask_id", rcmPmtaskCommonDTO.getRcmpmtaskId()); 
     // CommonDTO의 equipNo가 있는경우는 상세에서 수정 되어서 List의 한 Row만을 재조회
        if (!"".equals(rcmPmtaskPointListDTO.getRcmpmtaskPointId()))
        {
            query.getAndQuery("x.rcmpmtaskpoint_id", rcmPmtaskPointListDTO.getRcmpmtaskPointId());
            return query.toString();
        }
        return query.toString();
    }
    
    /**
     * 표준항목 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param id
     * @param loginUser
     * @return
     */
    public int deleteList(String id, User loginUser)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE TARCMPMTASKPOINT        ");
        query.append("WHERE  comp_no         	= ?  ");
        query.append("  AND  rcmpmtaskpoint_id  = ?  ");

        Object[] objects = new Object[] {   
        		loginUser.getCompNo(),
                id
                };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: RcmPmtaskPointListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param rcmPmtaskCommonDTO
     * @param rcmPmtaskPointListDTO
     * @param multiKey
     * @return
     */
    public int inputList(RcmPmtaskCommonDTO rcmPmtaskCommonDTO, RcmPmtaskPointListDTO rcmPmtaskPointListDTO, String multiKey)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("INSERT INTO TARCMPMTASKPOINT                      ");
    	query.append("    		(comp_no,          	rcmpmtaskpoint_id,  ");
    	query.append("     		rcmpmtask_id,      	stwrk_no,           ");
    	query.append("     		stwrk_point_no,		remark              ");
    	query.append("    		)                                       ");
    	query.append("SELECT 											");
    	query.append("			?,                	NEXT VALUE FOR SQARCMPMTASKPOINT_ID,	");
    	query.append("     		?,                  x.stwrk_no,         ");
    	query.append("     		y.stwrk_point_no,   ?                   ");
    	query.append(" FROM  	TASTWRKLST x INNER JOIN TASTWRKPOINT y	");
    	query.append(" 			ON  x.comp_no = y.comp_no 				");
    	query.append(" 			AND x.stwrk_id = y.stwrk_id 			");
    	query.append(" 			AND x.is_last_version = 'Y'				");
    	query.append(" WHERE  	x.comp_no = ?							");
    	query.append(" AND  	y.stwrk_point_id = ?					");

    	
    	Object[] objects = new Object[] {
    			rcmPmtaskPointListDTO.getCompNo()
    			,rcmPmtaskCommonDTO.getRcmpmtaskId()
    			,""
    			,rcmPmtaskPointListDTO.getCompNo()
    			,multiKey
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}