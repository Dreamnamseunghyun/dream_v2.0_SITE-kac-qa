package enhance.kac.edu.yearplan.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.pers.appreq.dto.AppReqDetailDTO;
import enhance.kac.edu.yearplan.dao.EduYearPlanHdrDetailDAO;
import enhance.kac.edu.yearplan.dto.EduYearPlanCommonDTO;
import enhance.kac.edu.yearplan.dto.EduYearPlanHdrDetailDTO;

/**
 * 교육훈련계획 - 상세 dao
 * 
 * @author kim21017
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="eduYearPlanHdrDetailDAOTarget"
 * @spring.txbn id="eduYearPlanHdrDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduYearPlanHdrDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements EduYearPlanHdrDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0 
     * 
     * @param eduYearPlanCommonDTO
     * @param loginUser
     * @return
     */
    public EduYearPlanHdrDetailDTO findDetail(EduYearPlanCommonDTO eduYearPlanCommonDTO, User loginUser)
    {
        QueryBuffer query = new QueryBuffer();
        
        
        query.append("SELECT        ");
        query.append("       x.eduyearplan_id eduId       ");
        query.append("      ,x.eduyearplan_no eduNo       ");
        query.append("      ,eduyearplan_status status       ");
        query.append("      ,SFACODE_TO_DESC(x.eduyearplan_status,'EDUYEARPLAN_STATUS','SYS','','"+loginUser.getLangId()+"') statusDesc     ");
        query.append("      ,year year       ");
        query.append("      ,description title       ");
        query.append("      ,remark remark       ");
        query.append("      ,x.revisionhist_id                          revisionhistId                  ");
        query.append("      ,x.revision_status                          revisionStatusId                ");
        query.append("      ,SFACODE_TO_DESC(x.revision_status, 'REVISION_STATUS', 'SYS', '"+loginUser.getCompNo()+"','"+loginUser.getLangId()+"') revisionStatusDesc   ");
        query.append("      ,x.is_last_version                          isLastVersion                   ");
        query.append(" FROM TAEDUYEARPLAN x     ");
        query.append("WHERE  1=1																		");
        query.getAndQuery("x.comp_no", loginUser.getCompNo());
        query.getAndQuery("x.eduyearplan_id", eduYearPlanCommonDTO.getEduId());
    
        EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO = 
        		(EduYearPlanHdrDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduYearPlanHdrDetailDTO()));
        
        return eduYearPlanHdrDetailDTO;
    }
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     */
    public int insertDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAEDUYEARPLAN (  ");
    	query.append("    comp_no                  ");
    	query.append("    ,eduyearplan_id          ");
    	query.append("    ,eduyearplan_no          ");
    	query.append("    ,eduyearplan_status      ");
    	query.append("    ,YEAR                    ");
    	query.append("    ,description             ");
    	query.append("    ,REMARK                  ");
    	query.append("    ,revision_status         ");
    	query.append("    ,is_last_version         ");
    	query.append(") VALUES (                   ");
    	query.append("    ?                        ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append("    ,?                       ");
    	query.append(")                            ");

    	Object[] objects = new Object[] {
    			loginUser.getCompNo()
    			,eduYearPlanHdrDetailDTO.getEduId()
    			,eduYearPlanHdrDetailDTO.getEduId()
    			,"C"
    			,eduYearPlanHdrDetailDTO.getYear()
    			,eduYearPlanHdrDetailDTO.getTitle()
    			,eduYearPlanHdrDetailDTO.getRemark()
    			,"C"
    			,"Y"
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    public int updateDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO, User loginUser)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;
    	
    	query.append("UPDATE                            ");
    	query.append("      TAEDUYEARPLAN               ");
    	query.append("SET                               ");
    	query.append("      YEAR              = ?       ");
    	query.append("      ,description      = ?       ");
    	query.append("      ,REMARK           = ?       ");
    	query.append("WHERE 1=1                         ");
    	query.append("AND   comp_no           = ?       ");
    	query.append("AND   eduyearplan_id    = ?       ");
    	
    	objects = new Object[] {
    	        eduYearPlanHdrDetailDTO.getYear()
    			,eduYearPlanHdrDetailDTO.getTitle()
    			,eduYearPlanHdrDetailDTO.getRemark()
    			,loginUser.getCompNo()
    			,eduYearPlanHdrDetailDTO.getEduId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param eduYearPlanHdrDetailDTO
     * @return
     */
    public int confirmDetail(EduYearPlanHdrDetailDTO eduYearPlanHdrDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	Object[] objects;

    	query.append("UPDATE TAEDUYEARPLAN		");
    	query.append("SET eduyearplan_status = ?	");
    	query.append("WHERE comp_no = ?		");
    	query.append("AND eduyearplan_id  = ?		");
    	
    	objects = new Object[] {
    			"C",
    	        eduYearPlanHdrDetailDTO.getCompNo(),
    	        eduYearPlanHdrDetailDTO.getEduId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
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
    public int appProcess(AppReqDetailDTO appReqDetailDTO)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("UPDATE TAEDUYEARPLAN SET                    ");
        query.append("       eduyearplan_status   = ?             ");
        query.append("WHERE  eduyearplan_id       = ?             ");
        
        Object[] objects = new Object[] {
//                appReqDetailDTO.getApprStatus(),
                "C"
                ,appReqDetailDTO.getObjectId()
        };
        
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}