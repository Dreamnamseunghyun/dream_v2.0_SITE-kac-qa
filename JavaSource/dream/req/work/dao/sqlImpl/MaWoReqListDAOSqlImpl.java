package dream.req.work.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import dream.req.work.dao.MaWoReqListDAO;
import dream.req.work.dto.MaWoReqCommonDTO;

/**
 * 작업요청 - 목록 dao
 * @author  kim21017
 * @version $Id:$
 * @since   1.0
 * @spring.bean id="maWoReqListDAOTarget"
 * @spring.txbn id="maWoReqListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaWoReqListDAOSqlImpl extends BaseJdbcDaoSupportSql implements MaWoReqListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqCommonDTO
     * @return List
     */
    public List findList(MaWoReqCommonDTO maWoReqCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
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
	        query.append("		,dbo.SFACODE_TO_DESC(x.woreq_status,'WOREQ_STATUS','SYS','','"+user.getLangId()+"')			woReqStatusDesc	");
	        query.append("		,(SELECT a.emp_name					");
	        query.append("			FROM TAEMP a					");
	        query.append("			WHERE a.comp_no = x.comp_no		");
	        query.append("			AND a.emp_id = x.req_emp_id		");
	        query.append("			)					reqBy       	");
	        query.append("		,(SELECT a.description			");
	        query.append("			FROM TADEPT a					");
	        query.append("			WHERE a.comp_no = x.comp_no		");
	        query.append("			AND a.dept_id = x.req_dept_id	");
	        query.append("			)					reqDept		");
            query.append("FROM TAWOREQ x							");
            query.append("WHERE 1 = 1								");
            query.append(this.getWhere(maWoReqCommonDTO,user));
            query.append("ORDER BY  x.woreq_id desc					");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  kim21017
     * @version $Id:$
     * @since   1.0
     * 
     * @param maWoReqCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaWoReqCommonDTO maWoReqCommonDTO, User user)
    {        
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = user.getCompNo();
        String lang = user.getLangId();
      
        if (!"".equals(maWoReqCommonDTO.getWoReqId()))
        {
            query.getAndQuery("x.woreq_id", maWoReqCommonDTO.getWoReqId());
            return query.toString();
        }
        query.getAndDateQuery("x.req_date", maWoReqCommonDTO.getFilterReqStartDate(), maWoReqCommonDTO.getFilterReqEndDate());
        query.getSysCdQuery("x.woreq_status", maWoReqCommonDTO.getFilterWoReqStatusId(), maWoReqCommonDTO.getFilterWoReqStatusDesc(), "WOREQ_STATUS", compNo,lang);
        query.getLikeQuery("x.description", maWoReqCommonDTO.getFilterWoReqDesc());
        query.getLikeQuery("x.request", maWoReqCommonDTO.getFilterRequest());
        if(!"".equals(maWoReqCommonDTO.getFilterEquipId())||!"".equals(maWoReqCommonDTO.getFilterEquipDesc())){
        	query.append("AND x.equip_id IN (SELECT a.equip_id  					");
        	query.append("					FROM TAEQUIPMENT a						");
        	query.append("					WHERE a.comp_no = x.comp_no				");
        	query.getStringEqualQuery("a.comp_no", compNo);
        	query.getCodeLikeQuery("a.equip_id", "a.description+a.item_no", 
        			maWoReqCommonDTO.getFilterEquipId(), maWoReqCommonDTO.getFilterEquipDesc());
            query.append("					)										");
        }
        query.getEqLocLevelQuery("x.eqloc_id", maWoReqCommonDTO.getFilterEqLocId(), maWoReqCommonDTO.getFilterEqLocDesc(), compNo);
        query.getCodeLikeQuery("x.req_emp_id", "(SELECT a.emp_name FROM  TAEMP a WHERE a.emp_id = x.req_emp_id AND a.comp_no='"+compNo+"')", 
        		maWoReqCommonDTO.getFilterReqEmpId(), maWoReqCommonDTO.getFilterReqEmpDesc());
        query.getDeptLevelQuery("x.req_dept_id", maWoReqCommonDTO.getFilterReqDeptId(), maWoReqCommonDTO.getFilterReqDeptDesc(), compNo);
        query.append("AND x.woreq_status IN (SELECT cdsysd_no       ");
        query.append("                                    FROM TACDSYSD     ");
        query.append("                                    WHERE param1='C')     ");

        return query.toString();
    }


    public int deleteList(String id, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWOREQ                 ");
        query.append("WHERE woreq_id       = "+id+"       ");
//        query.append("  AND comp_no  = '"+compNo+"'     ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }
    
    public int deleteResList(String id, String compNo)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        int rtnValue  = 0;
        
        query.append("DELETE FROM TAWOREQRES                ");
        query.append("WHERE woreq_id         = "+id+"       ");
        
        rtnValue = this.getJdbcTemplate().update(query.toString());
        
        return rtnValue;

    }

	@Override
	public String findTotalCount(MaWoReqCommonDTO maWoReqCommonDTO, User user) {
		// TODO Auto-generated method stub
		return null;
	}
    
}