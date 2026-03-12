package dream.consult.comp.plant.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.consult.comp.plant.dao.MaPlantMngListDAO;
import dream.consult.comp.plant.dto.MaPlantMngCommonDTO;

/**
 * 회사설정 - 목록 dao
 * @author  kim21017
 * @version $Id: MaPlantMngListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="maPlantMngListDAOTarget"
 * @spring.txbn id="maPlantMngListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaPlantMngListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaPlantMngListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPlantMngListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param maPlantMngCommonDTO
     * @return List
     */
    public List findPlantList(MaPlantMngCommonDTO maPlantMngCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.append("SELECT                   									");
        query.append("       ''                     seqNo						");
        query.append("		 ,''                    isDelCheck					");
        query.append("       ,x.comp_no             compNo      			    ");
        query.append("       ,(select aa.description                            ");
        query.append("        from tacomp aa                                    ");
        query.append("        where x.comp_no = aa.comp_no) as compDesc         ");
        query.append("       ,x.plant               plantNo     			    ");
        query.append("       ,x.description         plantDesc   			    ");
        query.append("       ,x.is_use              isUse        			    ");
        query.append("FROM   TAPLANT x        									");
        query.append("WHERE  1=1               									");
        query.append(this.getWhere(maPlantMngCommonDTO));
        query.append("ORDER by x.comp_no, x.plant       				   		");

        return getJdbcTemplate().queryForList(query.toString());
    }

    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: MaPlantMngListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     *
     * @param maPlantMngCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaPlantMngCommonDTO maPlantMngCommonDTO)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(maPlantMngCommonDTO.getCompNo()) && !"".equals(maPlantMngCommonDTO.getPlantNo()))
        {
            query.getAndQuery("x.comp_no", maPlantMngCommonDTO.getCompNo());
            query.getAndQuery("x.plant", maPlantMngCommonDTO.getPlantNo());
            return query.toString();
        }
        
        query.getAndQuery("x.comp_no", maPlantMngCommonDTO.getFilterCompNo());
        query.getLikeQuery("x.description", maPlantMngCommonDTO.getFilterPlantNo());
        
        return query.toString();
    }

    /**
     * delete
     * @author kim21017
     * @version $Id: MaPlantMngListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     *
     * @param id
     * @return
     */
    public int deletePlant(String compNo, String plant, User user)
    {
    	QueryBuffer query = new QueryBuffer();

    	query.append("DELETE FROM TAPLANT				");
    	query.append("WHERE 1=1                  		");
    	query.append("   and comp_no = '"+compNo+"'		");
    	query.append("   and plant   = '"+plant+"'		");

    	return this.getJdbcTemplate().update(query.toString());
    }
}