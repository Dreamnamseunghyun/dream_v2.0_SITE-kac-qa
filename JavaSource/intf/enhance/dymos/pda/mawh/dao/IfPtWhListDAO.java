package intf.enhance.dymos.pda.mawh.dao;

import java.util.List;
import java.util.Map;

/**
 * 부품창고 - 목록 dao
 * @author  ssong
 * @version $Id:$
 * @since   1.0
 */
public interface IfPtWhListDAO
{
    /**
     * grid find
     * @author  ssong
     * @version $Id:$
     * @since   1.0
     * 
     * @param ifPtWhCommonDTO
     * @return List
     */
    public List findPtWhList(Map map);
}