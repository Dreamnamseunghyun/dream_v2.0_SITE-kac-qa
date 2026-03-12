package dream.work.mng.dao.oraImpl;

import java.util.List;
import java.util.Map;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.spring.MwareExtractor;
import common.util.QueryBuffer;
import dream.work.mng.dao.WorkMngDetailDAO;
import dream.work.mng.dto.WorkMngCommonDTO;
import dream.work.mng.dto.WorkMngDetailDTO;

/**
 * WorkMng Page - Detail DAO implements
 * @author hyosung
 * @version $Id: WorkMngDetailDAOOraImpl.java,v 1.0 2015/12/02 09:12:40 hyosung Exp $
 * @since 1.0
 * 
 * @spring.bean id="workMngDetailDAOTarget"
 * @spring.txbn id="workMngDetailDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class WorkMngDetailDAOOraImpl extends BaseJdbcDaoSupportOra implements WorkMngDetailDAO
{
	
    public WorkMngDetailDTO findWorkMngDetail(WorkMngCommonDTO workMngCommonDTO, User user) 
    {
        QueryBuffer query = new QueryBuffer();
        
        String compNo = user.getCompNo();
        query.append("SELECT                                                                    ");
        query.append("        x.comp_no                             compNo                      ");
        query.append("        ,x.mnginslst_id                       mnginslstId                 ");
        query.append("        ,x.description                        description                 ");
        query.append("        ,x.aploc_id                           aplocId                     ");
        query.append("        ,(SELECT a.description                                            ");
        query.append("        FROM TAEQLOC a                                                    ");
        query.append("        WHERE a.comp_no=x.comp_no                                         ");
        query.append("        AND a.eqloc_id=x.aploc_id                                         ");
        query.append("        AND a.eqloc_lvl_type='F')             aplocDesc                   ");
        query.append("        ,x.mnginslst_status                   mnginslstStatus             ");
        query.append("        ,SFACODE_TO_DESC(x.mnginslst_status,'MNGINSLST_STATUS','SYS',?,'ko')   mnginslstStatusDesc  ");
        query.append("        ,x.start_date                         startDate                   ");
        query.append("        ,x.end_date                           endDate                     ");
        query.append("        ,x.remark                             remark                      ");
        query.append("FROM TAMNGINSLST x                                                        ");
        query.append("WHERE 1=1                                                                 ");
        query.getAndQuery("x.comp_no", compNo);
        query.getAndQuery("x.mnginslst_id", workMngCommonDTO.getMnginslstId());
        
        Object[] objects = new Object[] {
        		compNo
    	};
    
        WorkMngDetailDTO workMngDetailDTO = 
        		(WorkMngDetailDTO)getJdbcTemplate().query(query.toString(), objects, new MwareExtractor(new WorkMngDetailDTO()));
        
        return workMngDetailDTO;
        
    }
    

    public int insertWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("INSERT INTO TAMNGINSLST(                                                     ");
    	query.append("   comp_no                     ,mnginslst_id           ,description          ");
    	query.append("   ,mnginslst_status           ,aploc_id               ,start_date           ");
    	query.append("   ,end_date                   ,REMARK                                       ");
    	query.append(")VALUES(                                                                     ");
    	query.append("         ?                     ,?                      ,?                    ");
    	query.append("        ,?                     ,?                      ,?                    ");
    	query.append("        ,?                     ,?                                            ");
    	query.append(")                                                                            ");

    	
    	Object[] objects = new Object[] {
    			workMngDetailDTO.getCompNo()
    			,workMngDetailDTO.getMnginslstId()
    			,workMngDetailDTO.getDescription()
    			,workMngDetailDTO.getMnginslstStatus()
    			,workMngDetailDTO.getAplocId()
    			,workMngDetailDTO.getStartDate()
    			,workMngDetailDTO.getEndDate()
    			,workMngDetailDTO.getRemark()
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	
    	return rtnValue;
    }
    
    
    
    public int updateWorkMngDetail(WorkMngDetailDTO workMngDetailDTO, User user)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	int rtnValue  = 0;
    	query.append("UPDATE TAMNGINSLST SET                          ");
    	query.append("        description             =         ?     ");
    	query.append("        ,aploc_id               =         ?     ");
    	query.append("        ,start_date             =         ?     ");
    	query.append("        ,end_date               =         ?     ");
    	query.append("        ,REMARK                 =         ?     ");
    	query.append("WHERE 1=1                                       ");
    	query.append("AND comp_no                     =         ?     ");
    	query.append("AND mnginslst_id                =         ?     ");

    	Object[] objects = new Object[] {
    			workMngDetailDTO.getDescription()
    			,workMngDetailDTO.getAplocId()
    			,workMngDetailDTO.getStartDate()
    			,workMngDetailDTO.getEndDate()
    			,workMngDetailDTO.getRemark()
    			,workMngDetailDTO.getCompNo()
    			,workMngDetailDTO.getMnginslstId()
    	};
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
    	return rtnValue;
    }
    
    //일정생성하면 상태 없데이트
    public int updateStatusDetail(WorkMngDetailDTO workMngDetailDTO, User user)
    {
        QueryBuffer query=new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAMNGINSLST SET                        ");
        query.append("        MNGINSLST_STATUS    =           ?     ");
        query.append("WHERE 1=1                                     ");
        query.append("AND comp_no                 =           ?     ");
        query.append("AND mnginslst_id            =           ?     ");

        Object[] objects = new Object[] {
                "S"
                ,workMngDetailDTO.getCompNo()
                ,workMngDetailDTO.getMnginslstId()
        };
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        return rtnValue;
    }
    
    
    //현장생성
    public int fieldCreate(WorkMngDetailDTO workMngDetailDTO, User user)
    {
        QueryBuffer query=new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("INSERT INTO TAMNGINSFIELD(                                                                ");
        query.append("        comp_no                     ,mnginsfield_id                ,mnginslst_id          ");
        query.append("        ,mnginsfield_status         ,aploc_id                      , fdloc_id             ");
        query.append("        ,start_date                 ,end_date                      ,REMARK)               ");
        query.append("SELECT    ?                         ,SQAMNGINSFIELD_ID.NEXTVAL     ,?                     ");
        query.append("          ,?                        ,?                             ,eqloc_id              ");
        query.append("          ,?                        ,?                             ,null                  ");
        query.append("FROM TAEQLOC                                                                              ");
        query.append("WHERE 1=1                                                                                 ");
        query.getAndQuery("comp_no", user.getCompNo());
        query.append("AND eqloc_lvl_type='L'        ");
        query.append("START WITH eqloc_id=   ?      ");
        query.append("CONNECT BY PRIOR eqloc_id=p_eqloc_id      ");

        
        Object[] objects = new Object[] {
               workMngDetailDTO.getCompNo()
               ,workMngDetailDTO.getMnginslstId()
               ,"R"
               ,workMngDetailDTO.getAplocId()
               ,workMngDetailDTO.getStartDate()
               ,workMngDetailDTO.getEndDate()
               ,workMngDetailDTO.getAplocId() //Start with eqloc_id  value
               
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        return rtnValue;
    }
    
    //일정생성 
    public int planCreate(WorkMngDetailDTO workMngDetailDTO, User user)
    {
        QueryBuffer query=new QueryBuffer();
        int rtnValue  = 0;
        
        query.append("UPDATE TAMNGINSLST SET                        ");
        query.append("mnginslst_status          =           ?       ");
        query.append("WHERE 1=1                                     ");
        query.append("AND comp_no               =           ?       ");
        query.append("AND mnginslst_id          =           ?       ");

        
        Object[] objects = new Object[] {
               "S"
               ,user.getCompNo()
               ,workMngDetailDTO.getMnginslstId()
        };
        
        rtnValue =  getJdbcTemplate().update(query.toString(), objects);
        return rtnValue;
    }
    
    
    public String validCheck(WorkMngDetailDTO workMngDetailDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT count(*)               ");
        query.append("FROM TAMNGINSFIELD            ");
        query.append("WHERE 1=1                     ");
        query.getAndQuery("comp_no", user.getCompNo());
        query.getAndQuery("mnginslst_id", workMngDetailDTO.getMnginslstId());
        
        return QueryBuffer.listToString(getJdbcTemplate().queryForList(query.toString()));
    }


	@Override
	public List<Map<String, String>> findField(WorkMngDetailDTO workMngDetailDTO, User user) 
	{
		QueryBuffer query = new QueryBuffer();
        query.append("SELECT            ");
        query.append("        x.comp_no                    compNo                      ");
        query.append("        ,x.mnginsfield_id||''             mnginsfieldId          ");
        query.append("        ,x.mnginslst_id||''               mnginslstId            ");
        query.append("        ,x.mnginsfield_status         mnginsfieldStatus          ");
        query.append("        ,x.aploc_id||''                   aplocId                ");
        query.append("        ,x.fdloc_id ||''                  fdlocId                ");
        query.append("        ,x.start_date                 startDate                  ");
        query.append("        ,x.end_date                   endDate                    ");
        query.append("FROM TAMNGINSFIELD x                                             ");
        query.append("where 1=1                                                        ");
        query.getAndQuery("x.mnginslst_id", workMngDetailDTO.getMnginslstId());
        
        
        return getJdbcTemplate().queryForList(query.toString());
	}


	@Override
	public List<Map<String, String>> findEquip(String fdlocId) 
	{
		QueryBuffer query = new QueryBuffer();
		
		query.append("SELECT z.equip_id||'' equipId				    					");
		query.append("FROM   TAEQUIPMENT z INNER JOIN TAPMEQUIP x ON z.equip_id = x.equip_id AND z.comp_no = z.comp_no 		");
        query.append("       INNER JOIN TAPMLST y ON x.pm_id = y.pm_id AND x.comp_no = y.comp_no AND y.is_active = 'Y' AND y.is_last_version = 'Y'    ");
		query.append("WHERE  z.eqloc_id IN (											");
		query.append("                      SELECT A.eqloc_id 							");
		query.append("                      FROM   TAEQLOC A							");
		query.append("                      START WITH eqloc_id = ?						");
		query.append("                      CONNECT BY PRIOR eqloc_id = p_eqloc_id		");
		query.append("                     )											");
		query.append("AND z.eqctg_type IN ('AS', 'BD', 'IT', 'UT') 						");
		query.append("AND y.work_kind ='FUNCINS'         								");
		
        Object[] objects = new Object[] {
        		fdlocId
        };
        
        
        return getJdbcTemplate().queryForList(query.toString(),objects);
	}


	@Override
	public void insertEquip(String mnginslstId, String equipId, String aplocId, String fdlocId, String pminsSchedId, User user) 
	{
		QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;

    	query.append("INSERT INTO TAMNGINSEQUIP(                                                   ");
    	query.append("   comp_no                     ,mnginslst_id           ,equip_id             ");
    	query.append("   ,pminssched_id              ,aploc_id               ,fdloc_id             ");
    	query.append("   ,mnginsequip_id             											   ");
    	query.append(")VALUES(                                                                     ");
    	query.append("         ?                     ,?                      ,?                    ");
    	query.append("        ,?                     ,?                      ,?                    ");
    	query.append("        ,SQAMNGINSEQUIP_ID.nextval                                           ");
    	query.append(")                                                                            ");

    	
    	Object[] objects = new Object[] {
    			user.getCompNo()
    			,mnginslstId
    			,equipId
    			,pminsSchedId
    			,aplocId
    			,fdlocId
    	};
    	
    	rtnValue =  getJdbcTemplate().update(query.toString(), objects);
	}
}