package enhance.kac.edu.course.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import enhance.kac.edu.course.dao.EduCourseListDAO;
import enhance.kac.edu.course.dto.EduCourseCommonDTO;

/**
 * 교육훈련과정 - 목록 dao
 * @author  hyosung
 * @version EduCourseListDAOOraImpl.java $Id:$
 * @since   1.0
 * @spring.bean id="eduCourseListDAOTarget"
 * @spring.txbn id="eduCourseListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class EduCourseListDAOOraImpl extends BaseJdbcDaoSupportOra implements EduCourseListDAO
{
    /**
     * grid find
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return List
     */
    public List findList(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = user.getCompNo();
        
        query.append("SELECT        ");
        query.append("       ''                                                 isDelCheck              ");
        query.append("       ,''                                                seqNo                   ");
        query.append("       ,x.educrslst_id                                    eduCrsLstId             ");
        query.append("       ,x.educrslst_no                                    eduCrsLstNo             ");
        query.append("       ,x.description                                     description             ");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    eduCrsTypeDesc    ");
        query.append("       ,SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')    trTypeDesc        ");
        query.append("       ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')  revisionStatusDesc");
        query.append("       ,x.edu_inst                                        trainAgency             ");
//        query.append("       ,CAST(x.goal AS VARCHAR(50))                                       trainAgency             ");
        
        query.append("       ,(SELECT       ");
        query.append("               wm_concat((SELECT      ");
        query.append("                               b.description      ");
        query.append("                         FROM  TAEQCTG b      ");
        query.append("                         WHERE 1=1        ");
        query.append("                         AND   b.comp_no = a.comp_no      ");
        query.append("                         AND   b.eqctg_id = a.eqctg_id        ");
        query.append("                        ))        ");
        query.append("         FROM  TAEDUCRSEQ a       ");
        query.append("         WHERE 1=1        ");
        query.append("         AND   a.comp_no = x.comp_no      ");
        query.append("         AND   a.educrslst_id = x.educrslst_id        ");
        query.append("       ) eqCtg       ");
        
        //아래는 너무 느려서 교체함
//        query.append("       ,(SELECT wm_concat(a.description)                                          ");
//        query.append("        FROM TAEQCTG a                                                            ");
//        query.append("        WHERE a.comp_no=x.comp_no                                                 ");
//        query.append("        AND  a.eqctg_id IN (SELECT b.eqctg_id                                     ");
//        query.append("                          FROM TAEDUCRSEQ b                                       ");
//        query.append("                          WHERE b.comp_no=x.comp_no                               ");
//        query.append("                          AND b.educrslst_id=x.educrslst_id))   eqCtg             ");
        
//        query.append("       ,(SELECT wm_concat(a.description)                                          ");
//        query.append("       FROM TAEDUCRSCERT a                                                        ");
//        query.append("       WHERE a.comp_no=x.comp_no                                                  ");
//        query.append("       AND a.educrslst_id=x.educrslst_id)                     certifi             ");
        query.append("       ,(SELECT                                                                   ");
        query.append("               a.description                                                      ");
        query.append("         FROM  TAEDUCERT a                                                        ");
        query.append("         WHERE 1=1                                                                ");
        query.append("         AND   a.comp_no = x.comp_no                                              ");
        query.append("         AND   a.educert_id = x.educert_id                                        ");
        query.append("       )                                                      eduCertDesc         ");
        query.append("       ,SFACODE_TO_DESC(x.revision_status,'REVISION_STATUS','SYS','','"+user.getLangId()+"')    revisionStatus    ");
//        query.append("       ,x.revision_status                                     revisionStatus      ");
        query.append("       ,x.is_last_version                                     isLastVersion       ");
        query.append("       ,x.educrslst_type                                      eduCourseType       ");
        query.append("FROM TAEDUCRSLST x                                                                ");
        query.append("WHERE 1=1 ");
        query.getAndQuery("x.comp_no", compNo);
        query.append(this.getWhere(eduCourseCommonDTO, user)); 
      
        query.getOrderByQuery("x.educrslst_id", eduCourseCommonDTO.getOrderBy(), eduCourseCommonDTO.getDirection());

        return getJdbcTemplate().queryForList(query.toString(eduCourseCommonDTO.getIsLoadMaxCount(),eduCourseCommonDTO.getFirstRow()));

        /*List<Map> resultList = getJdbcTemplate().query(query.toString(eduCourseCommonDTO.getIsLoadMaxCount(),eduCourseCommonDTO.getFirstRow()), new RowMapper() {
                    public Object mapRow(ResultSet rs, int rowNum) throws SQLException {
                        // TODO Auto-generated method stub
                     // ResultSet 의 MetaData를 가져온다.
                        ResultSetMetaData metaData = rs.getMetaData();
                        // ResultSet 의 Column의 갯수를 가져온다.
                        int sizeOfColumn = metaData.getColumnCount();
                 
                        List<Map> list = new ArrayList<Map>();
                        Map<String, Object> map;
                        String column,value;
                        Clob clob;
                        // rs의 내용을 돌려준다.
                        while (rs.next())
                        {
                            // 내부에서 map을 초기화
                            map = new HashMap<String, Object>();
                            // Column의 갯수만큼 회전
                            for (int indexOfcolumn = 0; indexOfcolumn < sizeOfColumn; indexOfcolumn++)
                            {
                                column = metaData.getColumnName(indexOfcolumn + 1);
                                // map에 값을 입력 map.put(columnName, columnName으로 getString)
                                System.out.println("!!!!!"+column);
                                value = rs.getString(column);
                                System.out.println(rs.getType());
                                if(value == null){
                                	clob = rs.getClob(column);
                                	value = clob.getSubString(1, (int) clob.length());
                                }
                                map.put(column, value);
                            }
                            // list에 저장
                            list.add(map);
                        }
                        return list;

                    }});
         
         return resultList;*/
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteList(String id,String compNo)
    {
    	QueryBuffer query = new QueryBuffer();
    	int rtnValue  = 0;
    	
    	query = new QueryBuffer();
    	query.append("DELETE FROM TAEDUCRSLST		  	           ");
    	query.append("WHERE  comp_no             =  ?              ");
    	query.append("  AND  educrslst_id        =  ?              ");
    	
    	Object[] objects = new Object[] {
    	                compNo
    	                ,id
    	};
    	rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
    	
    	return rtnValue;
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteCont(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUCRSCONT                      ");
        query.append("WHERE  comp_no             =  ?               ");
        query.append("  AND  educrslst_id        =  ?               ");
        Object[] objects = new Object[] {
                compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
    
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteChild(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUCRSMAP                      ");
        query.append("WHERE  comp_no             =   ?             ");
        query.append("  AND  educrslst_id        =   ?             ");
        Object[] objects = new Object[] {
                compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteCerti(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUCRSCERT                     ");
        query.append("WHERE  comp_no             =  ?              ");
        query.append("  AND  educrslst_id        =  ?              ");
        Object[] objects = new Object[] {
                compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteEq(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUCRSEQ                       ");
        query.append("WHERE  comp_no             =  ?              ");
        query.append("  AND  educrslst_id        =  ?              ");
        Object[] objects = new Object[] {
                compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
    
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteManual(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAEDUMANUAL                      ");
        query.append("WHERE  comp_no             =  ?              ");
        query.append("  AND  educrslst_id        =  ?              ");
        Object[] objects = new Object[] {
                compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
 
    /**
     * delete
     * @author hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param id
     * @param compNo
     * @return
     */
    public int deleteApp(String id,String compNo)
    {
        QueryBuffer query = new QueryBuffer();
        int rtnValue  = 0;
        String apprType="EDUMANUAL";
        
        query = new QueryBuffer();
        
        query.append("DELETE FROM TAAPPRLIST                                    ");
        query.append("WHERE  comp_no             =   ?                          ");
        query.append("  AND  appr_type           =   ?                          ");
        query.append("  AND  object_id IN (SELECT a.edumanual_id                ");
        query.append("                           FROM TAEDUMANUAL a             ");
        query.append("                           WHERE a.comp_no=?              ");
        query.append("                           AND   a.educrslst_id=?       ) ");
        
        Object[] objects = new Object[] {
                 compNo
                ,apprType
                ,compNo
                ,id
        };
        rtnValue = this.getJdbcTemplate().update(query.toString(),objects);
        
        return rtnValue;
    }
 
    
    
    /**
     * Filter 조건
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        //educrslst_id
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());
        //교과목명
        query.getLikeQuery("x.description", eduCourseCommonDTO.getDescription());
        //교육구분
        query.getCodeLikeQuery("x.educrslst_kind","SFACODE_TO_DESC(x.educrslst_kind,'EDUCRSLST_KIND','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",eduCourseCommonDTO.getTrType(),eduCourseCommonDTO.getTrTypeDesc());
        //입교가능교육
        
        if((!"".equals(eduCourseCommonDTO.getcEduCrsLstId())&&eduCourseCommonDTO.getcEduCrsLstId()!=null)||(!"".equals(eduCourseCommonDTO.getcEduCrsLstDesc())&&eduCourseCommonDTO.getcEduCrsLstDesc()!=null))
        {
            if(!"".equals(eduCourseCommonDTO.getcEduCrsLstId())&&eduCourseCommonDTO.getcEduCrsLstId()!=null)
            {
                query.append("AND EXISTS (SELECT a.educrsmap_id                                              ");
                query.append("            FROM TAEDUCRSMAP a                                                 ");
                query.append("            WHERE a.comp_no=x.comp_no                                          ");
                query.append("            AND     a.educrslst_id=x.educrslst_id                              ");
                query.append("            AND    a.p_educrslst_id ='"+eduCourseCommonDTO.getcEduCrsLstId()+"')");
            }
            else
            {
                query.append("  AND EXISTS (SELECT a.educrsmap_id                                           ");
                query.append("              FROM TAEDUCRSMAP a                                              ");
                query.append("              WHERE a.comp_no=x.comp_no                                       ");
                query.append("              AND   a.educrslst_id=x.educrslst_id                             ");
                query.append("              AND   a.p_educrslst_id IN (SELECT b.educrslst_id                ");
                query.append("                                         FROM  TAEDUCRSLST b                  ");
                query.append("                                         WHERE  x.comp_no=b.comp_no           ");
                query.append("                                         AND   b.description LIKE '%"+eduCourseCommonDTO.getcEduCrsLstDesc()+"%')) ");
            }
        }
        
        //교육종류
        query.getCodeLikeQuery("x.educrslst_type","SFACODE_TO_DESC(x.educrslst_type,'EDUCRSLST_TYPE','SYS','"+user.getCompNo()+"','"+user.getLangId()+"')",eduCourseCommonDTO.getEduCrsLstType(),eduCourseCommonDTO.getEduCrsTypeDesc());
        //교육기관
        query.getLikeQuery("x.edu_inst", eduCourseCommonDTO.getTrainAgency());
        //설비종류
        if((!"".equals(eduCourseCommonDTO.getEqCtgId())&&eduCourseCommonDTO.getEqCtgId()!=null)||(!"".equals(eduCourseCommonDTO.getEqCtgDesc())&&eduCourseCommonDTO.getEqCtgDesc()!=null))
        {
            if(!"".equals(eduCourseCommonDTO.getEqCtgId())&&eduCourseCommonDTO.getEqCtgId()!=null)
            {
                query.append("  AND EXISTS (SELECT a.educrseq_id                                                ");
                query.append("                      FROM TAEDUCRSEQ a                                           ");
                query.append("                      WHERE a.comp_no=x.comp_no                                   ");
                query.append("                      AND     a.educrslst_id=x.educrslst_id                       ");
                query.append("                      AND     a.eqctg_id ='"+eduCourseCommonDTO.getEqCtgId()+"')  ");
            }
            else
            {
                query.append("AND EXISTS (SELECT a.educrseq_id                                                                                 ");
                query.append("                      FROM TAEDUCRSEQ a                                                                          ");
                query.append("                      WHERE a.comp_no=x.comp_no                                                                  ");
                query.append("                      AND   a.educrslst_id=x.educrslst_id                                                        ");
                query.append("                      AND   a.eqctg_id IN (SELECT b.eqctg_id                                                     ");
                query.append("                                           FROM TAEQCTG b                                                        ");
                query.append("                                           WHERE b.comp_no=x.comp_no                                             ");
                query.append("                                           AND   b.description LIKE '%"+eduCourseCommonDTO.getEqCtgDesc()+"%'))  "); 
            }
            
        }
        
        //자격증
        /*
        if((!"".equals(eduCourseCommonDTO.getCertificateId())&&eduCourseCommonDTO.getCertificateId()!=null)||(!"".equals(eduCourseCommonDTO.getCertifi())&&eduCourseCommonDTO.getCertifi()!=null))
        {
            if(!"".equals(eduCourseCommonDTO.getCertificateId())&&eduCourseCommonDTO.getCertificateId()!=null)
            {
                query.append("  AND EXISTS (SELECT a.description                               ");
                query.append("                      FROM TAEDUCRSCERT a                        ");
                query.append("                      WHERE a.comp_no=x.comp_no                  ");
                query.append("                      AND   a.educrslst_id=x.educrslst_id        ");
                query.append("                      AND   a.educrscert_id='"+eduCourseCommonDTO.getCertificateId()+"')  ");
            }
            else
            {
                query.append("  AND EXISTS (SELECT a.description                               ");
                query.append("                      FROM  TAEDUCRSCERT a                       ");
                query.append("                      WHERE a.comp_no=x.comp_no                  ");
                query.append("                      AND   a.educrslst_id=x.educrslst_id        ");
                query.append("                      AND   a.description LIKE '%"+eduCourseCommonDTO.getCertifi()+"%')  ");
            }
        }
        */
        
        //Revision 진행상태
        query.getAndQuery("x.revision_status", eduCourseCommonDTO.getRevisionStatus());
        //최신Version 여부
        query.getAndQuery("x.is_last_version", eduCourseCommonDTO.getIsLastVersion());
        
        //Revision 번호
        if(!"".equals(eduCourseCommonDTO.getRevisionHistNo()))
        {
            query.append("AND x.revisionhist_id IN (SELECT                                      ");
            query.append("                                aa.revisionhist_id                    ");
            query.append("                          FROM  TAREVISIONHIST aa                     ");
            query.append("                          WHERE 1=1                                   ");
            query.append("                          AND   aa.comp_no = x.comp_no                ");
            query.append("                          AND   aa.revision_object_type = 'EDUCOURSE' ");
            query.getLikeQuery("aa.rev_no", eduCourseCommonDTO.getRevisionHistNo()); 
            query.append("                          )                                           ");
        }
        
        //사용여부
        query.getAndQuery("x.is_use", eduCourseCommonDTO.getIsUse());
        //자격증
        if(!"".equals(eduCourseCommonDTO.getFilterEduCertDesc()) && eduCourseCommonDTO.getFilterEduCertDesc() != null)
        {
            query.append("AND   x.educert_id IN (SELECT                         ");
            query.append("                             a.educert_id             ");
            query.append("                       FROM  TAEDUCERT a              ");
            query.append("                       WHERE 1=1                      ");
            query.append("                       AND   a.comp_no = x.comp_no    ");
            query.getLikeQuery("a.description", eduCourseCommonDTO.getFilterEduCertDesc()); 
            query.append("                      )                               ");
        }
        return query.toString();
    }
    
    /**
     * 페이징
     * @author  hyosung
     * @version $Id:$
     * @since   1.0
     * 
     * @param eduCourseCommonDTO
     * @param user
     * @return
     * @throws Exception
     */
    public String  findTotalCount(EduCourseCommonDTO eduCourseCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                ");
        query.append("      count(1)                                        ");
        query.append("FROM   TAEDUCRSLST x                                  ");
        query.append("WHERE  1 = 1                                          ");
        query.getAndQuery("x.comp_no", eduCourseCommonDTO.getCompNo());
        query.getAndQuery("x.educrslst_id", eduCourseCommonDTO.getEduCrsLstId());

        query.append(this.getWhere(eduCourseCommonDTO, user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }

    public int insertCopyDetail(String newId, String oldId, String revisionHistId, String revisionStatus, User user, String isCopy)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUCRSLST ( ");
        query.append("    comp_no               ");
        query.append("    ,educrslst_id         ");
        query.append("    ,educrslst_no         ");
        query.append("    ,educrslst_type       ");
        query.append("    ,description          ");
        query.append("    ,educrslst_kind       ");
        query.append("    ,edu_inst             ");
        query.append("    ,goal                 ");
        query.append("    ,edu_method           ");
        query.append("    ,is_use               ");
        query.append("    ,is_last_version      ");
        query.append("    ,revisionhist_id      ");
        query.append("    ,revision_status      ");
        query.append("    ,remark               ");
        query.append("    ,educert_id           ");
        query.append(")                         ");
        query.append("SELECT                    ");
        query.append("      comp_no             ");
        query.append("      ,?                  ");
        query.append("      ,educrslst_no       ");
        query.append("      ,educrslst_type     ");
        query.append("      ,description        ");
        query.append("      ,educrslst_kind     ");
        query.append("      ,edu_inst           ");
        query.append("      ,goal               ");
        query.append("      ,edu_method         ");
        query.append("      ,is_use             ");
        query.append("      ,?                  ");
        query.append("      ,?                  ");
        query.append("      ,?                  ");
        query.append("      ,remark             ");
        query.append("      ,educert_id         ");
        query.append("FROM  TAEDUCRSLST         ");
        query.append("WHERE 1=1                 ");
        query.append("AND   comp_no = ?         ");
        query.append("and   educrslst_id = ?    ");

        Object[] objects = new Object[] {
                newId
                ,"N"
                ,revisionHistId
                ,revisionStatus
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertCopyCont(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUCRSCONT (        ");
        query.append("    comp_no                       ");
        query.append("    ,educrscont_id                ");
        query.append("    ,educrslst_id                 ");
        query.append("    ,step_num                     ");
        query.append("    ,description                  ");
        query.append("    ,assiagn_time                 ");
        query.append("    ,remark                       ");
        query.append(")                                 ");
        query.append("SELECT                            ");
        query.append("      comp_no                     ");
        query.append("      ,SQAEDUCRSCONT_ID.NEXTVAL   ");
        query.append("      ,?                          ");
        query.append("      ,step_num                   ");
        query.append("      ,description                ");
        query.append("      ,assiagn_time               ");
        query.append("      ,remark                     ");
        query.append("FROM  TAEDUCRSCONT                ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no = ?                 ");
        query.append("AND   educrslst_id = ?            ");
        
        Object[] objects = new Object[] {
                newId
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertCopyChild(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUCRSMAP (         ");
        query.append("    comp_no                       ");
        query.append("    ,educrsmap_id                 ");
        query.append("    ,educrslst_id                 ");
        query.append("    ,p_educrslst_id               ");
        query.append("    ,remark                       ");
        query.append(")                                 ");
        query.append("SELECT                            ");
        query.append("      comp_no                     ");
        query.append("      ,SQAEDUCRSMAP_ID.NEXTVAL    ");
        query.append("      ,educrslst_id               ");
        query.append("      ,?                          ");
        query.append("      ,remark                     ");
        query.append("FROM  TAEDUCRSMAP                 ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no = ?                 ");
        query.append("AND   p_educrslst_id = ?          ");
        
        Object[] objects = new Object[] {
                newId
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertCopyCert(String newId, String oldId, User user)
    {
        /*
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUCRSCERT (        ");
        query.append("    comp_no                       ");
        query.append("    ,educrscert_id                ");
        query.append("    ,educrslst_id                 ");
        query.append("    ,description                  ");
        query.append("    ,remark                       ");
        query.append(")                                 ");
        query.append("SELECT                            ");
        query.append("      comp_no                     ");
        query.append("      ,SQAEDUCRSCERT_ID.NEXTVAL   ");
        query.append("      ,?                          ");
        query.append("      ,description                ");
        query.append("      ,remark                     ");
        query.append("FROM  TAEDUCRSCERT                ");
        query.append("WHERE 1=1                         ");
        query.append("AND   comp_no = ?                 ");
        query.append("AND   educrslst_id = ?            ");
        
        Object[] objects = new Object[] {
                newId
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
        */
        return 0;
    }

    public int insertCopyEq(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUCRSEQ (      ");
        query.append("    comp_no                   ");
        query.append("    ,educrseq_id              ");
        query.append("    ,educrslst_id             ");
        query.append("    ,eqctg_id                 ");
        query.append("    ,remark                   ");
        query.append(")                             ");
        query.append("SELECT                        ");
        query.append("      comp_no                 ");
        query.append("      ,SQAEDUCRSEQ_ID.NEXTVAL ");
        query.append("      ,?                      ");
        query.append("      ,eqctg_id               ");
        query.append("      ,remark                 ");
        query.append("FROM  TAEDUCRSEQ              ");
        query.append("WHERE 1=1                     ");
        query.append("AND   comp_no = ?             ");
        query.append("AND   educrslst_id = ?        ");
        
        Object[] objects = new Object[] {
                newId
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }

    public int insertCopyManul(String newId, String oldId, User user)
    {
        QueryBuffer query = new QueryBuffer();
        query.append("INSERT INTO TAEDUMANUAL (             ");
        query.append("    comp_no                           ");
        query.append("    ,edumanual_id                     ");
        query.append("    ,educrslst_id                     ");
        query.append("    ,description                      ");
        query.append("    ,edumanual_status                 ");
        query.append("    ,changes                          ");
        query.append("    ,remark                           ");
        query.append("    ,cre_by                           ");
        query.append("    ,cre_date                         ");
        query.append(")                                     ");
        query.append("SELECT                                ");
        query.append("      comp_no                         ");
        query.append("      ,SQAEDUMANUAL_ID.NEXTVAL        ");
        query.append("      ,?                              ");
        query.append("      ,description                    ");
        query.append("      ,edumanual_status               ");
        query.append("      ,changes                        ");
        query.append("      ,remark                         ");
        query.append("      ,?                              ");
        query.append("      ,TO_CHAR(SYSDATE, 'YYYYMMDD')   ");
        query.append("FROM  TAEDUMANUAL                     ");
        query.append("WHERE 1=1                             ");
        query.append("AND   comp_no = ?                     ");
        query.append("AND   educrslst_id = ?                ");
        
        Object[] objects = new Object[] {
                newId
                ,user.getEmpId()
                ,user.getCompNo()
                ,oldId
        };
        return this.getJdbcTemplate().update(query.toString(), objects);
    }
}
