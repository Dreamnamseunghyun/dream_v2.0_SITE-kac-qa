package dream.org.wrkgrp.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.org.wrkgrp.dao.OrgWrkgrpListDAO;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;

/**
 * 작업그룹 - 목록 dao
 * @author  
 * @version $Id: $
 * @since   1.0
 * @spring.bean id="orgWrkgrpListDAOTarget"
 * @spring.txbn id="orgWrkgrpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class OrgWrkgrpListDAOOraImpl extends BaseJdbcDaoSupportOra implements OrgWrkgrpListDAO
{
    /**
     * grid find
     * @author  
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpCommonDTO
     * @return List
     */
    public List findWkCtrList(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
    { 
        QueryBuffer query = new QueryBuffer();
        String compNo=orgWrkgrpCommonDTO.getCompNo();
        
        query.append("SELECT                                                                                    ");
        query.append("        ''                                                            isDelCheck          ");
        query.append("       ,''                                                            seqNo               ");
        query.append("       ,x.comp_no                                                     compNo              ");
        query.append("       ,x.wrkgroup_id                                                 wrkgroupId          ");
        query.append("       ,x.wrk_group                                                   wrkGroup            ");
        query.append("       ,SFACODE_TO_DESC(x.wrk_group,'WRK_GROUP','SYS','','ko')        wrkGroupDesc        ");
        query.append("       ,x.wrkspc_type                                                 wrkspcType          ");
        query.append("       ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')    wrkspcTypeDesc      ");
        query.append("       ,y.emp_id                                                      empwrkspcId         ");
        query.append("       ,(SELECT a.emp_name                                                                ");
        query.append("       FROM TAEMP a                                                                       ");
        query.append("       WHERE a.comp_no=y.comp_no                                                          ");
        query.append("       AND a.emp_id=x.emp_id)                                         empwrkspcName       ");
        query.append("       ,y.wrkspc_grade                                                wrkscpGrade         ");
        query.append("       ,SFACODE_TO_DESC(y.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc     ");
        query.append("FROM TAWRKGROUP x   INNER JOIN TAEMPWRKSPC y          ");
        query.append("ON x.emp_id=y.emp_id AND x.wrkspc_type=y.wrkspc_type AND x.comp_no=y.comp_no              ");
        query.append("WHERE 1=1     ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(orgWrkgrpCommonDTO, user));
        
        query.getOrderByQuery("x.wrkgroup_id DESC", orgWrkgrpCommonDTO.getOrderBy(), orgWrkgrpCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(orgWrkgrpCommonDTO.getIsLoadMaxCount(), orgWrkgrpCommonDTO.getFirstRow()));
    } 
    
    
    public String  findTotalCount(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = orgWrkgrpCommonDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      count(1)                                                    ");
        query.append("FROM TAWRKGROUP x   INNER JOIN TAEMPWRKSPC y          ");
        query.append("ON x.emp_id=y.emp_id AND x.wrkspc_type=y.wrkspc_type AND x.comp_no=y.comp_no              ");
        query.append("WHERE  1 = 1                                                      ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(orgWrkgrpCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
   /**
     * Filter 조건
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
    {        
        QueryBuffer query = new QueryBuffer();
        
        if(!"".equals(orgWrkgrpCommonDTO.getWrkgroupId()))
        {
            query.getAndQuery("wrkgroup_id", orgWrkgrpCommonDTO.getWrkgroupId());
            return query.toString();
        }
        
        // 작업그룹 
        query.getSysCdQuery("x.wrk_group", orgWrkgrpCommonDTO.getFilterWrkGroup(), orgWrkgrpCommonDTO.getFilterWrkGroupDesc(), "WRK_GROUP", orgWrkgrpCommonDTO.getCompNo(), user.getLangId());
        
        // 전문분야 
        query.getSysCdQuery("x.wrkspc_type", orgWrkgrpCommonDTO.getFilterWrkspcType(), orgWrkgrpCommonDTO.getFilterWrkspcTypeDesc(), "WRKSPC_TYPE", orgWrkgrpCommonDTO.getCompNo(), user.getLangId());
        
        // 기술등급 
        query.getSysCdQuery("y.wrkspc_grade", orgWrkgrpCommonDTO.getFilterWrkspcGrade(), orgWrkgrpCommonDTO.getFilterWrkspcGradeDesc(), "WRKSPC_GRADE", orgWrkgrpCommonDTO.getCompNo(), user.getLangId());
        
        //대상자
        
        if(!"".equals(orgWrkgrpCommonDTO.getFilterEmpwrkspcId())||!"".equals(orgWrkgrpCommonDTO.getFilterEmpwrkspcName()))
        {
            if(!"".equals(orgWrkgrpCommonDTO.getFilterEmpwrkspcId()))
            {                
            query.getAndQuery("y.emp_id", orgWrkgrpCommonDTO.getFilterEmpwrkspcId());
            }
            else if(!"".equals(orgWrkgrpCommonDTO.getFilterEmpwrkspcName()))
            {
                query.append("AND  y.emp_id IN (SELECT a.emp_id             ");
                query.append("            FROM TAEMP a      ");
                query.append("            WHERE a.comp_no=y.comp_no         ");
                query.getLikeQuery("a.emp_name", orgWrkgrpCommonDTO.getFilterEmpwrkspcName());
                query.append("            )                                   ");
            }

        }
                
        return query.toString();
    }

    /**
     * 삭제
     * @author  kim21017
     * @version $Id: $
     * @since   1.0
     * 
     * @param compNo
     * @param wrkgroupId
     * @return
     */
    public int deleteWkCtr(String compNo, String wrkgroupId)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE TAWRKGROUP                     ");
        query.append("WHERE 1=1                             ");
        query.getAndQuery("comp_no", compNo);
        query.getAndQuery("wrkgroup_id", wrkgroupId);
       
        return this.getJdbcTemplate().update(query.toString());
    }
}