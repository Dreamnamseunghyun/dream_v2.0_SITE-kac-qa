package dream.org.wrkgrp.dao.oraImpl;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.org.wrkgrp.dao.OrgWrkgrpDetailDAO;
import dream.org.wrkgrp.dto.OrgWrkgrpCommonDTO;
import dream.org.wrkgrp.dto.OrgWrkgrpDetailDTO;

/**
 * 작업그룹 - 상세 dao
 * 
 * @author 
 * @version $Id:  $
 * @since 1.0
 * @spring.bean id="orgWrkgrpDetailDAOTarget"
 * @spring.txbn id="orgWrkgrpDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class OrgWrkgrpDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements OrgWrkgrpDetailDAO
{
    /**
     * detail find
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param wrkgroupId
     * @return
     */
    public OrgWrkgrpDetailDTO findDetail(OrgWrkgrpCommonDTO orgWrkgrpCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo=orgWrkgrpCommonDTO.getCompNo();
        
        query.append("SELECT                                                                                    ");
        query.append("        x.comp_no                                                     compNo              ");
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
        query.append("       ,x.remark                                                      remark              ");
        query.append("FROM TAWRKGROUP x   INNER JOIN TAEMPWRKSPC y          ");
        query.append("ON x.emp_id=y.emp_id AND x.wrkspc_type=y.wrkspc_type AND x.comp_no=y.comp_no              ");
        query.append("WHERE 1=1                                                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.wrkgroup_id", orgWrkgrpCommonDTO.getWrkgroupId());
    
        OrgWrkgrpDetailDTO orgWrkgrpDetailDTO = 
        		(OrgWrkgrpDetailDTO)getJdbcTemplate().query(query.toString(), new MwareExtractor(new OrgWrkgrpDetailDTO()));

        
        return orgWrkgrpDetailDTO;
    }
    
    /**
     * detail insert
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     */
    public int insertDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("INSERT INTO TAWRKGROUP(                      ");
    	query.append("    comp_no              ,wrkgroup_id        ");
    	query.append("    ,wrk_group           ,wrkspc_type        ");
    	query.append("    ,REMARK              ,emp_id             ");
    	query.append(")VALUES(                                     ");
    	query.append("    ?                    ,?                  ");
    	query.append("    ,?                   ,?                  ");
    	query.append("    ,?                   ,?                  ");
    	query.append(")                                            ");

    	Object[] objects = new Object[] {
    	          orgWrkgrpDetailDTO.getCompNo()
    	          ,orgWrkgrpDetailDTO.getWrkgroupId()
    	          ,orgWrkgrpDetailDTO.getWrkGroup()
    	          ,orgWrkgrpDetailDTO.getWrkspcType()
    	          ,orgWrkgrpDetailDTO.getRemark()
    	          ,orgWrkgrpDetailDTO.getEmpwrkspcId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    /**
     * detail update
     * @author 
     * @version $Id: $
     * @since   1.0
     * 
     * @param orgWrkgrpDetailDTO
     * @return
     */
    public int updateDetail(OrgWrkgrpDetailDTO orgWrkgrpDetailDTO)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;

    	query.append("UPDATE TAWRKGROUP SET                              ");
    	query.append("         wrk_group               =           ?     ");
    	query.append("         ,wrkspc_type            =           ?     ");
    	query.append("         ,REMARK                 =           ?     ");
    	query.append("         ,emp_id                 =           ?     ");
    	query.append("WHERE 1=1                                          ");
    	query.append("AND      comp_no                 =           ?     ");
    	query.append("AND      wrkgroup_id             =           ?     ");

    	Object[] objects = new Object[] {
    	            orgWrkgrpDetailDTO.getWrkGroup()
    	            ,orgWrkgrpDetailDTO.getWrkspcType()
    	            ,orgWrkgrpDetailDTO.getRemark()
    	            ,orgWrkgrpDetailDTO.getEmpwrkspcId()
    	            ,orgWrkgrpDetailDTO.getCompNo()
    	            ,orgWrkgrpDetailDTO.getWrkgroupId()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
}