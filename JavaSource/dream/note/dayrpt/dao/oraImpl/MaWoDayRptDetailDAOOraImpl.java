package dream.note.dayrpt.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.note.dayrpt.dao.MaWoDayRptDetailDAO;
import dream.note.dayrpt.dto.MaWoDayRptCommonDTO;
import dream.note.dayrpt.dto.MaWoDayRptDetailDTO;
import dream.pers.appreq.dto.AppReqDetailDTO;

/**
 *  - 상세 dao
 * 
 * @author kim21017
 * @version $Id: $
 * @since 1.0
 * @spring.bean id="maWoDayRptDetailDAOTarget"
 * @spring.txbn id="maWoDayRptDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoDayRptDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaWoDayRptDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureCommonDTO
     * @param loginUser
     * @return
     */
    public MaWoDayRptDetailDTO findDetail(MaWoDayRptCommonDTO maWoDayRptCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT                                                   		");
        query.append("        x.plan_date 							planDate        ");
        query.append("        ,x.wrkdayrpt_id 						wrkDayRptId     ");
        query.append("        ,x.emp_id								empId			");
        query.append("        ,(SELECT a.emp_name                              		");
        query.append("         FROM TAEMP a                                    		");
        query.append("         WHERE a.comp_no = x.comp_no                     		");
        query.append("           AND a.emp_id = x.emp_id)           empDesc  		");
        query.append("        ,x.title 								title           ");
        query.append("        ,x.contents 							contents        ");
        query.append("        ,x.wrk_date 							wrkDate         ");
        query.append("        ,x.wrk_time 							workTime        ");
        query.append("        ,x.wrkdayrpt_status					wrkDayRptStatus ");
        query.append("        ,SFACODE_TO_DESC(x.wrkdayrpt_status,'WRKDAYRPT_STATUS','SYS','','"+loginUser.getLangId()+"')	wrkDayRptStatusDesc  ");
        query.append("        ,x.dept_id 							deptId          ");
        query.append("        ,(SELECT a.description                           		");
        query.append("         FROM TADEPT a                                   		");
        query.append("         WHERE a.comp_no = x.comp_no                     		");
        query.append("           AND a.dept_id = x.dept_id)         deptDesc 		");
        query.append("        ,x.start_date 						startDate       ");
        query.append("        ,x.end_date 							endDate         ");
        query.append("        ,x.plan_time 							planTime        ");
        query.append("        ,x.plan_contents 						planContents	");
        query.append("        ,x.wrkdayrpt_type 					wrkdayrptType	");
        query.append("        ,SFACODE_TO_DESC(x.wrkdayrpt_type,'WRKDAYRPT_TYPE','SYS','','"+loginUser.getLangId()+"')	wrkdayrptTypeDesc  ");
        query.append("        ,x.eqloc_id 							eqLocId         ");
        query.append("		 ,(SELECT a.full_desc 									");
        query.append("		   	 FROM TAEQLOC a 									");
        query.append(" 		   	WHERE a.comp_no = x.comp_no							");
        query.append(" 	 	   	  AND a.eqloc_id = x.eqloc_id)		eqLocDesc 		");
        query.append("FROM TAWRKDAYRPT x                                       ");
        query.append("WHERE 1=1                                                ");
        query.append("    and x.comp_no = ?                                    ");
        query.append("    and x.wrkdayrpt_id = ?                               ");
        
        Object[] objects = new Object[] {
        		loginUser.getCompNo()
        		,maWoDayRptCommonDTO.getWrkDayRptId()
    	};
        
        MaWoDayRptDetailDTO resultDTO = 
        		(MaWoDayRptDetailDTO)getJdbcTemplate().query(query.toString(),objects, new MwareExtractor(new MaWoDayRptDetailDTO()));
        
        return resultDTO;
    }
    
    /**
     * detail update
     * @author kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param IfFailureDetailDTO
     * @return
     */
    public int updateDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAWRKDAYRPT SET		           ");
    	query.append("	     plan_date         = ?             ");
    	query.append("	     ,title            = ?             ");
    	query.append("	     ,wrk_date         = ?             ");
    	query.append("	     ,wrk_time         = ?             ");
    	query.append("	     ,contents         = ?             ");
    	query.append("	     ,start_date       = ?             ");
    	query.append("	     ,end_date         = ?             ");
    	query.append("	     ,plan_time        = ?             ");
    	query.append("	     ,plan_contents    = ?             ");
    	query.append("	     ,wrkdayrpt_type   = ?             ");
    	query.append("WHERE  wrkdayrpt_id      = ?	           ");
    	query.append("  AND comp_no            = ?             ");
    	
    	Object[] objects = new Object[] {
    			maWoDayRptDetailDTO.getPlanDate()
    			,maWoDayRptDetailDTO.getTitle()
    			,maWoDayRptDetailDTO.getWrkDate()
    			,maWoDayRptDetailDTO.getWorkTime()
    			,maWoDayRptDetailDTO.getContents()
    			,maWoDayRptDetailDTO.getStartDate()
    			,maWoDayRptDetailDTO.getEndDate()
    			,maWoDayRptDetailDTO.getPlanTime()
    			,maWoDayRptDetailDTO.getPlanContents()
    			,maWoDayRptDetailDTO.getWrkdayrptType()
    			,maWoDayRptDetailDTO.getWrkDayRptId()
    			,loginUser.getCompNo()
    	};
    	
    	return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertDetail(MaWoDayRptDetailDTO maWoDayRptDetailDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAWRKDAYRPT                            		");
        query.append("  (comp_no        	,wrkdayrpt_id     	,plan_date     	");
        query.append("   ,emp_id        	,dept_id          	,title         	");
        query.append("   ,contents      	,wrk_time         	,start_date    	");
        query.append("   ,end_date     		,plan_time        	,plan_contents	");
        query.append("   ,wrkdayrpt_status	,wrkdayrpt_type		,wrk_date   	");
        query.append("   ,eqloc_id												");
        query.append("  )   VALUES                                       		");
        query.append("  (?,             	?,              	?,         		");
        query.append("   ?,             	?,              	?,         		");
        query.append("   ?,             	?,              	?,         		");
        query.append("   ?,             	?,              	?,              ");
        query.append("   ?,             	?,              	?,              ");
        query.append("   ?											            ");
        query.append("  )                                           		    ");
        
        Object[] objects = new Object[] {
                loginUser.getCompNo()
                ,maWoDayRptDetailDTO.getWrkDayRptId()
                ,maWoDayRptDetailDTO.getPlanDate()
                ,maWoDayRptDetailDTO.getEmpId()
                ,maWoDayRptDetailDTO.getDeptId()
                ,maWoDayRptDetailDTO.getTitle()
                ,maWoDayRptDetailDTO.getContents()
                ,maWoDayRptDetailDTO.getWorkTime()
                ,maWoDayRptDetailDTO.getStartDate()
                ,maWoDayRptDetailDTO.getEndDate()
    			,maWoDayRptDetailDTO.getPlanTime()
    			,maWoDayRptDetailDTO.getPlanContents()
    			,maWoDayRptDetailDTO.getWrkDayRptStatus()
    			,maWoDayRptDetailDTO.getWrkdayrptType()
    			,maWoDayRptDetailDTO.getWrkDate()
    			,maWoDayRptDetailDTO.getEqLocId()
        };
        rtnValue = getJdbcTemplate().update(query.toString(), objects);
        
        return rtnValue;
    }
    
    /**
     * appProcess
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param appReqDetailDTO
     * @return
     */
    public int appProcess(AppReqDetailDTO appReqDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWRKDAYRPT SET                    ");
        query.append("       wrkdayrpt_status   = ?             ");
        query.append("  	,wrk_date     		= TO_CHAR(sysdate, 'YYYYMMDD')	");
        
        if("C".equals(appReqDetailDTO.getApprStatus())) 
        {
            query.append("  	,appr_date     		= TO_CHAR(sysdate, 'YYYYMMDD')    ");
            query.append("      ,appr_by            = "+user.getEmpId()+"   ");
        }
        
        query.append("WHERE  wrkdayrpt_id       = ?             ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getApprStatus()
                , appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    public int withdrawProcess(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAWRKDAYRPT SET                    ");
        query.append("       WRKDAYRPT_STATUS   = 'W'           ");
        query.append("WHERE  wrkdayrpt_id       = ?             ");
        
        Object[] objects = new Object[] {
                appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * 현재 가장 최신버전의 ID값 조회
     * @author hankyul
     * @version $Id: CommRevCommonDTO.java,v 1.0 2017/11/03 16:39:47 hankyul Exp $
     * @since   1.0
     * 
     * @param objectNo
     * @param compNo
     * @return
     */ 
    public List findRptInfo(String objectId, String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 														");
        query.append(" 		 x.pmins_id 		AS pminsId							");
        query.append(" 		 ,y.pm_id			AS pmId							    ");
        query.append("       ,(select a.WRKDAYRPT_TYPE from tawrkdayrpt a where a.comp_no = x.comp_no and a.wrkdayrpt_id = x.wrkdayrpt_id)     WRKDAYRPT_TYPE  ");
        query.append("	FROM TAWRKDAYRPTPM x INNER JOIN TAPMINSLIST y				");
        query.append("	  ON x.comp_no = y.comp_no AND x.pmins_id = y.pminslist_id	");
        query.append(" WHERE x.comp_no 			= '"+compNo+"'						");
        query.append("   AND x.wrkdayrpt_id 	= '"+objectId+"'					");
     
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * 일상점검결과서 id 조회 (TAPMINSDLIST.PMINSDLIST_ID)
     * @author youngjoo38
     * @version $Id$
     * @since   1.0
     * 
     * @param objectNo
     * @param compNo
     * @return
     */ 
    public List findDailyRptInfo(String objectId, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT 														");
        query.append(" 		 x.pmins_id 		AS pminsId							");
        query.append(" 		 ,y.pm_id			AS pmId							    ");
        query.append("       ,(select a.WRKDAYRPT_TYPE from tawrkdayrpt a where a.comp_no = x.comp_no and a.wrkdayrpt_id = x.wrkdayrpt_id)     WRKDAYRPT_TYPE  ");
        query.append("	FROM TAWRKDAYRPTPM x INNER JOIN TAPMINSDLIST y				");
        query.append("	  ON x.comp_no = y.comp_no AND x.pmins_id = y.pminsdlist_id	");
        query.append(" WHERE x.comp_no 			= '"+compNo+"'						");
        query.append("   AND x.wrkdayrpt_id 	= '"+objectId+"'					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
}