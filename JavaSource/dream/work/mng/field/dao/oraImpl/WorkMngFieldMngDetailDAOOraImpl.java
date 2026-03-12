package dream.work.mng.field.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dto.WorkMngFieldDetailDTO;
import dream.work.mng.field.dao.WorkMngFieldMngDetailDAO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;

/**
 * WorkMng Page - Detail DAO implements
 * @author hyosung
 * @version $Id: WorkMngFieldMngDetailDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngFieldMngDetailDAOTarget"
 * @spring.txbn id="workMngFieldMngDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngFieldMngDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngFieldMngDetailDAO
{
	
    public WorkMngFieldDetailDTO findWorkMngFieldMngDetail(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo = user.getCompNo();
        query.append("SELECT                                                                                                            ");
        query.append("         x.comp_no                                                                    compNo                      ");
        query.append("        ,x.mnginsfield_id                                                             mnginsfieldId               ");
        query.append("        ,x.mnginslst_id                                                               mnginslstId                 ");
        query.append("        ,(SELECT a.description                                                                                    ");
        query.append("        FROM TAMNGINSLST a                                                                                        ");
        query.append("        WHERE a.comp_no=x.comp_no                                                                                 ");
        query.append("        AND a.mnginslst_id=x.mnginslst_id)                                            mnginsDesc                  ");
        query.append("        ,x.mnginsfield_status                                                         mnginsfieldStauts           ");
        query.append("        ,SFACODE_TO_DESC(x.mnginsfield_status,'MNGINSFIELD_STATUS','SYS',?,'ko')      mnginsfieldStatusDesc       ");
        query.append("        ,x.aploc_id                                                                   aplocId                     ");
        query.append("        ,(SELECT a.description                                                                                    ");
        query.append("        FROM TAEQLOC a                                                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no                                                                                 ");
        query.append("        AND a.eqloc_id=x.aploc_id                                                                                 ");
        query.append("        AND a.eqloc_lvl_type='F')                                                     aplocDesc                   ");
        query.append("        ,x.fdloc_id                                                                   fdlocId                     ");
        query.append("        ,(SELECT a.full_desc	                                                                                    ");
        query.append("        FROM TAEQLOC a                                                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no                                                                                 ");
        query.append("        AND a.eqloc_id=x.fdloc_id                                                                                 ");
        query.append("        AND a.eqloc_lvl_type='L')                                                     fdlocDesc                   ");
        query.append("        ,x.start_date                                                                 startDate                   ");
        query.append("        ,x.end_date                                                                   endDate                     ");
        query.append("        ,x.REMARK                                                                     REMARK                      ");
        query.append("FROM TAMNGINSFIELD x                                                                                              ");
        query.append("WHERE 1=1                                                                                                         ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.mnginsfield_id", workMngFieldMngCommonDTO.getMnginsfieldId());
        
        Object[] objects = new Object[] {
        		compNo
    	};
    
        WorkMngFieldDetailDTO workMngFieldDetailDTO = 
        		(WorkMngFieldDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkMngFieldDetailDTO()));
        
        return workMngFieldDetailDTO;
        
    }
    
    
    public int updateWorkMngFieldMngDetail(WorkMngFieldDetailDTO workMngFieldDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;
    	query.append("UPDATE TAMNGINSFIELD SET                        ");
    	query.append("        mnginsfield_status      =         ?     ");
    	query.append("        ,REMARK                 =         ?     ");
    	query.append("WHERE 1=1                                       ");
    	query.append("AND comp_no                     =         ?     ");
    	query.append("AND mnginsfield_id              =         ?     ");

    	Object[] objects = new Object[] {
    	        workMngFieldDetailDTO.getMnginsfieldStatus()
    	        ,workMngFieldDetailDTO.getRemark()
    	        ,user.getCompNo()
    	        ,workMngFieldDetailDTO.getMnginsfieldId()
    	};
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
}