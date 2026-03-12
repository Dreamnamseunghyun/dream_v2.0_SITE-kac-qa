package dream.work.mng.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngFieldDetailDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.dto.WorkMngFieldListDTO;

/**
 * 현장 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngFieldDetailDAOTarget"
 * @spring.txbn id="workMngFieldDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngFieldDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngFieldDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportRwyId
     * @param compNo
     * @return
     */
    public WorkMngFieldDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngFieldListDTO workMngFieldListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT            ");
        query.append("         x.comp_no                    compNo                      ");
        query.append("        ,x.mnginsfield_id             mnginsfieldId               ");
        query.append("        ,x.mnginslst_id               mnginslstId                 ");
        query.append("        ,x.mnginsfield_status         mnginsfieldStatus           ");
        query.append("        ,SFACODE_TO_DESC(x.mnginsfield_status,'MNGINSFIELD_STATUS','SYS',?,'ko')  mnginsfieldStatusDesc           ");
        query.append("        ,x.fdloc_id                   fdlocId                     ");
        query.append("        ,x.aploc_id                   aplocId                     ");
        query.append("		 ,aLoc.description    			aplocDesc                   ");
        query.append("       ,tLoc.full_desc 				fdlocDesc   				");
        query.append("        ,x.start_date                 startDate                   ");
        query.append("        ,x.end_date                   endDate                     ");
        query.append("        ,x.REMARK                     REMARK                      ");
        query.append("FROM TAMNGINSFIELD x                                              ");
        query.append("	INNER JOIN TAEQLOC tLoc ON x.comp_no = tLoc.comp_no AND x.fdloc_id = tLoc.eqloc_id  ");
        query.append("  INNER JOIN TAEQLOC aLoc ON x.comp_no = aLoc.comp_no AND x.aploc_id = aLoc.eqloc_id 	");
        query.append("where 1=1                                                         ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.mnginsfield_id", workMngFieldListDTO.getMnginsfieldId());
        
        
        Object[] objects = new Object[] {
                user.getCompNo()
        };
        
        
        WorkMngFieldDetailDTO workMngFieldDetailDTO = 
        		(WorkMngFieldDetailDTO)getJdbcTemplate().query(query.toString(), objects,new MwareExtractor(new WorkMngFieldDetailDTO()));
        
        return workMngFieldDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAMNGINSFIELD SET                         ");
    	query.append("    mnginsfield_status           =       ?       ");
    	query.append("    ,start_date                  =       ?       ");
    	query.append("    ,end_date                    =       ?       ");
    	query.append("    ,REMARK                      =       ?       ");
    	query.append("WHERE 1=1                                        ");
    	query.append("AND comp_no                      =       ?       ");
    	query.append("AND mnginsfield_id               =       ?       ");

    	Object[] objects = new Object[] {
    	        workMngFieldDetailDTO.getMnginsfieldStatus()
    	        ,workMngFieldDetailDTO.getStartDate()
    	        ,workMngFieldDetailDTO.getEndDate()
    	        ,workMngFieldDetailDTO.getRemark()
    	        ,workMngCommonDTO.getCompNo()
    	        ,workMngFieldDetailDTO.getMnginsfieldId()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngFieldDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngFieldDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("INSERT INTO TAMNGINSFIELD(                                                       ");
    	query.append("        comp_no                      ,mnginsfield_id         ,mnginslst_id       ");
    	query.append("        ,mnginsfield_status          ,aploc_id               ,fdloc_id           ");
    	query.append("        ,start_date                  ,end_date               ,REMARK             ");
    	query.append(")VALUES(      ");
    	query.append("        ?                            ,?                      ,?        ");
    	query.append("        ,?                           ,?                      ,?       ");
    	query.append("        ,?                           ,?                      ,?       ");
    	query.append(")     ");

    	
    	Object[] objects = new Object[] {
    	        workMngCommonDTO.getCompNo()
    	        ,workMngFieldDetailDTO.getMnginsfieldId()
    	        ,workMngCommonDTO.getMnginslstId()
    	        ,workMngFieldDetailDTO.getMnginsfieldStatus()
    	        ,workMngFieldDetailDTO.getAplocId()
    	        ,workMngFieldDetailDTO.getFdlocId()
    	        ,workMngFieldDetailDTO.getStartDate()
    	        ,workMngFieldDetailDTO.getEndDate()
    	        ,workMngFieldDetailDTO.getRemark()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}