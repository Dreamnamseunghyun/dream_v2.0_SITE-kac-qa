package intf.dream.android.online.mroman.service;

import java.util.List;
import java.util.Map;

/**
 *  service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface AnOnReqQnaMromanListService
{     
    public List findReqQnaMromanList(Map map) throws Exception;
    public List fileCopyList(Map map) throws Exception;
    public List findDocumentList(Map map) throws Exception;
}
