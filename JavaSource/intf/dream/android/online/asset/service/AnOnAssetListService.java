package intf.dream.android.online.asset.service;

import java.util.List;
import java.util.Map;

/**
 *  service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface AnOnAssetListService
{     
    public List findAssetList(Map map) throws Exception;
    public List findAssetPartList(Map map) throws Exception;
    public List findAssetSpecList(Map map) throws Exception;
    public List findDocumentList(Map map) throws Exception;
    public List fileCopyList(Map map) throws Exception;
    public List findWoHistList(Map map) throws Exception;
}
