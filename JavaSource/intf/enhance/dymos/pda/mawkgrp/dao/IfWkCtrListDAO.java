package intf.enhance.dymos.pda.mawkgrp.dao;

import java.util.List;
import java.util.Map;

/**
 * 보전부서 - 목록 dao
 * @author
 * @version $Id: $
 * @since   1.0
 */
public interface IfWkCtrListDAO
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
    public List findWkCtrList(Map map);
}