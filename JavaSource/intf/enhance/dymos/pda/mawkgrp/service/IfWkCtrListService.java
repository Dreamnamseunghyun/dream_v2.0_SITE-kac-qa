package intf.enhance.dymos.pda.mawkgrp.service;

import java.util.List;
import java.util.Map;

/**
 * 보전부서 - 목록 service
 * @author
 * @version $Id: $
 * @since   1.0
 */
public interface IfWkCtrListService
{
    /**
     *  grid find
     * @author  ssong
     * @version $Id: $
     * @param map
     * @since   1.0
     *
     * @return 조회 결과
     * @throws Exception
     */
    public List findWkCtrList(Map map);

}
