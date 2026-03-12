package enhance.kac.rcm.pmtask.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import enhance.kac.rcm.pmtask.dao.RcmPmtaskPointDetailDAO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointCommonDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointDetailDTO;
import enhance.kac.rcm.pmtask.dto.RcmPmtaskPointListDTO;

/**
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="rcmPmtaskPointDetailDAOTarget"
 * @spring.txbn id="rcmPmtaskPointDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class RcmPmtaskPointDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements RcmPmtaskPointDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param rcmPmtaskPointCommonDTO
     * @param loginUser
     * @return
     */
    public RcmPmtaskPointDetailDTO findDetail(RcmPmtaskPointListDTO rcmPmtaskPointListDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo=  loginUser.getCompNo();
        
        query.append("SELECT																		");
        query.append("		y.stwrk_point_id 			stwrkPointId								");
        query.append("		,y.stwrk_point_no 			stwrkPointNo								");
        query.append("		,z.description	 			stwrkDesd									");
        query.append("		,y.check_point 				checkPoint									");
        query.append("		,y.check_method 			checkMethod									");
        query.append("		,y.fit_basis 				fitBasis									");
        query.append("      ,y.check_type 				checkType                                   ");
        query.append("		,SFACODE_TO_DESC(y.check_type,'CHECK_TYPE','SYS','','"+loginUser.getLangId()+"') 			checkTypeDesc	");
        query.append("      ,y.eqasmb_id 				eqasmbId                                    ");
        query.append("      ,(SELECT description FROM TAEQASMB WHERE comp_no = y.comp_no AND eqasmb_id =y.eqasmb_id)	eqAsmbDesc		");
        query.append("      ,y.check_min 				checkMin                                    ");
        query.append("      ,y.check_basis_val 			checkBasisVal                               ");
        query.append("      ,y.check_max 				checkMax                                    ");
        query.append("      ,y.uom                                                                  ");
        query.append("      ,y.is_active 				isActive                                    ");
        query.append("      ,y.cycle                                                      			");
        query.append("		,y.schedule_type 			scheduleType								");
        query.append("      ,SFACODE_TO_DESC(y.schedule_type, 'SCHEDULE_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"')	scheduleTypeDesc	");
        query.append("      ,y.period_type 				periodType      							");
        query.append("      ,SFACODE_TO_DESC(y.period_type, 'PERIOD_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"')		periodTypeDesc      ");
        query.append("      ,y.USAGE                                                      			");
        query.append("		,y.is_force 				isForce										");
        query.append("		,y.is_stopeq 				isStopEq									");
//        query.append("		,y.is_fins 					isFins										");
        query.append("		,y.fins_type 				finsType													");
        query.append("      ,SFACODE_TO_DESC(y.fins_type, 'FINS_TYPE', 'SYS', '"+compNo+"','"+loginUser.getLangId()+"') finsTypeDesc	");
        query.append("		,y.is_funcins 				isFuncins									");
        query.append("		,x.remark																");
        query.append("		,x.rcmpmtaskpoint_id 		rcmpmtaskPointId							");
        query.append("		,z.stwrk_no 				stwrkNo										");
        query.append("FROM  TARCMPMTASKPOINT x INNER JOIN TASTWRKPOINT y							");
        query.append("		ON  x.comp_no = y.comp_no												");
        query.append("		AND x.stwrk_point_no = y.stwrk_point_no									");
        query.append("	INNER JOIN TASTWRKLST z														");
        query.append("		ON  x.comp_no = z.comp_no												");
        query.append("		AND x.stwrk_no = z.stwrk_no												");
        query.append("		AND z.is_last_version = 'Y'												");
        query.append("WHERE  1=1																	");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.rcmpmtaskpoint_id", rcmPmtaskPointListDTO.getRcmpmtaskPointId());
    
        RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO = 
        		(RcmPmtaskPointDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new RcmPmtaskPointDetailDTO()));
        
        return rcmPmtaskPointDetailDTO;
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param rcmPmtaskPointDetailDTO
     * @return
     */
    public int updateDetail(RcmPmtaskPointDetailDTO rcmPmtaskPointDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TARCMPMTASKPOINT  SET	");
    	query.append("    remark          		= ? ");
    	query.append("WHERE rcmpmtaskpoint_id	= ? ");
    	query.append("  AND comp_no       		= ? ");
    	
    	objects = new Object[] {
    	        rcmPmtaskPointDetailDTO.getRemark(),
    	        rcmPmtaskPointDetailDTO.getRcmpmtaskPointId(),
    	        loginUser.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}