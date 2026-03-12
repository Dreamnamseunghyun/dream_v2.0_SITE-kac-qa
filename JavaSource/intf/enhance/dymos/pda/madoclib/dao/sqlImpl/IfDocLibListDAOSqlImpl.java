package intf.enhance.dymos.pda.madoclib.dao.sqlImpl;

import java.util.List;

import common.bean.User;
import common.file.MwareFile;
import common.spring.BaseJdbcDaoSupportSql;
import common.util.QuerySqlBuffer;
import intf.enhance.dymos.pda.madoclib.dao.IfDocLibListDAO;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;

/**
 * 첨부파일 - 목록 dao
 * @author  jung7126
 * @version $Id: IfDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 * @spring.bean id="ifDocLibListDAOTarget"
 * @spring.txbn id="ifDocLibListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class IfDocLibListDAOSqlImpl extends BaseJdbcDaoSupportSql implements IfDocLibListDAO
{
    /**
     * grid find
     * @author  jung7126
     * @version $Id: IfDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param ifDocLibCommonDTO
     * @return List
     */
    public List findList(IfDocLibCommonDTO ifDocLibCommonDTO, User user)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        String compNo = ifDocLibCommonDTO.getCompNo();
        
        query.append("SELECT                                                                            ");
        query.append("       '' seqNo,                                                                  ");
        query.append("       '' isDelCheck,                                                             ");
        query.append("       x.doc_no docNo,                                                            ");
        query.append("       x.description,                                                             ");
        query.append("       dbo.SFACODETODESC(x.doc_categ , 'DOC_CATEG', 'USR', '"+compNo+"') docCateg,      ");
        query.append("       dbo.SFACODETODESC(x.secur_grade , 'SECUR_GRADE', 'SYS', '"+compNo+"') securGrade,");
        query.append("       dbo.SFACODETODESC(x.object_type , 'OBJECT_TYPE', 'SYS', '"+compNo+"') objectType,");
        query.append("       dbo.SFAIDTODESC(x.dept_id , '', 'DEPT', '"+compNo+"') deptId,                  ");
        query.append("       dbo.SFAIDTODESC(x.reg_id , '', 'EMP', '"+compNo+"') regId,                     ");
        query.append("       CONVERT(DATE, x.reg_date) regDate,           								");
        query.append("       x.comp_no compNo,                                                          ");
        query.append("       x.doc_id docId                                                             ");
        query.append("FROM   TADOCUMENT x                                                               ");
        query.append("WHERE  1  = 1                                                                     ");
        query.append(this.getWhere(ifDocLibCommonDTO, user));
        query.append("ORDER BY x.doc_no ");
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * Filter 조건
     * @author  jung7126
     * @version $Id: IfDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
     * @since   1.0
     * 
     * @param ifDocLibCommonDTO
     * @return
     * @throws Exception
     */
    private String getWhere(IfDocLibCommonDTO ifDocLibCommonDTO, User user)
    {        
        String compNo = ifDocLibCommonDTO.getCompNo();
        QuerySqlBuffer query = new QuerySqlBuffer();
        query.getAndQuery("x.comp_no", ifDocLibCommonDTO.getCompNo());
        if (!"".equals(ifDocLibCommonDTO.getDocId()))
        {
            query.getAndQuery("x.doc_id", ifDocLibCommonDTO.getDocId());
            return query.toString();
        }
        query.getAndQuery("x.description", ifDocLibCommonDTO.getDocDesc());
        query.getUsrCdQuery("x.doc_categ", ifDocLibCommonDTO.getDocCateg(), ifDocLibCommonDTO.getDocCategDesc(), "DOC_CATEG", compNo,user.getLangId());
        query.getDeptLevelQuery("x.dept_id", ifDocLibCommonDTO.getRegDeptId(), ifDocLibCommonDTO.getRegDeptDesc(), compNo);
        query.getCodeLikeQuery("x.reg_id", "dbo.SFAIDTODESC(x.reg_id , '', 'EMP', '"+compNo+"')",  ifDocLibCommonDTO.getRegId(),  ifDocLibCommonDTO.getRegDesc());


        if(ifDocLibCommonDTO.getObjectId() != "")
        {
            query.append("   AND x.doc_id IN (SELECT a.doc_id               ");
            query.append("                    FROM   TAOBJDOC a             ");
            query.append("                    WHERE 1 = 1  ");
            query.getAndQuery("a.object_id", ifDocLibCommonDTO.getObjectId());
            query.getAndQuery("a.object_type", ifDocLibCommonDTO.getObjectType());
            query.getAndQuery("a.comp_no", ifDocLibCommonDTO.getCompNo());
            query.append("                    )                             ");

        }
        
        return query.toString();
    }
    
    /**
     * delete
     * @author jung7126
     * @version $Id: IfDocLibListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteDoc(String id)
    {
    	QuerySqlBuffer query = new QuerySqlBuffer();
    	
    	query.append("DELETE FROM TADOCUMENT				");
    	query.append("WHERE doc_id = '"+id+"'		        ");
    	
    	return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteDocData(String id)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE FROM TADOCDATA                 ");
        query.append("WHERE doc_id = '"+id+"'               ");
        
        return this.getJdbcTemplate().update(query.toString());
    }

    public int deleteObjDoc(String id, String objectId, String objectType)
    {
        QuerySqlBuffer query = new QuerySqlBuffer();
        
        query.append("DELETE FROM TAOBJDOC                  ");
        query.append("WHERE doc_id = '"+id+"'               ");
        query.getAndQuery("object_id", objectId);
        query.getAndQuery("object_type", objectType);
        
        return this.getJdbcTemplate().update(query.toString());
    }

    /**
     * 파일 정보 저장
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param mwareFile
     * @param ifDocLibCommonDTO
     * @return
     */
    public int insertFileInfo(MwareFile mwareFile, IfDocLibCommonDTO ifDocLibCommonDTO)
    {
        // TODO Auto-generated method stub
        return 0;
    }
}