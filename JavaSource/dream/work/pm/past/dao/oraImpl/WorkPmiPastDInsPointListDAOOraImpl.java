package dream.work.pm.past.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.pm.past.dao.WorkPmiPastDInsPointListDAO;
import dream.work.pm.past.dto.WorkPmiPastDInsCommonDTO;

/**
 * WorkPmiPastDInsPoint Page - List DAO implements
 * @author youngjoo38
 * @version $Id: WorkPmiPastDInsPointListDAOOraImpl.java,v 1.0 2017/08/22 15:19:40 youngjoo38 Exp $
 * @since 1.0
 * 
 * @spring.bean id="workPmiPastDInsPointListDAOTarget"
 * @spring.txbn id="workPmiPastDInsPointListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkPmiPastDInsPointListDAOOraImpl  extends BaseJdbcDaoSupportOra implements WorkPmiPastDInsPointListDAO
{
    public List findList(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                        ");
        query.append("  ''                          seqNo           ");
        query.append("  ,''                         isDelCheck      ");
        query.append("  , x.pm_point_id             pmPointId       ");
        query.append("  , x.pm_id                   pmId            ");
        query.append("  , x.step_num                stepNum         ");
        query.append("  , x.eqasmb_id               eqAsmbId        ");
        query.append("  , CASE WHEN x.eqasmb_id IS NULL             ");
        query.append("         THEN x.eqasmb_desc                   ");
        query.append("         ELSE (SELECT a.description           ");
        query.append("               FROM TAEQASMB a                ");
        query.append("               WHERE a.comp_no = x.comp_no    ");
        query.append("               AND a.eqasmb_id = x.eqasmb_id) ");
        query.append("         END                  eqAsmbDesc      ");
        query.append("  , x.check_point             checkPoint      ");
        query.append("  , x.check_method            checkMethod     ");
        query.append("  , x.fit_basis               fitBasis        ");
        query.append("  , x.check_type              checkTypeId     ");
        query.append("  , SFACODE_TO_DESC(x.check_type, 'CHECK_TYPE', 'SYS', '"+user.getCompNo()+"','"+user.getLangId()+"')        checkType      ");
        query.append("  , x.check_min               checkMin        ");
        query.append("  , x.check_basis_val         checkBasisVal   ");
        query.append("  , x.check_max               checkMax        ");
        query.append("  , x.uom                     uom             ");
        query.append("  , x.is_active               isActive        ");
        query.append("  , y.pminsdpoint_id             pmInsDPointId       ");
        query.append("FROM TAPMPOINT x JOIN VWPMINSDPOINT y     ");
        query.append("ON x.pm_point_id = y.pm_point_id      ");
        query.append("WHERE  1=1                                    ");
        
        query.append(this.getWhere(workPmiPastDInsCommonDTO, user));
        query.getOrderByQuery("x.step_num", workPmiPastDInsCommonDTO.getOrderBy(), workPmiPastDInsCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(workPmiPastDInsCommonDTO.getIsLoadMaxCount(), workPmiPastDInsCommonDTO.getFirstRow()));
    }

    private String getWhere(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if (!"".equals(workPmiPastDInsCommonDTO.getPmInsDPointId()))
        {
            query.getAndQuery("y.pminsdpoint_id", workPmiPastDInsCommonDTO.getPmInsDPointId());
        }

        query.getAndQuery("y.pminsdlist_id", workPmiPastDInsCommonDTO.getPmInsDListId());
        
        return query.toString();
    }

    public String findTotalCount(WorkPmiPastDInsCommonDTO workPmiPastDInsCommonDTO, User user) {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                ");
        query.append("       COUNT(1)                       ");
        query.append("FROM TAPMPOINT x JOIN VWPMINSDPOINT y     ");
        query.append("ON x.pm_point_id = y.pm_point_id      ");
        query.append("WHERE  1=1                            ");
        query.append(this.getWhere(workPmiPastDInsCommonDTO,user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }    
}
