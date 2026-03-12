package intf.enhance.dymos.pda.mauser.dao;

import java.util.Map;

/**
 * 작업결과 - 목록 dao
 * @author  kim21017
 * @version $Id: IfLoginListDAO.java,v 1.0 2015/12/02 09:14:12 kim21017 Exp $
 * @since   1.0
 */
public interface IfLoginListDAO
{
    public int saveLoginLog(Map map);
}