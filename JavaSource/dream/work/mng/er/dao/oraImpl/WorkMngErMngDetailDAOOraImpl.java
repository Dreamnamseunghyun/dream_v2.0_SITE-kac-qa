package dream.work.mng.er.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.er.dao.WorkMngErMngDetailDAO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * 지적사항 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngErMngDetailDAOTarget"
 * @spring.txbn id="workMngErMngDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngErMngDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngErMngDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportLandingId
     * @param compNo
     * @return
     */
    public WorkMngErDetailDTO findDetail(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo=user.getCompNo();
    	
    	query.append("SELECT                                                                                ");
        query.append("         x.comp_no                                                compNo              ");
        query.append("        ,x.mnginser_id                                            mnginserId          ");
        query.append("        ,x.mnginslst_id                                           mnginslstId         ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAMNGINSLST a                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.mnginslst_id=x.mnginslst_id)                        mnginsDesc          ");
        query.append("        ,x.aploc_id                                               aplocId             ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAEQLOC a                                                                ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.eqloc_id=x.aploc_id                                                     ");
        query.append("        AND a.eqloc_lvl_type='F')                                 aplocDesc           ");
        query.append("        ,x.fdloc_id                                               fdlocId             ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAEQLOC a                                                                ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.eqloc_id=x.fdloc_id                                                     ");
        query.append("        AND a.eqloc_lvl_type='L')                                 fdlocDesc           ");
        query.append("        ,x.description                                            description         ");
        query.append("        ,x.tleader                                                tleader             ");
        query.append("        ,x.examiner                                               examiner            ");
        query.append("        ,x.impt_grade                                             imptGrade           ");
        query.append("       ,SFACODE_TO_DESC(x.impt_grade,'IMPT_GRADE','SYS',?,'ko')  imptGradeDesc       ");
        query.append("       ,X.mnginser_status                                         mnginserStatus      ");
        query.append("       ,SFACODE_TO_DESC(x.mnginser_status,'MNGINSER_STATUS','SYS',?,'ko')        mnginserStatusDesc      ");
        query.append("       ,x.nonconformity                                                               ");
        query.append("       ,x.recommend                                                                   ");
        query.append("       ,x.result                                                                      ");
        query.append("FROM TAMNGINSER x                                                                      ");
        query.append("WHERE 1=1                                                                             ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.mnginser_id", workMngErMngCommonDTO.getMnginserId());
        
        
        Object[] objects = new Object[] {
                compNo
                ,compNo
        };
        
        WorkMngErDetailDTO workMngErDetailDTO = 
        		(WorkMngErDetailDTO)getJdbcTemplate().query(query.toString(),objects ,new MwareExtractor(new WorkMngErDetailDTO()));
        
        return workMngErDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngErMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	/*query.append("UPDATE TAMNGINSER SET                    ");
    	query.append("       aploc_id          =   ?           ");
    	query.append("       ,fdloc_id         =   ?           ");
    	query.append("       ,description      =   ?           ");
    	query.append("       ,tleader          =   ?           ");
    	query.append("       ,examiner         =   ?           ");
    	query.append("       ,impt_grade       =   ?           ");
    	query.append("       ,mnginser_status  =   ?           ");
    	query.append("       ,nonconformity    =   ?           ");
    	query.append("       ,recommend        =   ?           ");
    	query.append("       ,result           =   ?           ");
    	query.append("WHERE 1=1                                ");
    	query.append("AND comp_no              =   ?           ");
    	query.append("AND mnginser_id          =   ?           ");*/

    	query.append("UPDATE TAMNGINSER SET                    ");
        query.append("        tleader          =   ?           ");
        query.append("       ,examiner         =   ?           ");
        query.append("       ,impt_grade       =   ?           ");
        query.append("       ,mnginser_status  =   ?           ");
        query.append("       ,recommend        =   ?           ");
        query.append("       ,result           =   ?           ");
        query.append("WHERE 1=1                                ");
        query.append("AND comp_no              =   ?           ");
        query.append("AND mnginser_id          =   ?           ");
    	
    	Object[] objects = new Object[] {
    	        workMngErDetailDTO.getTleader()
                ,workMngErDetailDTO.getExaminer()
                ,workMngErDetailDTO.getImptGrade()
                ,workMngErDetailDTO.getMnginserStatus()
                ,workMngErDetailDTO.getRecommend()
                ,workMngErDetailDTO.getResult()
                ,workMngErDetailDTO.getCompNo()
                ,workMngErDetailDTO.getMnginserId()
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}