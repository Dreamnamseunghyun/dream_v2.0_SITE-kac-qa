package intf.enhance.dymos.pda.madoclib.service;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.apache.struts.upload.FormFile;

import common.bean.User;
import intf.enhance.dymos.pda.madoclib.dto.IfDocLibCommonDTO;


/**
 * 첨부파일 - 목록 service
 * @author  jung7126
 * @version $Id: IfDocLibListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfDocLibListService
{     
    /**
     *  grid find
     * @author  jung7126
     * @version $Id: IfDocLibListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @param ifDocLibCommonDTO
     * @since   1.0
     * 
     * @return 조회 결과 
     * @throws Exception
     */
    public List findList(IfDocLibCommonDTO ifDocLibCommonDTO,User user);    
    /**
     * delete
     * @author jung7126
     * @version $Id: IfDocLibListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
     * @since   1.0
     * 
     * @param deleteRows
     * @param ifDocLibCommonDTO 
     * @param user 
     * @return
     * @throws Exception
     */
    public int deleteList(String[] deleteRows, IfDocLibCommonDTO ifDocLibCommonDTO, User user) throws Exception;
    
    
    /**
     * 파일 업로드 
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     * 
     * @param map
     * @param fileList
     * @return 
     * @throws IOException 
     * @throws FileNotFoundException 
     */
    public int uploadFiles(Map map,FormFile[] fileList) throws FileNotFoundException, IOException;

}
