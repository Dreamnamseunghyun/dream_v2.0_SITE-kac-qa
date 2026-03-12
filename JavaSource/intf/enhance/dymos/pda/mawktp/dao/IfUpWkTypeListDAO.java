package intf.enhance.dymos.pda.mawktp.dao;

import java.util.List;
import java.util.Map;

/**
 * 보전부서 - 목록 dao
 * @author
 * @version $Id: $
 * @since   1.0
 */
public interface IfUpWkTypeListDAO
{
    /**
     * grid find
     * @author
     * @version $Id: $
     * @since   1.0
     *
     * @param map
     * @return List
     */
    public List findUpWkTypeList(Map map);
}