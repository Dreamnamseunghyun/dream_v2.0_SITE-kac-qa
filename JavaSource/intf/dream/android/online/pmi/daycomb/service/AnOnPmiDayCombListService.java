package intf.dream.android.online.pmi.daycomb.service;

import java.util.List;
import java.util.Map;

/**
 *  service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface AnOnPmiDayCombListService
{     
    public List findPmiDayCombList(Map map) throws Exception;
    public List findPointList(Map map) throws Exception;
    public List findPreviousPointList(Map map) throws Exception;
    public List findRotationCount(Map map) throws Exception;
    public List findPointHistList(Map map) throws Exception;
    public List findWoPointCount(Map map) throws Exception;
    public List findStatus(Map map) throws Exception;

    public int updateIsStarted(Map map) throws Exception;
    public int insertPoint(List list) throws Exception;
    public int updatePoint(List list) throws Exception;
    public int updatePoints(List list) throws Exception;
}
