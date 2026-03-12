package dream.work.mng.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngListDAO;
import dream.work.mng.dto.WorkMngCommonDTO;

/**
 * WorkMng Page - List DAO implements
 * @author hyosung
 * @version $Id: WorkMngListDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngListDAOTarget"
 * @spring.txbn id="workMngListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngListDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngListDAO
{
	public List findWorkMngList(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                                    ");
        query.append("         ''                                   isDelCheck                  ");
        query.append("        ,''                                   seqNo                       ");
        query.append("        ,x.comp_no                            compNo                      ");
        query.append("        ,x.mnginslst_id                       mnginslstId                 ");
        query.append("        ,x.description                        description                 ");
        query.append("        ,x.aploc_id                           aplocId                     ");
        query.append("        ,(SELECT a.description                                            ");
        query.append("        FROM TAEQLOC a                                                    ");
        query.append("        WHERE a.comp_no=x.comp_no                                         ");
        query.append("        AND a.eqloc_id=x.aploc_id                                         ");
        query.append("        AND a.eqloc_lvl_type='F')             aplocDesc                   ");
        query.append("        ,x.mnginslst_status                   mnginslstStatus             ");
        query.append("        ,SFACODE_TO_DESC(x.mnginslst_status,'MNGINSLST_STATUS','SYS','','ko')   mnginslstStatusDesc  ");
        query.append("        ,x.start_date                         startDate                   ");
        query.append("        ,x.end_date                           endDate                     ");
        query.append("        ,x.remark                             remark                      ");
        query.append("FROM TAMNGINSLST x                                                        ");
        query.append("WHERE 1=1                                                                 ");
        query.append(this.getWhere(workMngCommonDTO, user));
        
    	query.getOrderByQuery("x.mnginslst_id Desc", workMngCommonDTO.getOrderBy(), workMngCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString(workMngCommonDTO.getIsLoadMaxCount(), workMngCommonDTO.getFirstRow()));
        } 

	private String getWhere(WorkMngCommonDTO workMngCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if(!"".equals(workMngCommonDTO.getMnginslstId())){
        	query.getAndQuery("x.mnginslst_id", workMngCommonDTO.getMnginslstId());
        	return query.toString();
        }
        //관리검사명
        query.getLikeQuery("x.description", workMngCommonDTO.getFilterDescription());
        //공항명
        query.getEqLocLevelQuery("x.aploc_id", workMngCommonDTO.getFilterAplocId(), workMngCommonDTO.getFilterAplocDesc(), user.getCompNo());
        
        if(!"".equals(workMngCommonDTO.getFilterFdlocId())||!"".equals(workMngCommonDTO.getFilterFdlocDesc()))
        {
            if(!"".equals(workMngCommonDTO.getFilterFdlocId()))
            {
                query.append("AND EXISTS (SELECT a.fdloc_id                             ");
                query.append("            FROM TAMNGINSFIELD a                          ");
                query.append("            WHERE a.comp_no=x.comp_no                     ");
            	query.append("AND a.fdloc_id IN (    SELECT eqloc_id                            							");
            	query.append("                        FROM TAEQLOC                            								");
            	query.append("                        WHERE comp_no = "+user.getCompNo()+"						            ");
            	query.append("                        START wITH eqloc_id = "+workMngCommonDTO.getFilterFdlocId()+"			");
            	query.append("                        CONNECT BY PRIOR eqloc_id = p_eqloc_id    							");
            	query.append("                    )                                            								");
                query.append("            AND a.aploc_id=x.aploc_id         ");
                query.append("           )                                              ");

            }
            else if(!"".equals(workMngCommonDTO.getFilterFdlocDesc()))
            {
                query.append("AND EXISTS (SELECT a.fdloc_id                                     ");
                query.append("            FROM TAMNGINSFIELD a                                  ");
                query.append("            WHERE a.comp_no=x.comp_no                             ");
                query.append("            AND a.fdloc_id IN (SELECT b.eqloc_id                     ");
                query.append("                            FROM TAEQLOC b                        ");
                query.append("                            WHERE b.comp_no=a.comp_no             ");
                query.append("                            AND a.aploc_id=x.aploc_id             ");
                query.append("                            AND b.eqloc_lvl_type='L'              ");
                query.getLikeQuery("b.description", workMngCommonDTO.getFilterFdlocDesc());
                query.append("            ))                                                    ");

            }
        }
        
        //시행기간
        query.getDateToDateQuery("x.end_date","x.start_date" ,workMngCommonDTO.getFilterStartDate(), workMngCommonDTO.getFilterEndDate());
        
        //사용
    	query.getSysCdQuery("x.mnginslst_status", workMngCommonDTO.getFilterMnginslstStatus(), workMngCommonDTO.getFilterMnginslstStatusDesc(), "MNGINSLST_STATUS", user.getCompNo(),user.getLangId());

    	return query.toString();
    }

    public int deleteWorkMngList(String id, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        //현장삭제
        query.append("DELETE TAMNGINSFIELD                      ");
        query.append("WHERE 1=1                                 ");
        query.append("AND comp_no             =        ?        ");
        query.append("AND mnginslst_id        =        ?        ");
        Object[] objects = new Object[] {   
                user.getCompNo()
                ,id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        
        //지적사항삭제
        query = new QueryBuffer();
        query.append("DELETE TAMNGINSER                         ");
        query.append("WHERE 1=1                                 ");
        query.append("AND comp_no             =        ?        ");
        query.append("AND mnginslst_id        =        ?        ");
        Object[] objects1 = new Object[] {   
                user.getCompNo()
                ,id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects1);
        
        //수범사례삭제
        query = new QueryBuffer();
        query.append("DELETE TAMNGINSBEST                       ");
        query.append("WHERE 1=1                                 ");
        query.append("AND comp_no             =        ?        ");
        query.append("AND mnginslst_id        =        ?        ");
        Object[] objects2 = new Object[] {   
                user.getCompNo()
                ,id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects2);
        
        //마스터삭제
        query = new QueryBuffer();
        query.append("DELETE TAMNGINSLST                        ");
        query.append("WHERE 1=1                                 ");
        query.append("AND comp_no             =        ?        ");
        query.append("AND mnginslst_id        =        ?        ");
        Object[] objects3 = new Object[] {   
                user.getCompNo()
                ,id
                };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects3);
        
        
        return rtnValue;
    }
    
    
    public String findTotalCount(WorkMngCommonDTO workMngCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                        ");
        query.append("      count (1)               ");
        query.append("FROM TAMNGINSLST x            ");
        query.append("WHERE 1=1                     ");
        
        query.append(this.getWhere(workMngCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}