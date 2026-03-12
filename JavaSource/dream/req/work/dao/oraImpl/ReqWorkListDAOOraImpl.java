package dream.req.work.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.req.work.dao.ReqWorkListDAO;
import dream.req.work.dto.ReqWorkCommonDTO;

/**
 * 작업요청 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="reqWorkListDAOTarget"
 * @spring.txbn id="reqWorkListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class ReqWorkListDAOOraImpl extends BaseJdbcDaoSupportOra implements ReqWorkListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     *
     * @param reqWorkCommonDTO
     * @return List
     */
    public List findList(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();

            query.append("SELECT									");
	        query.append("		''						seqNo		");
	        query.append("		,''						isDelCheck	");
	        query.append("		,x.woreq_id				woReqId		");
	        query.append("		,x.woreq_no				woReqNo		");
	        query.append("		,									");
	        query.getDate("x.req_date", "reqDate");
	        query.append("		,x.description			reqDesc		");
	        query.append("		,(SELECT a.description				");
	        query.append("			FROM TAEQUIPMENT a				");
	        query.append("			WHERE a.comp_no = x.comp_no		");
	        query.append("			AND	a.equip_id = x.equip_id)	");
	        query.append("								equipDesc	");
	        query.append("		,(SELECT a.full_desc				");
	        query.append("			FROM TAEQLOC a					");
	        query.append("			WHERE a.comp_no = x.comp_no		");
	        query.append("			AND	a.eqloc_id = x.eqloc_id)	");
	        query.append("								eqLocDesc	");
	        query.append("        ,x.woreq_status                              woReqStatus ");
	        query.append("		,SFACODE_TO_DESC(x.woreq_status,'WOREQ_STATUS','SYS','','"+user.getLangId()+"')			woReqStatusDesc	");
	        query.append("		,(SELECT a.emp_name					");
	        query.append("			FROM TAEMP a					");
	        query.append("			WHERE a.comp_no = x.comp_no		");
	        query.append("			AND a.emp_id = x.req_emp_id		");
	        query.append("			)					reqBy	      ");
	        query.append("		,(SELECT a.description			");
	        query.append("		   FROM TADEPT a					");
	        query.append("		   WHERE a.comp_no = x.comp_no		");
	        query.append("		   AND a.dept_id = x.req_dept_id	");
	        query.append("		   )					reqDept		");
            query.append("FROM TAWOREQ x							");
            query.append("WHERE 1 = 1								");
            query.append(this.getWhere(reqWorkCommonDTO,user));
            

            query.getOrderByQuery("x.woreq_id DESC", reqWorkCommonDTO.getOrderBy(), reqWorkCommonDTO.getDirection());
            
            return getJdbcTemplate().queryForList(query.toString(reqWorkCommonDTO.getIsLoadMaxCount(), reqWorkCommonDTO.getFirstRow()));
    }

    
    public String  findTotalCount(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = reqWorkCommonDTO.getCompNo();
        
        query.append("SELECT                                    ");
        query.append("      count(1)                            ");
        query.append("FROM TAWOREQ x                            ");
        query.append("WHERE 1 = 1                               ");
        query.append(this.getWhere(reqWorkCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     *
     * @param reqWorkCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(ReqWorkCommonDTO reqWorkCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        String lang = user.getLangId();

        if (!"".equals(reqWorkCommonDTO.getWoReqId()))
        {
            query.getAndQuery("x.woreq_id", reqWorkCommonDTO.getWoReqId());
            return query.toString();
        }
        query.getAndDateQuery("x.req_date", reqWorkCommonDTO.getFilterReqStartDate(), reqWorkCommonDTO.getFilterReqEndDate());
        query.getSysCdQuery("x.woreq_status", reqWorkCommonDTO.getFilterWoReqStatusId(), reqWorkCommonDTO.getFilterWoReqStatusDesc(), "WOREQ_STATUS", compNo,lang);
        query.getSysCdQuery("x.req_priority", reqWorkCommonDTO.getFilterReqPriorityId(), reqWorkCommonDTO.getFilterReqPriorityDesc(), "REQ_PRIORITY", compNo,lang);
        query.getLikeQuery("x.description", reqWorkCommonDTO.getFilterWoReqDesc());
        query.getLikeQuery("x.request", reqWorkCommonDTO.getFilterRequest());
        if(!"".equals(reqWorkCommonDTO.getFilterEquipId())||!"".equals(reqWorkCommonDTO.getFilterEquipDesc())){
        	query.append("AND x.equip_id IN (SELECT a.equip_id  					");
        	query.append("					FROM TAEQUIPMENT a						");
        	query.append("					WHERE a.comp_no = x.comp_no				");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("a.equip_id", "a.description", reqWorkCommonDTO.getFilterEquipId(), reqWorkCommonDTO.getFilterEquipDesc());
            query.append("					)										");
        }
        query.getEqLocLevelQuery("x.eqloc_id", reqWorkCommonDTO.getFilterEqLocId(), reqWorkCommonDTO.getFilterEqLocDesc(), compNo);
        query.getCodeLikeQuery("x.req_emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.req_emp_id AND a.comp_no='"+compNo+"')",
        		reqWorkCommonDTO.getFilterReqEmpId(), reqWorkCommonDTO.getFilterReqEmpDesc());
        query.getDeptLevelQuery("x.req_dept_id", reqWorkCommonDTO.getFilterReqDeptId(), reqWorkCommonDTO.getFilterReqDeptDesc(), compNo);

        return query.toString();
    }


    public int deleteList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;

        query.append("DELETE FROM TAWOREQ                 ");
        query.append("WHERE woreq_id       = "+id+"       ");
//        query.append("  AND comp_no  = '"+compNo+"'     ");

        rtnValue = this.getJdbcTemplate().update(query.toString());

        return rtnValue;

    }

    public int deleteResList(String id, String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;

        query.append("DELETE FROM TAWOREQRES                ");
        query.append("WHERE woreq_id         = "+id+"       ");

        rtnValue = this.getJdbcTemplate().update(query.toString());

        return rtnValue;

    }

}