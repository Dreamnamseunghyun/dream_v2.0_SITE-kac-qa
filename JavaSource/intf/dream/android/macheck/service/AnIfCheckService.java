package intf.dream.android.macheck.service;

import java.util.List;
import java.util.Map;

/**
 *  service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface AnIfCheckService
{
    public List deviceCheck(Map map);
    public List skinCheck(Map map);
    public List versionCheck(Map map);
}
