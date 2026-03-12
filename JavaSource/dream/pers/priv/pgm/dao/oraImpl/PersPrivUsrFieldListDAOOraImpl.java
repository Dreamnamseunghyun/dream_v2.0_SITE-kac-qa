package dream.pers.priv.pgm.dao.oraImpl;

import java.util.List;

import com.fins.org.json.JSONObject;
import common.bean.User;
import common.spring.BaseJdbcDaoSupportOra;
import common.util.QueryBuffer;

import dream.consult.program.page.dto.MaPgMngCommonDTO;
import dream.pers.priv.pgm.dao.PersPrivUsrFieldListDAO;
import dream.pers.priv.pgm.dto.PersPrivUsrFieldCommonDTO;

/**
 * 화면별 필드 목록 dao
 * @author  kim21017
 * @version $Id: MaPgUsrFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 * @spring.bean id="persPrivUsrFieldListDAOTarget"
 * @spring.txbn id="persPrivUsrFieldListDAO"
 * @spring.property name="dataSource" ref="dataSource"
 */
public class PersPrivUsrFieldListDAOOraImpl extends BaseJdbcDaoSupportOra implements PersPrivUsrFieldListDAO
{
    /**
     * grid find
     * @author  kim21017
     * @version $Id: MaPgUsrFieldListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
     * @since   1.0
     * 
     * @param maPgMngCommonDTO
     * @param maPgUsrFieldListDTO
     * @return List
     */
    public List findFieldList(PersPrivUsrFieldCommonDTO persPrivUsrFieldCommonDTO, User user)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("SELECT                                                            ");
        query.append("       '' seqNo,                                                  ");
        query.append("       x.pgfield_id pgFieldId,                                    ");
        query.append("       (SELECT key_name                                           ");
        query.append("        FROM TALANG                                               ");
        query.append("        WHERE key_no = NVL(y.key_no,x.key_no)                     ");
        query.append("          AND key_type = NVL(y.key_type, x.key_type)              ");
        query.append("          AND lang = '"+user.getLangId()+"'");
        query.append("        ) keyName,        										");
        query.append("       x.description fieldDesc,       							");
        query.append("       NVL(y.display_yn, x.display_yn) displayYn,     			");
        query.append("		 SFACODE_TO_DESC(NVL(y.field_option, x.field_option),'FIELD_OPTION','SYS','','"+user.getLangId()+"')	fieldOptionDesc,");
        query.append("       x.field_id fieldId,                                        ");
        query.append("       x.readonly_yn readonlyYn,                                  ");
        query.append("       NVL(y.ord_no, x.ord_no) ordNo                              ");
        query.append("FROM   TAPGFIELD x, TAUSRPGFIELD y                                ");
        query.append("WHERE  x.pgfield_id = y.pgfield_id(+)     						");
        query.append("    AND  x.hidden_yn = 'N'        								");
        query.append(this.getWhere(persPrivUsrFieldCommonDTO));
        query.getAndQuery("y.user_id(+)", user.getUserId());
        if(persPrivUsrFieldCommonDTO.getPageId() != "")
            query.append("    AND  x.page_id = (SELECT a.page_id FROM TAPAGE a WHERE a.file_name = '"+persPrivUsrFieldCommonDTO.getPageId()+"')                                ");
        query.append("ORDER BY NVL(y.ord_no, x.ord_no)      ");

        
        /*query.append("SELECT													");
        query.append("       '' seqNo,		 								    ");
        query.append("       '' isDelCheck,										");
        query.append("       x.page_id pageId,									");
        query.append("       x.pgfield_id pgFieldId,							");
        query.append("       x.field_id   fieldId,								");
        query.append("       x.description fieldDesc,							");
        query.append("       x.hidden_yn hiddenYn,								");
        query.append("       x.ord_no ordNo,									");
        query.append("       x.display_yn displayYn,							");
        query.append("       x.key_no keyNo,									");
        query.append("       (SELECT key_name									");
        query.append("        FROM TALANG										");
        query.append("        WHERE key_no = x.key_no							");
        query.append("          AND key_type = x.key_type						");
        query.append("          AND lang = '"+maPgMngCommonDTO.getUserLang()+"'	");
        query.append("        ) keyName											");
        query.append("FROM   TAPGFIELD x										");
        query.append("WHERE  1=1												");
//        query.append(this.getWhere(maPgMngCommonDTO,maPgUsrFieldListDTO));
        query.append("ORDER BY x.ord_no											");*/
        
        return getJdbcTemplate().queryForList(query.toString());
    }
    
    /**
     * delete
     * @author kim21017
     * @version $Id: MaPgUsrFieldListDAO.java,v 1.0 20155/12/02 08:25:47 kim21017 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteFieldList(String id)
    {
    	QueryBuffer query = new QueryBuffer();

    	String pgFieldId=id;
    	
    	query.append("DELETE FROM TAPGFIELD						");
    	query.append("WHERE  pgfield_id = '"+pgFieldId+"'		");
    	
    	
    	return this.getJdbcTemplate().update(query.toString());
    }
    
    private String getWhere(PersPrivUsrFieldCommonDTO persPrivUsrFieldCommonDTO)
    {
    	QueryBuffer query = new QueryBuffer();
//    	query.getAndQuery("x.page_id", maPgMngCommonDTO.getPageId());
    	if (!"".equals(persPrivUsrFieldCommonDTO.getPgFieldId()))
        {
            query.getAndQuery("x.pgfield_id", persPrivUsrFieldCommonDTO.getPgFieldId());
            return query.toString();
        }
    	
    	return query.toString();
    }

    public void createField(JSONObject order, String fileName, User user)
    {
        QueryBuffer query = new QueryBuffer();

        query.append("MERGE INTO TAPGFIELD a                        ");
        query.append("USING(    SELECT                          ");
        query.append("                  ? fileName,             ");
        query.append("                  (SELECT c.page_id FROM TAPAGE c WHERE c.file_name = ? ) pageId,       ");
        query.append("                  ? fieldId,              ");
        query.append("                  (SELECT c.key_no FROM TALANG c WHERE c.key_name = ? AND ROWNUM = 1 ) keyNo,         ");
        query.append("                  (SELECT c.key_type FROM TALANG c WHERE c.key_name = ? AND ROWNUM = 1 ) keyType,             ");
        query.append("                  ? fieldLabel,           ");
        query.append("                  ? isCheck,              ");
        query.append("                  ? fieldOption,          ");
        query.append("                  ? readonlyYn,           ");
        query.append("                  ? ordNo                 ");
        query.append("          FROM DUAL) b                    ");
        query.append("ON(   a.page_id = b.pageId                ");
        query.append("  AND a.field_id = b.fieldId )        ");
        query.append("WHEN MATCHED THEN                         ");
        query.append("  UPDATE SET                              ");
        query.append("              a.check_yn = b.isCheck       							");
        query.append("WHEN NOT MATCHED THEN                                                 ");
        query.append("  INSERT (a.pgfield_id,       a.page_id,       	a.field_id,        	");
        query.append("          a.description,		a.hidden_yn,        a.ord_no,          	");
        query.append("          a.display_yn,       a.key_type,     	a.key_no,           ");
        query.append("          a.check_yn,         a.readonly_yn,		a.field_option,		");
        query.append("          a.file_name													");
        query.append("         )                                                            ");
        query.append("  VALUES (SQAPGFIELD_ID.NEXTVAL,		b.pageId,       b.fieldId,		");
        query.append("          b.fieldLabel,        		'N',        	b.ordNo,        ");
        query.append("          'Y',         	 			b.keyType,      b.keyNo,      	");
        query.append("          b.isCheck,    				b.readonlyYn,	b.fieldOption,	");
        query.append("          b.fileName													");
        query.append("         )                        ");

        
        Object[] objects = new Object[] {
                
                fileName,
                fileName,
                order.get("name"),
                order.get("label"),
                order.get("label"),
                order.get("label"),
                String.valueOf(order.get("check")).equals("true")?"Y":"N",
                order.get("option"),
                convertString(order.get("readonly")).indexOf("read")>0?"Y":"N",
                order.get("ordNo")
        };
        
        getJdbcTemplate().update(query.toString(), objects);
    }

    public int hideFieldList(String id, User user, boolean hide)
    {
        QueryBuffer query = new QueryBuffer();
        
        query.append("MERGE INTO TAUSRPGFIELD a                     ");
        query.append("USING(    SELECT              ");
        query.append("                  x.ord_no ordNo, ");
        query.append("                  x.key_type keyType, ");
        query.append("                  x.key_no keyNo, ");
        query.append("                  x.field_option fieldOption,             ");
        query.append("                  ? pgfieldId,    ");
        query.append("                  ? userId,   ");
        query.append("                  ? compNo,   ");
        query.append("                  ? displayYn     ");
        query.append("          FROM TAPGFIELD x    ");
        query.append("          WHERE x.pgfield_id = ?) b                   ");
        query.append("ON(   a.pgfield_id = b.pgfieldId              ");
        query.append("  AND a.comp_no = b.compNo                ");
        query.append("  AND a.user_id = b.userId )              ");
        query.append("WHEN MATCHED THEN                         ");
        query.append("  UPDATE SET                              ");
        query.append("         a.display_yn = b.displayYn       ");
        query.append("WHEN NOT MATCHED THEN                     ");
        query.append("  INSERT (                                ");
        query.append("     usrpgfield_id,    pgfield_id,                        ");
        query.append("     comp_no,          user_id,                           ");
        query.append("     ord_no,           display_yn,                        ");
        query.append("     key_type,         key_no,                            ");
        query.append("     field_option                                         ");
        query.append("         )                                                        ");
        query.append(" VALUES(  ");
        query.append("    sqausrpgfield_id.NEXTVAL, b.pgfieldId,  ");
        query.append("    b.compNo, b.userId,   ");
        query.append("    b.ordNo, b.displayYn, ");
        query.append("    b.keyType, b.keyNo,   ");
        query.append("    b.fieldOption ");
        query.append(" )    ");


        
        Object[] objects = new Object[] {
                id,
                user.getUserId(),
                user.getCompNo(),
                hide?"N":"Y",
                id
        };
        
        return getJdbcTemplate().update(query.toString(), objects);
    }
}