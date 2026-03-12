package dream.work.mng.er.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.work.mng.er.dao.WorkMngErMngDAO;
import dream.work.mng.er.dto.WorkMngErMngCommonDTO;

/**
 * WorkMngErMng Page - List DAO implements
 * @author hyosung
 * @version $Id: WorkMngErMngDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngErMngDAOTarget"
 * @spring.txbn id="workMngErMngDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngErMngDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngErMngDAO
{
	public List findWorkMngErMng(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user) throws Exception
    { 
        QueryBuffer query = new QueryBuffer();
       
        query.append("SELECT                                                                                ");
        query.append("        ''                                                        isDelCheck          ");
        query.append("        ,''                                                       seqNo               ");
        query.append("        ,x.comp_no                                                compNo              ");
        query.append("        ,x.mnginser_id                                            mnginserId          ");
        query.append("        ,x.mnginslst_id                                           mnginslstId         ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAMNGINSLST a                                                            ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.mnginslst_id=x.mnginslst_id)                        mnginsDesc          ");
        query.append("        ,x.aploc_id                                               aplocId             ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAEQLOC a                                                                ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.eqloc_id=x.aploc_id                                                     ");
        query.append("        AND a.eqloc_lvl_type='F')                                 aplocDesc           ");
        query.append("        ,x.fdloc_id                                               fdlocId             ");
        query.append("        ,(SELECT a.description                                                        ");
        query.append("        FROM TAEQLOC a                                                                ");
        query.append("        WHERE a.comp_no=x.comp_no                                                     ");
        query.append("        AND a.eqloc_id=x.fdloc_id                                                     ");
        query.append("        AND a.eqloc_lvl_type='L')                                 fdlocDesc           ");
        query.append("        ,x.description                                            description         ");
        query.append("        ,x.tleader                                                tleader             ");
        query.append("        ,x.examiner                                               examiner            ");
        query.append("        ,x.impt_grade                                             imptGrade           ");
        query.append("       ,SFACODE_TO_DESC(x.impt_grade,'IMPT_GRADE','SYS','','ko')  imptGradeDesc       ");
        query.append("       ,X.mnginser_status                                         mnginserStatus      ");
        query.append("       ,SFACODE_TO_DESC(x.mnginser_status,'MNGINSER_STATUS','SYS','','ko')        mnginserStatusDesc      ");
        query.append("       ,x.nonconformity                                                               ");
        query.append("       ,x.recommend                                                                   ");
        query.append("       ,x.result                                                                      ");
        query.append("FROM TAMNGINSER x                                                                      ");
        query.append("WHERE 1=1                                                                             ");
        query.append(this.getWhere(workMngErMngCommonDTO, user));
        
    	query.getOrderByQuery("x.mnginser_id Desc", workMngErMngCommonDTO.getOrderBy(), workMngErMngCommonDTO.getDirection());
        
        
        return getJdbcTemplate().queryForList(query.toString(workMngErMngCommonDTO.getIsLoadMaxCount(), workMngErMngCommonDTO.getFirstRow()));
        } 

	private String getWhere(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        query.getStringEqualQuery("x.comp_no", user.getCompNo());
        if(!"".equals(workMngErMngCommonDTO.getMnginserId())){
        	query.getAndQuery("x.mnginser_id", workMngErMngCommonDTO.getMnginserId());
        	return query.toString();
        }
        
        //관리검사명
        if(!"".equals(workMngErMngCommonDTO.getFilterMnginslstId())||!"".equals(workMngErMngCommonDTO.getFilterMnginsDesc()))
        {
            if(!"".equals(workMngErMngCommonDTO.getFilterMnginslstId()))
            {
                query.getAndQuery("x.mnginslst_id", workMngErMngCommonDTO.getFilterMnginslstId());
            }
            else
            {
                query.append("AND  x.mnginslst_id IN (SELECT a.mnginslst_id                 ");
                query.append("                        FROM TAMNGINSLST a                    ");
                query.append("                        WHERE a.comp_no=x.comp_no             ");
                query.getLikeQuery("a.description", workMngErMngCommonDTO.getFilterMnginsDesc());
                query.append("                                     )                        ");

            }
        }
        
        //공항명
        query.getEqLocLevelQuery("x.aploc_id", workMngErMngCommonDTO.getFilterAplocId(), workMngErMngCommonDTO.getFilterAplocDesc(), user.getCompNo());
        //현장명
        query.getEqLocLevelQuery("x.fdloc_id", workMngErMngCommonDTO.getFilterFdlocId(), workMngErMngCommonDTO.getFilterFdlocDesc(), user.getCompNo());
        //시행기간
        if(!"".equals(workMngErMngCommonDTO.getFilterStartDate())||!"".equals(workMngErMngCommonDTO.getFilterEndDate()))
        {
            query.append("AND x.mnginslst_id IN  (SELECT a.mnginslst_id FROM TAMNGINSLST a          ");
            query.append("                        WHERE  1=1                                        ");
            if(!"".equals(workMngErMngCommonDTO.getFilterEndDate()))
            {
            query.append(" AND end_date <='"+workMngErMngCommonDTO.getFilterEndDate()+"'            ");
            }
            if(!"".equals(workMngErMngCommonDTO.getFilterStartDate()))
            {
            query.append(" AND start_date>='"+workMngErMngCommonDTO.getFilterStartDate()+"'         ");
            }
            query.append("          )                                                               ");
        }
        //중요정도
        query.getSysCdQuery("x.impt_grade", workMngErMngCommonDTO.getFilterImptGrade(), workMngErMngCommonDTO.getFilterImptGradeDesc(), "IMPT_GRADE", user.getCompNo(),user.getLangId());
        //종결여부
    	query.getSysCdQuery("x.mnginser_status", workMngErMngCommonDTO.getFilterMnginserStatus(), workMngErMngCommonDTO.getFilterMnginserStatusDesc(), "MNGINSER_STATUS", user.getCompNo(),user.getLangId());
    	
    	//제목
    	query.getLikeQuery("x.description", workMngErMngCommonDTO.getFilterDescription());
    	//팀장
    	query.getLikeQuery("x.tleader", workMngErMngCommonDTO.getFilterTleader());
    	//검사관
    	query.getLikeQuery("x.examiner", workMngErMngCommonDTO.getFilterExaminer());
    	//부적합사항
    	query.getLikeQuery("x.nonconformity", workMngErMngCommonDTO.getFilterNonconformity());
    	//조치권고사항
    	query.getLikeQuery("x.recommend", workMngErMngCommonDTO.getFilterRecommend());
    	//조치결과
    	query.getLikeQuery("x.result", workMngErMngCommonDTO.getFilterResult());
    	

    	return query.toString();
    }

    
    public String findTotalCount(WorkMngErMngCommonDTO workMngErMngCommonDTO, User user) throws Exception
    {
        QueryBuffer query = new QueryBuffer();
        query.append("SELECT                        ");
        query.append("      count (1)               ");
        query.append("FROM TAMNGINSER  x            ");
        query.append("WHERE 1=1                     ");
        
        query.append(this.getWhere(workMngErMngCommonDTO, user));
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
}