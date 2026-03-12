package dream.work.mng.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngBestDetailDAO;
import dream.work.mng.dto.WorkMngBestDetailDTO;
import dream.work.mng.dto.WorkMngBestListDTO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * 수범사례 상세 dao
 * @author  kim21017
 * @version $Id: WorkMngBestDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="workMngBestDetailDAOTarget"
 * @spring.txbn id="workMngBestDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngBestDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngBestDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param airportId
     * @param airportServiceId
     * @param compNo
     * @return
     */
    public WorkMngBestDetailDTO findDetail(WorkMngCommonDTO workMngCommonDTO, WorkMngBestListDTO workMngBestListDTO,User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("SELECT                                                          ");
        query.append("       x.comp_no                        compNo                  ");
        query.append("       ,x.mnginslst_id                   mnginslstId            ");
        query.append("       ,x.mnginsbest_id                  mnginsbestId           ");
        query.append("       ,x.aploc_id                       aplocId                ");
        query.append("       ,x.fdloc_id                       fdlocId                ");
        query.append("		 ,aLoc.description    			aplocDesc                 ");
        query.append("       ,tLoc.full_desc 				fdlocDesc   			  ");
        query.append("       ,x.description                    description            ");
        query.append("       ,x.CONTENTS                       CONTENTS               ");
        query.append("       ,x.REMARK                         REMARK                 ");
        query.append("FROM TAMNGINSBEST x                                             ");
        query.append("	INNER JOIN TAEQLOC tLoc ON x.comp_no = tLoc.comp_no AND x.fdloc_id = tLoc.eqloc_id  ");
        query.append("  INNER JOIN TAEQLOC aLoc ON x.comp_no = aLoc.comp_no AND x.aploc_id = aLoc.eqloc_id 	");
        query.append("WHERE 1=1                                                       ");
        query.getAndQuery("x.comp_no", user.getCompNo());
        query.getAndQuery("x.mnginsbest_id", workMngBestListDTO.getMnginsbestId());
        
        WorkMngBestDetailDTO workMngBestDetailDTO = 
        		(WorkMngBestDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new WorkMngBestDetailDTO()));
        
        return workMngBestDetailDTO;
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int updateDetail(WorkMngBestDetailDTO workMngBestDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("UPDATE TAMNGINSBEST SET                      ");
    	query.append("    aploc_id             =       ?           ");
    	query.append("    ,fdloc_id            =       ?           ");
    	query.append("    ,description         =       ?           ");
    	query.append("    ,CONTENTS            =       ?           ");
    	query.append("    ,REMARK              =       ?           ");
    	query.append("WHERE 1=1                                    ");
    	query.append("AND comp_no              =       ?           ");
    	query.append("AND mnginsbest_id        =       ?           ");

    	Object[] objects = new Object[] {
    	        workMngBestDetailDTO.getAplocId()
                ,workMngBestDetailDTO.getFdlocId()
                ,workMngBestDetailDTO.getDescription()
                ,workMngBestDetailDTO.getContents()
                ,workMngBestDetailDTO.getRemark()
                ,workMngCommonDTO.getCompNo()
                ,workMngBestDetailDTO.getMnginsbestId()
        };
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    
    /**
     * detail insert
     * @author kim21017
     * @version $Id: WorkMngBestDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param workMngBestDetailDTO
     * @param maEqMstrCommonDTO
     * @return
     */
    public int insertDetail(WorkMngBestDetailDTO workMngBestDetailDTO,WorkMngCommonDTO workMngCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	   
    	query.append("INSERT INTO TAMNGINSBEST(                                            ");
    	query.append("        comp_no         ,mnginsbest_id          ,mnginslst_id        ");
    	query.append("        ,aploc_id       ,fdloc_id               ,description         ");
    	query.append("        ,CONTENTS       ,REMARK                                      ");
    	query.append(")VALUES(                                                             ");
    	query.append("        ?               ,?                       ,?                  ");
    	query.append("        ,?              ,?                       ,?                  ");
    	query.append("        ,?              ,?                                           ");
    	query.append(")     ");

    	
    	Object[] objects = new Object[] {
    	        workMngCommonDTO.getCompNo()
    	        ,workMngBestDetailDTO.getMnginsbestId()
    	        ,workMngCommonDTO.getMnginslstId()
    	        ,workMngBestDetailDTO.getAplocId()
    	        ,workMngBestDetailDTO.getFdlocId()
    	        ,workMngBestDetailDTO.getDescription()
    	        ,workMngBestDetailDTO.getContents()
    	        ,workMngBestDetailDTO.getRemark()
        };
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}