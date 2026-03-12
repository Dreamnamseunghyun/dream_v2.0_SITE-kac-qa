package dream.doc.file.dao.oraImpl;

import java.util.List;

import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;
import dream.doc.file.dao.MaDocLibListDAO;
import dream.doc.file.dto.MaDocLibCommonDTO;

/**
 * 첨부파일 - 목록 dao
 * @author  jung7126
 * @version $Id: MaDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="maDocLibListDAOTarget"
 * @spring.txbn id="maDocLibListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class MaDocLibListDAOOraImpl extends BaseJdbcDaoSupportOra implements MaDocLibListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: MaDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maDocLibCommonDTO
     * @return List
     */
    public List findList(MaDocLibCommonDTO maDocLibCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maDocLibCommonDTO.getCompNo();
        
        query.append("SELECT                                                                            ");
        query.append("       '' seqNo,                                                                  ");
        query.append("       '' isDelCheck,                                                             ");
        query.append("       x.doc_no docNo,                                                            ");
        query.append("       x.description,                                                             ");
        query.append("       SFACODE_TO_DESC(x.doc_categ , 'DOC_CATEG', 'USR', '"+compNo+"','"+user.getLangId()+"') docCateg,      ");
        query.append("       SFACODE_TO_DESC(x.secur_grade , 'SECUR_GRADE', 'SYS', '"+compNo+"','"+user.getLangId()+"') securGrade,");
        query.append("       SFACODE_TO_DESC(x.object_type , 'OBJECT_TYPE', 'SYS', '"+compNo+"','"+user.getLangId()+"') objectType,");
        query.append("       SFAIDTODESC(x.dept_id , '', 'DEPT', '"+compNo+"') deptId,                  ");
        query.append("       SFAIDTODESC(x.reg_id , '', 'EMP', '"+compNo+"') regId,                     ");
        query.append("       docctg_id docctgId,														");
        query.append("       (SELECT a.description FROM TADOCCTG a WHERE a.docctg_id = x.docctg_id) docctgDesc,");
        query.append("       pubdoc_yn pubdocYn,														");
        query.append("       x.reg_date                                              regDate,           ");
        query.append("       x.comp_no compNo,                                                          ");
        query.append("       x.doc_id docId                                                             ");
        //query.append("FROM   TADOCUMENT x INNER JOIN TAOBJDOC y ON x.object_type = y.object_type AND x.doc_id = y.doc_id		   ");
        query.append("FROM   TADOCUMENT x 		   ");
        query.append("WHERE  1  = 1                                                                     ");
        query.append(this.getWhere(maDocLibCommonDTO,user));
        
        
        query.getOrderByQuery("x.doc_id DESC", maDocLibCommonDTO.getOrderBy(), maDocLibCommonDTO.getDirection());
        
        return getJdbcTemplate().queryForList(query.toString(maDocLibCommonDTO.getIsLoadMaxCount(), maDocLibCommonDTO.getFirstRow()));
    }
    
    public String  findTotalCount(MaDocLibCommonDTO maDocLibCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        String compNo = maDocLibCommonDTO.getCompNo();
        
        query.append("SELECT                                                    ");
        query.append("      count(1)                                            ");
        query.append("FROM   TADOCUMENT x         ");
        query.append("WHERE  1  = 1                                                                     ");
        query.append(this.getWhere(maDocLibCommonDTO,user));

        List resultList=  getJdbcTemplate().queryForList(query.toString());
        return QueryBuffer.listToString(resultList);
    }
    
    /**
     * Filter 조건
     * @author  jung7126
     * @version $Id: MaDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param maDocLibCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(MaDocLibCommonDTO maDocLibCommonDTO, User user)
    {        
        String compNo = maDocLibCommonDTO.getCompNo();
        QueryBuffer query = new QueryBuffer();
        query.getAndQuery("x.comp_no", maDocLibCommonDTO.getCompNo());
        if (!"".equals(maDocLibCommonDTO.getDocId()))
        {
            query.getAndQuery("x.doc_id", maDocLibCommonDTO.getDocId());
            return query.toString();
        }
        query.getLikeQuery("x.description", maDocLibCommonDTO.getDocDesc());
        query.getUsrCdQuery("x.doc_categ", maDocLibCommonDTO.getDocCateg(), maDocLibCommonDTO.getDocCategDesc(), "DOC_CATEG", compNo,user.getLangId());
        query.getDeptLevelQuery("x.dept_id", maDocLibCommonDTO.getRegDeptId(), maDocLibCommonDTO.getRegDeptDesc(), compNo);
        query.getCodeLikeQuery("x.reg_id", "SFAIDTODESC(x.reg_id , '', 'EMP', '"+compNo+"')",  maDocLibCommonDTO.getRegId(),  maDocLibCommonDTO.getRegDesc());

        // 파일분류
        if (!"".equals(maDocLibCommonDTO.getDocctgId()))
        {
        	query.append("AND docctg_id IN (SELECT docctg_id 							");
            query.append("                  FROM   TADOCCTG 							");
            query.append("                  WHERE  1=1 									");
            query.append("                  AND    comp_no = '"+compNo+"' 				");
            query.append("                  START WITH docctg_id = '"+maDocLibCommonDTO.getDocctgId()+"' ");
            query.append("                  CONNECT BY PRIOR docctg_id = p_docctg_id	");
            query.append("                  ) 											");
        }
        else if (!"".equals(maDocLibCommonDTO.getDocctgDesc()))
        {
        	query.append("AND docctg_id IN (SELECT docctg_id 							");
            query.append("                  FROM   TADOCCTG 							");
            query.append("                  WHERE  1=1 									");
            query.append("                  AND    comp_no = '"+compNo+"' 				");
            query.append("                  START WITH UPPER(description) LIKE '%"+maDocLibCommonDTO.getDocctgDesc()+"%' ");
            query.append("                  CONNECT BY PRIOR docctg_id = p_docctg_id	");
            query.append("                  ) 											");
        }
//        query.getCodeLikeQuery("docctg_id", "(SELECT a.description FROM TADOCCTG a WHERE a.docctg_id = x.docctg_id)",  maDocLibCommonDTO.getDocctgId(),  maDocLibCommonDTO.getDocctgDesc());


        if(maDocLibCommonDTO.getObjectId() != "")
        {
            query.append("   AND x.doc_id IN (SELECT a.doc_id               				");
            query.append("                    FROM   TAOBJDOC a             				");
            query.append("                    WHERE 1 = 1 							 		");
            
            if(maDocLibCommonDTO.getQuickObjId() != "" && "EQMSTRALL".equals(maDocLibCommonDTO.getObjectType()))
            {
            	query.append("  AND(( a.object_type = 'EQMSTR'								");
            	query.getAndQuery("a.object_id", maDocLibCommonDTO.getQuickObjId());
            	query.append("       ) 														");
            	query.append("      OR( a.object_type ='STDPOINT'							");
            	query.append("        AND a.object_id IN (SELECT 							");
            	query.append("    								x.stwrk_id stwrkId			");
            	query.append("							  FROM  TASTWRKLST x inner join taeqctg y on x.eqctg_id = y.eqctg_id	");
            	query.append("                            INNER JOIN taequipment z on z.eqctg_id = y.eqctg_id					");
            	query.append("                            WHERE 1 = 1						");
            	query.append("                            AND 	x.is_last_version = 'Y'		");
            	query.getAndQuery("z.equip_id", maDocLibCommonDTO.getQuickObjId());
            	query.append("                            )									");
            	query.append("        )														");
            	query.append("       OR														");
            	query.append("        (A.object_id IN (SELECT                         		");
            	query.append("                                c.stwrkinsprc_id        		");
            	query.append("                         FROM  TASTWRKLST x INNER JOIN TAEQCTG y ON x.eqctg_id = y.eqctg_id   ");
            	query.append("                         INNER JOIN TAEQUIPMENT z ON z.eqctg_id = y.eqctg_id 					");
            	query.append("                         INNER JOIN TASTWRKINSPRC c ON x.stwrk_id = c.stwrk_id                ");
            	query.append("                         WHERE 1 = 1                    		");
            	query.append("                         AND 	 x.is_last_version = 'Y'		");
            	query.getAndQuery("z.equip_id", maDocLibCommonDTO.getQuickObjId());
            	query.append("                         )                            		");
            	query.append("          AND  A.object_type = 'STWRKINS'						");
            	query.append("        )														");
            	query.append("       OR														");
            	query.append("        (A.object_id IN (SELECT                         		");
            	query.append("                                c.stwrkworkprc_id        		");
            	query.append("                         FROM  TASTWRKLST x INNER JOIN TAEQCTG y ON x.eqctg_id = y.eqctg_id 	");
            	query.append("                         INNER JOIN TAEQUIPMENT z ON z.eqctg_id = y.eqctg_id 					");
            	query.append("                         INNER JOIN TASTWRKWORKPRC c ON x.stwrk_id = c.stwrk_id               ");
            	query.append("                         WHERE 1 = 1                    		");
            	query.append("                         AND 	 x.is_last_version = 'Y'		");
            	query.getAndQuery("z.equip_id", maDocLibCommonDTO.getQuickObjId());
            	query.append("                         )                            		");
            	query.append("         AND  A.object_type = 'STDWORK'						");
            	query.append("        )														");
            	query.append("      )														");

            }
            else
            {
            	query.getAndQuery("a.object_id", maDocLibCommonDTO.getObjectId());
                query.getAndQuery("a.object_type", maDocLibCommonDTO.getObjectType());
                query.getAndQuery("a.comp_no", maDocLibCommonDTO.getCompNo());
            }
            query.append("                    )                             ");
        }
        
        return query.toString();
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: MaDocLibListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteDoc(String id)
    {
    	QueryBuffer query = new QueryBuffer();
    	
    	query.append("DELETE FROM TADOCUMENT				");
    	query.append("WHERE doc_id = '"+id+"'		        ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteDocData(String id)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TADOCDATA                 ");
        query.append("WHERE doc_id = '"+id+"'               ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteObjDoc(String id, String objectId, String objectType)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("DELETE FROM TAOBJDOC                  ");
        query.append("WHERE doc_id = '"+id+"'               ");
        query.getAndQuery("object_id", objectId);
        query.getAndQuery("object_type", objectType);
        
        return this.getJdbcTemplate().update(query.toString());
    }

	public void linkDoc(MaDocLibCommonDTO maDocLibCommonDTO) 
	{
		QueryBuffer query = new QueryBuffer();

    	query.append("INSERT INTO TAOBJDOC		        	");
    	query.append("	(objdoc_id,		comp_no,			");
    	query.append("	 object_type,   object_id,			");
    	query.append("   doc_id                             ");
    	query.append("  )                                   ");
    	query.append("	VALUES					            ");
    	query.append("	(sqaobjdoc_id.nextval,?,			");
    	query.append("	 ?,				?,					");
    	query.append("   ?                                  ");
    	query.append("	)									");
    	
    	Object[] objects = new Object[] {
    			maDocLibCommonDTO.getCompNo(),
    			maDocLibCommonDTO.getObjectType(),
    			maDocLibCommonDTO.getObjectId(),
    			maDocLibCommonDTO.getAddedDocId()
    	};
    	
    	getJdbcTemplate().update(query.toString(), objects);
		
	}
}