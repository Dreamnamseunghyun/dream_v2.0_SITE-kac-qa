package intf.dream.android.online.pmi.day.service;

import java.util.List;
import java.util.Map;

/**
 *  service
 * @author  
 * @version $Id:  $
 * @since   1.0
 */
public interface AnOnPmiDayListService
{     
    public List findPmiDayList(Map map) throws Exception;
    public List findPointList(Map map) throws Exception;
    public List findRotationList(Map map) throws Exception;
    public List findPointHistList(Map map) throws Exception;
    public List findWoPointCount(Map map) throws Exception;
    public List findStatus(Map map) throws Exception;

    public int insertPoint(List list) throws Exception;
    public int updatePoint(List list) throws Exception;
    public int updateIsStarted(Map map) throws Exception;
}
