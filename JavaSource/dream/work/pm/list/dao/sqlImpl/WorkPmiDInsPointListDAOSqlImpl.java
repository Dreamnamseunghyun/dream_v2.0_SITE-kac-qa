package dream.work.pm.list.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import common.util.QuerySqlBuffer;
import dream.work.pm.list.dao.WorkPmiDInsPointListDAO;
import dream.work.pm.list.dto.WorkPmiDInsCommonDTO;

/**
 * WorkPmiDInsPoint Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiDInsPointListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiDInsPointListDAOTarget"
 * @spring.txbn id="workPmiDInsPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiDInsPointListDAOSqlImpl  extends BaseJdbcDaoSupportOra implements WorkPmiDInsPointListDAO
{

    /**
     * grid find
     * @author  youngjoo38
     * @version $Id: workPmiDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return List
     */
    public List findList(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                        ");
        query.append("  ''                          seqNo           ");
        query.append("  ,''                         isDelCheck      ");
        query.append("  , x.pm_point_id             pmPointId       ");
        query.append("  , x.pm_id                   pmId            ");
        query.append("  , x.step_num                stepNum         ");
        query.append("  , x.eqasmb_id               eqAsmbId        ");
        query.append("  , CASE WHEN x.eqasmb_id IS NULL             ");
        query.append("    THEN x.eqasmb_desc                        ");
        query.append("    ELSE (SELECT description                  ");
        query.append("          FROM TAEQASMB                       ");
        query.append("          WHERE comp_no = x.comp_no           ");
        query.append("              AND eqasmb_id = x.eqasmb_id)    ");
        query.append("    END                       eqAsmbDesc      ");
        query.append("  , x.check_point             checkPoint      ");
        query.append("  , x.check_method            checkMethod     ");
        query.append("  , x.fit_basis               fitBasis        ");
        query.append("  , x.check_type              checkTypeId     ");
        query.append("  , SFACODE_TO_DESC(x.check_type, 'CHECK_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"')        checkTypeDesc      ");
        query.append("  , x.check_min               checkMin        ");
        query.append("  , x.check_basis_val         checkBasisVal   ");
        query.append("  , x.check_max               checkMax        ");
        query.append("  , x.uom                     uom             ");
        query.append("  , x.is_active               isActive        ");
        query.append("  , y.pminsdpoint_id             pmInsDPointId       ");
        query.append("FROM TAPMPOINT x JOIN TAPMINSDPOINT y     ");
        query.append("ON x.pm_point_id = y.pm_point_id      ");
        query.append("WHERE  1=1                                    ");
        
        query.append(this.getWhere(workPmiDInsCommonDTO, user));
        query.getOrderByQuery("x.step_num", workPmiDInsCommonDTO.getOrderBy(), workPmiDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiDInsCommonDTO.getIsLoadMaxCount(), workPmiDInsCommonDTO.getFirstRow()));
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        if (!"".equals(workPmiDInsCommonDTO.getPmInsDPointId()))
        {
            query.getAndQuery("y.pminsdpoint_id", workPmiDInsCommonDTO.getPmInsDPointId());
        }

        query.getAndQuery("y.pminsdlist_id", workPmiDInsCommonDTO.getPmInsDListId());
        
        return query.toString();
    }

    /**
     * Filter 조건
     * @author  youngjoo38
     * @version $Id: workPmiDInsPointListDAO.java,v 1.0 2017/08/22 15:20:12 youngjoo38 Exp $
     * @since   1.0
     * 
     * @param workPmiDInsCommonDTO
     * @return
     * @throws Exception
     */
    public int deleteList(String id, User user) throws Exception
    {
        QuerySqlBuffer query = new QuerySqlBuffer();

        query.append("DELETE FROM TAPMINSDPOINT   ");
        query.append("WHERE pminsdpoint_id = ?   ");
        query.append("  AND comp_no = ?       ");
        
        Object[] objects = new Object[] {   
                id
                ,user.getCompNo()
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public String findTotalCount(WorkPmiDInsCommonDTO workPmiDInsCommonDTO, User user) {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("SELECT                                ");
        query.append("       COUNT(1)                       ");
        query.append("FROM TAPMPOINT x JOIN TAPMINSDPOINT y     ");
        query.append("ON x.pm_point_id = y.pm_point_id      ");
        query.append("WHERE  1=1                            ");
        query.append(this.getWhere(workPmiDInsCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
