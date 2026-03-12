package intf.enhance.dymos.pda.maissemg.service;

import java.util.List;
import java.util.Map;

import org.json.simple.parser.ParseException;


/**
 * 작업결과 - 목록 service
 * @author  kim21017
 * @version $Id: IfPtIssEmgListService.java,v 1.0 2015/12/02 09:12:40 kim21017 Exp $
 * @since   1.0
 */
public interface IfPtIssEmgListService
{
    /**
     * Save Work Order Result
     * @author  jung7126
     * @version $Id:$
     * @since   1.0
     *
     * @param list
     * @return
     * @throws ParseException
     */
    public int savePtEmgIssueList(List list) throws ParseException;

}
