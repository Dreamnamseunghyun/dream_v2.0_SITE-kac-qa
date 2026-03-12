package dream.consult.comp.list.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.consult.comp.list.dao.MaCompMngDetailDAO;
import dream.consult.comp.list.dto.MaCompMngCommonDTO;
import dream.consult.comp.list.dto.MaCompMngDetailDTO;

/**
 * 회사설정 - 상세 dao
 * 
 * @author kim21017
 * @version $Id: MaCompMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maCompMngDetailDAOTarget"
 * @spring.txbn id="maCompMngDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaCompMngDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaCompMngDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaCompMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param buttonId
     * @return
     */
    public MaCompMngDetailDTO findDetail(MaCompMngCommonDTO maCompMngCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT								                                                 ");
        query.append("       x.comp_no			compNo		                                                 ");
        query.append("       ,x.description		compDesc	                                                 ");
        query.append("       ,x.ct_path			ctPath		                                                 ");
        query.append("		 ,SFACODE_TO_DESC(x.ct_path,'CT_PATH','SYS','','"+user.getLangId()+"') ctPathDesc");
        query.append("		 ,x.init_ct_path_yn	initCtPathYn 	                                             ");
        query.append("       ,x.is_use          isUse				                                         ");
        query.append("FROM   TACOMP x						                                                 ");
        query.append("WHERE  x.comp_no = '"+maCompMngCommonDTO.getCompNo()+"'	");
    
        MaCompMngDetailDTO maCompMngDetailDTO = 
        		(MaCompMngDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaCompMngDetailDTO()));
        
        return maCompMngDetailDTO;
    }
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaCompMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCompMngDetailDTO
     * @return
     */
    public int insertDetail(MaCompMngDetailDTO maCompMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TACOMP(								                        ");
    	query.append("	comp_no,		description,	ct_path, init_ct_path_yn, is_use  		");
    	query.append("	)	VALUES(										                        ");
    	query.append("	?,				?,				?,          ?,           ?              ");
    	query.append("	)												                        ");
    	
    	Object[] objects = new Object[] {
    			maCompMngDetailDTO.getCompNo()
    			,maCompMngDetailDTO.getCompDesc()
    			,maCompMngDetailDTO.getCtPath()
    			,maCompMngDetailDTO.getInitCtPathYn()
    			,maCompMngDetailDTO.getIsUse()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaCompMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param maCompMngDetailDTO
     * @return
     */
    public int updateDetail(MaCompMngDetailDTO maCompMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TACOMP SET		        ");
    	query.append("	description	        = ?	    ");
    	query.append("	,init_ct_path_yn	= ?	    ");
    	query.append("	,ct_path		    = ?		");
    	query.append("	,is_use		        = ?		");
    	query.append("WHERE comp_no = ?		        ");
    	
    	Object[] objects = new Object[] {
    			maCompMngDetailDTO.getCompDesc()
    			,maCompMngDetailDTO.getInitCtPathYn()
    			,maCompMngDetailDTO.getCtPath()
    			,maCompMngDetailDTO.getIsUse()
    			,maCompMngDetailDTO.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), objects);
    }
}