package dream.work.mng.field.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.field.dao.WorkMngFieldMngDAO;
import dream.work.mng.field.dto.WorkMngFieldMngCommonDTO;

/**
 * WorkMng Page - List DAO implements
 * @author hyosung
 * @version $Id: WorkMngFieldMngDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngFieldMngDAOTarget"
 * @spring.txbn id="workMngFieldMngDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngFieldMngDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngFieldMngDAO
{
	public List findWorkMngFieldMng(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                                                                            ");
        query.append("        ''                                                                            isDelCheck                   ");
        query.append("        ,''                                                                           seqNo                       ");
        query.append("        ,x.comp_no                                                                    compNo                      ");
        query.append("        ,x.mnginsfield_id                                                             mnginsfieldId               ");
        query.append("        ,(SELECT a.description                                                                                    ");
        query.append("        FROM TAMNGINSLST a                                                                                        ");
        query.append("        WHERE a.comp_no=x.comp_no                                                                                 ");
        query.append("        AND a.mnginslst_id=x.mnginslst_id)                                            mnginsDesc                  ");
        query.append("        ,x.mnginslst_id                                                               mnginslstId                 ");
        query.append("        ,x.mnginsfield_status                                                         mnginsfieldStauts           ");
        query.append("        ,SFACODE_TO_DESC(x.mnginsfield_status,'MNGINSFIELD_STATUS','SYS','','ko')     mnginsfieldStatusDesc       ");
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
        query.append(this.getWhere(workMngFieldMngCommonDTO, user));
        query.getOrderByQuery("x.mnginsfield_id Desc", workMngFieldMngCommonDTO.getOrderBy(), workMngFieldMngCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString(workMngFieldMngCommonDTO.getIsLoadMaxCount(), workMngFieldMngCommonDTO.getFirstRow()));
        } 

	private String getWhere(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if(!"".equals(workMngFieldMngCommonDTO.getMnginsfieldId())){
        	query.getAndQuery("x.mnginsfield_id", workMngFieldMngCommonDTO.getMnginsfieldId());
        	return query.toString();
        }
        //관리검사명
        if(!"".equals(workMngFieldMngCommonDTO.getFilterMnginslstId())||!"".equals(workMngFieldMngCommonDTO.getFilterDescription()))
        {
            if(!"".equals(workMngFieldMngCommonDTO.getFilterMnginslstId()))
            {
                query.getAndQuery("x.mnginslst_id", workMngFieldMngCommonDTO.getFilterMnginslstId());
            }
            else
            {
                query.append("AND x.mnginslst_id IN (SELECT a.mnginslst_id                          ");
                query.append("                       FROM  TAMNGINSLST a                            ");
                query.append("                       WHERE a.comp_no=x.comp_no                      ");
                query.getLikeQuery("a.description", workMngFieldMngCommonDTO.getFilterDescription());
                query.append("                       )                                              ");
            }
        }
        //공항명        
        if(!"".equals(workMngFieldMngCommonDTO.getFilterAplocId())||!"".equals(workMngFieldMngCommonDTO.getFilterAplocDesc()))
        {
            if(!"".equals(workMngFieldMngCommonDTO.getFilterAplocId()))
            {
                query.getAndQuery("x.aploc_id", workMngFieldMngCommonDTO.getFilterAplocId());
            }
            else
            {
                query.append("AND x.aploc_id IN (SELECT a.eqloc_id                                              ");
                query.append("                   FROM TAEQLOC a                                                 ");
                query.append("                   WHERE a.comp_no=x.comp_no                                      ");
                query.append("                   AND a.eqloc_lvl_type='F'                                       ");
                query.getLikeQuery("a.description", workMngFieldMngCommonDTO.getFilterAplocDesc());
                query.append("                   )                                                              ");
            }
        }
        
        //현장명        
        if(!"".equals(workMngFieldMngCommonDTO.getFilterFdlocId())||!"".equals(workMngFieldMngCommonDTO.getFilterFdlocDesc()))
        {
            if(!"".equals(workMngFieldMngCommonDTO.getFilterFdlocId()))
            {
                query.getAndQuery("x.fdloc_id", workMngFieldMngCommonDTO.getFilterFdlocId());
            }
            else
            {
                query.append("AND x.fdloc_id IN (SELECT a.eqloc_id                                              ");
                query.append("                   FROM TAEQLOC a                                                 ");
                query.append("                   WHERE a.comp_no=x.comp_no                                      ");
                query.append("                   AND a.eqloc_lvl_type='L'                                       ");
                query.getLikeQuery("a.description", workMngFieldMngCommonDTO.getFilterFdlocDesc());
                query.append("                   )                                                              ");
            }
        }
        
        //시행기간
        query.getDateToDateQuery("x.end_date","x.start_date" ,workMngFieldMngCommonDTO.getFilterStartDate(), workMngFieldMngCommonDTO.getFilterEndDate());
        
        //사용
    	query.getSysCdQuery("x.mnginsfield_status", workMngFieldMngCommonDTO.getFilterMnginsfieldStatus(), workMngFieldMngCommonDTO.getFilterMnginsfieldStatusDesc(), "MNGINSFIELD_STATUS", user.getCompNo(),user.getLangId());

    	return query.toString();
    }

    
    public String findTotalCount(WorkMngFieldMngCommonDTO workMngFieldMngCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                        ");
        query.append("      count (1)               ");
        query.append("FROM TAMNGINSFIELD x          ");
        query.append("WHERE 1=1                     ");
        
        query.append(this.getWhere(workMngFieldMngCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}