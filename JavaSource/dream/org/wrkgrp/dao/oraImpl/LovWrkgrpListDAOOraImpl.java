package dream.org.wrkgrp.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.org.wrkgrp.dao.LovWrkgrpListDAO;
import dream.org.wrkgrp.dto.LovWrkgrpListDTO;

/**
 * 전문분야 대상자 LOV
 * @author  hyosung
 * @version $Id: LovWrkgrpListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
 * @since   1.0
 * @spring.bean id="lovWrkgrpListDAOTarget"
 * @spring.txbn id="lovWrkgrpListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class LovWrkgrpListDAOOraImpl extends BaseJdbcDaoSupportOra implements LovWrkgrpListDAO
{
    /**
     * 전문분야 대상자 검색
     * @author  hyosung
     * @version $Id: LovWrkgrpListDAO.java,v 1.0 2016/01/18 00:16:44 hyosung Exp $
     * @since   1.0
     * 
     * @param lovWrkgrpListDTO
     * @param loginUser
     * @return
     */
    public List findWrkgrpList(LovWrkgrpListDTO lovWrkgrpListDTO,User loginUser, Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                                                ");
        query.append("    ''                                                          seqNo                 ");
        query.append("    ,x.comp_no                                                                        ");
        query.append("    ,x.empwrkspc_id                                                                   ");
        query.append("    ,x.emp_id                                                                         ");
        query.append("    ,y.emp_name                                                 empwrkspcName         ");
        query.append("    ,x.wrkspc_type                                                                    ");
        query.append("   ,SFACODE_TO_DESC(x.wrkspc_type,'WRKSPC_TYPE','SYS','','ko')  wrkspcTypeDesc        ");
        query.append("   ,x.wrkspc_grade                                                                    ");
        query.append("   ,SFACODE_TO_DESC(x.wrkspc_grade,'WRKSPC_GRADE','SYS','','ko')  wrkspcGradeDesc     ");
        query.append("   ,(SELECT A.description FROM TADEPT A WHERE A.comp_no=y.comp_no AND A.dept_id=y.dept_id)  deptDesc		");
        query.append("   ,y.position                  									position     		");
        query.append("FROM TAEMPWRKSPC x  INNER JOIN TAEMP y ON x.comp_no=y.comp_no AND x.emp_id=y.emp_id ");
        query.append("WHERE 1=1         ");
        
        query.getAndQuery("x.comp_no", conditionMap);
        
        query.getLikeQuery("y.emp_name", lovWrkgrpListDTO.getEmpwrkspcName());
        // 전문분야 
        query.getSysCdQuery("x.wrkspc_type", lovWrkgrpListDTO.getWrkspcType(), lovWrkgrpListDTO.getWrkspcTypeDesc(), "WRKSPC_TYPE", lovWrkgrpListDTO.getCompNo(), loginUser.getLangId());
        // 기술등급 
        query.getSysCdQuery("x.wrkspc_grade", lovWrkgrpListDTO.getWrkspcGrade(), lovWrkgrpListDTO.getWrkspcGradeDesc(), "WRKSPC_GRADE", lovWrkgrpListDTO.getCompNo(), loginUser.getLangId());
        // 근무여부
        query.getSysCdQuery("y.is_join", lovWrkgrpListDTO.getIsJoin(), lovWrkgrpListDTO.getIsJoin(), "IS_JOIN", lovWrkgrpListDTO.getCompNo(),loginUser.getLangId());
        
        if(!"".equals(conditionMap.get("wrkspc_type")))
        {
            query.getAndQuery("x.wrkspc_type", conditionMap);
        }
        
        query.getOrderByQuery("x.empwrkspc_id DESC", lovWrkgrpListDTO.getOrderBy(), lovWrkgrpListDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(lovWrkgrpListDTO.getIsLoadMaxCount(), lovWrkgrpListDTO.getFirstRow()));
    }

  
    
    public String  findTotalCount(LovWrkgrpListDTO lovWrkgrpListDTO, User loginUser,Map<String, String> conditionMap)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = lovWrkgrpListDTO.getCompNo();
        
        query.append("SELECT                                                            ");
        query.append("      count(1)                                                    ");
        query.append("FROM TAEMPWRKSPC x  LEFT OUTER JOIN TAEMP y ON x.comp_no=y.comp_no AND x.emp_id=y.emp_id ");
        query.append("WHERE 1=1         ");
        
        query.getAndQuery("x.comp_no", conditionMap);
        query.getLikeQuery("y.emp_name", lovWrkgrpListDTO.getEmpwrkspcName());
        // 전문분야 
        query.getSysCdQuery("x.wrkspc_type", lovWrkgrpListDTO.getWrkspcType(), lovWrkgrpListDTO.getWrkspcTypeDesc(), "WRKSPC_TYPE", lovWrkgrpListDTO.getCompNo(), loginUser.getLangId());
        // 기술등급 
        query.getSysCdQuery("x.wrkspc_grade", lovWrkgrpListDTO.getWrkspcGrade(), lovWrkgrpListDTO.getWrkspcGradeDesc(), "WRKSPC_GRADE", lovWrkgrpListDTO.getCompNo(), loginUser.getLangId());
        // 근무여부
        query.getSysCdQuery("y.is_join", lovWrkgrpListDTO.getIsJoin(), lovWrkgrpListDTO.getIsJoin(), "IS_JOIN", lovWrkgrpListDTO.getCompNo(),loginUser.getLangId());
        
        if(!"".equals(conditionMap.get("wrkspc_type")))
        {
            query.getAndQuery("x.wrkspc_type", conditionMap);
        }
        
        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    
}