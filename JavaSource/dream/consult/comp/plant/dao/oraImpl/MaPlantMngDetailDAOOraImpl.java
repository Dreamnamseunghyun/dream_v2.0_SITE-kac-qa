package dream.consult.comp.plant.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.consult.comp.plant.dao.MaPlantMngDetailDAO;
import dream.consult.comp.plant.dto.MaPlantMngCommonDTO;
import dream.consult.comp.plant.dto.MaPlantMngDetailDTO;

/**
 * 회사설정 - 상세 dao
 *
 * @author kim21017
 * @version $Id: MaPlantMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
 * @since 1.0
 * @spring.bean id="maPlantMngDetailDAOTarget"
 * @spring.txbn id="maPlantMngDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPlantMngDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements MaPlantMngDetailDAO
{
    /**
     * detail find
     * @author kim21017
     * @version $Id: MaPlantMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param buttonId
     * @return
     */
    public MaPlantMngDetailDTO findDetail(MaPlantMngCommonDTO maPlantMngCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("SELECT								                                                                ");
        query.append("       x.comp_no			    compNo		                                                            ");
        query.append("       ,(select aa.description from tacomp aa where aa.comp_no = x.comp_no) as compDesc		        ");
        query.append("       ,x.plant			    plantNo		                                                            ");
        query.append("       ,x.description		    plantDesc	                                                            ");
        query.append("       ,x.is_use		        isUse    	                                                            ");
        query.append("FROM   TAPLANT x						                                                                ");
        query.append("WHERE  x.comp_no = '"+maPlantMngCommonDTO.getCompNo()+"'	");
        query.append("    and x.plant = '"+maPlantMngCommonDTO.getPlantNo()+"'	");

        MaPlantMngDetailDTO maPlantMngDetailDTO =
        		(MaPlantMngDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new MaPlantMngDetailDTO()));

        return maPlantMngDetailDTO;
    }
    /**
     * detail insert
     * @author kim21017
     * @version $Id: MaPlantMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param maPlantMngDetailDTO
     * @return
     */
    public int insertDetail(MaPlantMngDetailDTO maPlantMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAPLANT								");
    	query.append("	(comp_no,		plant, description, is_use 		");
    	query.append("	)	VALUES										");
    	query.append("	(?,				?,				?, ?			");
    	query.append("	)												");

    	Object[] objects = new Object[] {
    			maPlantMngDetailDTO.getCompNo()
    			,maPlantMngDetailDTO.getPlantNo()
    			,maPlantMngDetailDTO.getPlantDesc()
    			,maPlantMngDetailDTO.getIsUse()
    	};
    	return getJdbcTemplate().update(query.toString(), objects);
    }
    /**
     * detail update
     * @author kim21017
     * @version $Id: MaPlantMngDetailDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param maPlantMngDetailDTO
     * @return
     */
    public int updateDetail(MaPlantMngDetailDTO maPlantMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("UPDATE TAPLANT SET	");
    	query.append("	description	= ? 	");
    	query.append("	,is_use	= ?     	");
    	query.append("WHERE comp_no = ?		");
    	query.append("  and plant = ?		");

    	Object[] objects = new Object[] {
    			maPlantMngDetailDTO.getPlantDesc()
    			,maPlantMngDetailDTO.getIsUse()
    			,maPlantMngDetailDTO.getCompNo()
    			,maPlantMngDetailDTO.getPlantNo()
    	};

    	return getJdbcTemplate().update(query.toString(), objects);
    }
}