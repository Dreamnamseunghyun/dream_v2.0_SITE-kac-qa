package intf.enhance.dymos.pda.madoclib.dao;

import java.util.List;

import common.bean.User;
import common.file.MwareFile;
import common.spring.BaseJdbcDaoSupportIntf;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;

/**
 * 첨부파일 - 목록 dao
 * @author  jung7126
 * @version $Id: IfDocLibListDAO.java,v 1.0 2015/12/02 09:14:12 jung7126 Exp $
 * @since   1.0
 */
public interface IfDocLibListDAO extends BaseJdbcDaoSupportIntf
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
    public List findList(IfDocLibCommonDTO ifDocLibCommonDTO, User user);
    
    /**
     * delete
     * @author jung7126
     * @version $Id: IfDocLibListDAO.java,v 1.0 20155/12/02 08:25:47 jung7126 Exp $
     * @since   1.0
     * 
     * @param id
     * @return
     */
    public int deleteDoc(String id);

    public int deleteDocData(String id);

    public int deleteObjDoc(String id, String objectId, String objectType);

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
    public int insertFileInfo(MwareFile mwareFile, IfDocLibCommonDTO ifDocLibCommonDTO);
}