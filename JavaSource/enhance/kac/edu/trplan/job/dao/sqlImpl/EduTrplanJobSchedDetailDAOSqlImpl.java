package enhance.kac.edu.trplan.job.dao.sqlImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.spring.MwareExtractor;
import common.util.QuerySqlBuffer;
import enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedDetailDAO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO;
import enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedListDTO;

/**
 * 직무교육훈련 교과목 상세 dao
 * @author  kim21017
 * @version $Id: EduTrplanJobSchedDetailDAO.java,v 1.0 2015/12/04 08:10:27 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="eduTrplanJobSchedDetailDAOTarget"
 * @spring.txbn id="eduTrplanJobSchedDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduTrplanJobSchedDetailDAOSqlImpl extends BaseJdbcDaoSupportSql implements EduTrplanJobSchedDetailDAO
{
    public EduTrplanJobSchedDetailDTO findDetail(EduTrplanJobSchedListDTO eduTrplanJobSchedListDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("SELECT												");
        query.append("       y.equip_id						equipId			");
        query.append("      ,y.item_no						itemNo			");
        query.append("      ,y.description					description		");
        query.append("      ,y.eqctg_id						eqCtgId			");
        query.append("		,(SELECT full_desc								");
        query.append("		    FROM TAEQCTG								");
        query.append("		   WHERE comp_no = y.comp_no					");
        query.append("		     AND eqctg_id = y.eqctg_id)	eqCtgDesc		");
        query.append("      ,y.eqloc_id						eqLocId			");
        query.append("		,(SELECT full_desc								");
        query.append("		    FROM TAEQLOC								");
        query.append("		   WHERE comp_no = y.comp_no					");
        query.append("		     AND eqloc_id = y.eqloc_id)	eqLocDesc		");
        query.append("      ,y.eq_status					eqStatusId		");
        query.append("		,SFACODE_TO_DESC(y.eq_status,'EQ_STATUS','SYS','','"+user.getLangId()+"') eqStatusDesc");
        query.append("      ,x.remark 						remark			");
        query.append("      ,x.rcmeq_id 					rcmEqId			");
        query.append("FROM   TARCMEQ x INNER JOIN TAEQUIPMENT y	    		");
        query.append("	ON 	 x.comp_no = y.comp_no							");
        query.append(" AND   x.equip_id = y.equip_id						");
//        query.append("WHERE	 x.rcmeq_id 		= '"+rcmEqId+"'				");
//        query.append("  AND  x.rcmlist_id		= '"+rcmListId+"'			");
//        query.append("  AND  x.comp_no			= '"+user.getCompNo()+"'	");
    
        EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO = 
        		(EduTrplanJobSchedDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new EduTrplanJobSchedDetailDTO()));
        
        return eduTrplanJobSchedDetailDTO;
    }

    public int updateDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("UPDATE TARCMEQ SET				");
    	query.append("	equip_id				= ?,	");
    	query.append("	eqctg_id				= ?,	");
    	query.append("	eqloc_id				= ?,	");
    	query.append("	remark					= ?		");
    	query.append("WHERE rcmeq_id		    = ?	    ");
    	query.append("  AND comp_no			    = ?		");
    	
    	Object[] objects = new Object[] {
    	        user.getCompNo()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }
    
    public int insertDetail(EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();

    	query.append("INSERT INTO TARCMEQ					");
    	query.append("	(comp_no,	rcmlist_id,	rcmeq_id,	");
    	query.append("	 equip_id,	eqctg_id,	eqloc_id,	");
    	query.append("	 remark								");
    	query.append("	)VALUES								");
    	query.append("	(?,			?,			?,			");
    	query.append("	 ?,			?,			?,			");
    	query.append("	 ?									");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    	        user.getCompNo()
    			,eduTrplanJobSchedDetailDTO.getRemark()
    	};
    	
    	return getJdbcTemplate().update(query.toString(), getObject(objects));
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedDetailDAO#completeDetail(enhance.kac.edu.trplan.job.dto.EduTrplanJobSchedDetailDTO, common.bean.User)
     */
    @Override
    public int completeDetail(
            EduTrplanJobSchedDetailDTO eduTrplanJobSchedDetailDTO, User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }

    /* (non-Javadoc)
     * @see enhance.kac.edu.trplan.job.dao.EduTrplanJobSchedDetailDAO#checkSpecialDetail(enhance.kac.edu.trplan.job.dto.EduTrplanJobCommonDTO, common.bean.User)
     */
    @Override
    public int checkSpecialDetail(EduTrplanJobCommonDTO eduTrplanJobCommonDTO,
            User user)
    {
        // TODO Auto-generated method stub
        return 0;
    }
}