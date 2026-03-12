package dream.work.mng.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngErDetailDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngErDetailDTO;
import dream.work.mng.dto.WorkMngErListDTO;

/**
 * 지적사항 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngErDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngErDetailDAOTarget"
 * @spring.txbn id="workMngErDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngErDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngErDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportLandingId
     * @param compNo
     * @return
     */
    public WorkMngErDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngErListDTO workMngErListDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	String compNo=user.getCompNo();
    	
    	query.append("SELECT                                                                                        ");
        query.append("        x.mnginslst_id                                            mnginslstId                 ");
        query.append("       ,x.mnginser_id                                             mnginserId                  ");
        query.append("       ,x.aploc_id                                                aplocId                     ");
        query.append("       ,x.fdloc_id                                                fdlocId                     ");
        query.append("        ,(SELECT a.description                                                                ");
        query.append("       FROM TAEQLOC a                                                                         ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.eqloc_id=x.aploc_id                                                              ");
        query.append("       AND a.eqloc_lvl_type='F')                                  aplocDesc                   ");
        query.append("       ,(SELECT a.full_desc                                                                   ");
        query.append("       FROM TAEQLOC a                                                                         ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.eqloc_id=x.fdloc_id                                                              ");
        query.append("       AND a.eqloc_lvl_type='L')                                  fdlocDesc                   ");
        query.append("       ,x.description                                             description                 ");
        query.append("       ,x.tleader                                                 tleader                     ");
        query.append("       ,(SELECT a.emp_name                                                                    ");
        query.append("       FROM TAEMP a                                                                           ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.emp_name=x.tleader)                                  tleaderDesc                 ");
        query.append("       ,x.examiner                                                examiner                    ");
        query.append("       ,(SELECT a.emp_name                                                                    ");
        query.append("       FROM TAEMP a                                                                           ");
        query.append("       WHERE a.comp_no=x.comp_no                                                              ");
        query.append("       AND a.emp_name=x.examiner)                                 examinerDesc                ");
        query.append("       ,x.impt_grade                                              imptGrade                   ");
        query.append("       ,SFACODE_TO_DESC(x.impt_grade,'IMPT_GRADE','SYS',?,'ko')   imptGradeDesc               ");
        query.append("       ,x.mnginser_status                                         mnginserStatus        ");
        query.append("       ,SFACODE_TO_DESC(x.mnginser_status,'MNGINSER_STATUS','SYS',?,'ko')        mnginserStatusDesc       ");
        query.append("       ,x.nonconformity                                           nonconformity               ");
        query.append("       ,x.recommend                                               recommend                   ");
        query.append("       ,x.result                                                  result                      ");
        query.append("FROM TAMNGINSER x                                                                             ");
        query.append("WHERE 1=1                                                                                     ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.mnginser_id", workMngErListDTO.getMnginserId());
        
        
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
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngErDetailDTO workMngErDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAMNGINSER SET                    ");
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
    	query.append("AND mnginser_id          =   ?           ");

    	Object[] objects = new Object[] {
    	        workMngErDetailDTO.getAplocId()
                ,workMngErDetailDTO.getFdlocId()
                ,workMngErDetailDTO.getDescription()
                ,workMngErDetailDTO.getTleader()
                ,workMngErDetailDTO.getExaminer()
                ,workMngErDetailDTO.getImptGrade()
                ,workMngErDetailDTO.getMnginserStatus()
                ,workMngErDetailDTO.getNonconformity()
                ,workMngErDetailDTO.getRecommend()
                ,workMngErDetailDTO.getResult()
                ,workMngCommonDTO.getCompNo()
                ,workMngErDetailDTO.getMnginserId()
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngErDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngErDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngErDetailDTO workMngErDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAMNGINSER(          ");
    	query.append("         comp_no                 ,mnginser_id                    ,mnginslst_id               ,aploc_id           ");
    	query.append("         ,fdloc_id               ,description                    ,tleader                    ,examiner           ");
    	query.append("         ,impt_grade             ,mnginser_status                ,nonconformity              ,recommend          ");
    	query.append("         ,result      ");
    	query.append(")VALUES(      ");
    	query.append("        ?                        ,?                              ,?                          ,?                      ");
    	query.append("        ,?                       ,?                              ,?                          ,?                  ");
    	query.append("        ,?                       ,?                              ,?                          ,?                  ");
    	query.append("        ,?                                                                                                       ");
    	query.append(")                                                                                                                ");

    	Object[] objects = new Object[] {
    	        workMngCommonDTO.getCompNo()
    	        ,workMngErDetailDTO.getMnginserId()
    	        ,workMngCommonDTO.getMnginslstId()
    	        ,workMngErDetailDTO.getAplocId()
    	        ,workMngErDetailDTO.getFdlocId()
    	        ,workMngErDetailDTO.getDescription()
    	        ,workMngErDetailDTO.getTleader()
    	        ,workMngErDetailDTO.getExaminer()
    	        ,workMngErDetailDTO.getImptGrade()
    	        ,workMngErDetailDTO.getMnginserStatus()
    	        ,workMngErDetailDTO.getNonconformity()
    	        ,workMngErDetailDTO.getRecommend()
    	        ,workMngErDetailDTO.getResult()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}