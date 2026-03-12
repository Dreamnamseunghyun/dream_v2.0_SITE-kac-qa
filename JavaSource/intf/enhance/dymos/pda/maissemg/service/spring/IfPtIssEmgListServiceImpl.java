package intf.enhance.dymos.pda.maissemg.service.spring;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.List;
import java.util.Map;

import org.json.simple.parser.ParseException;

import common.util.CommonUtil;
import intf.enhance.dymos.pda.maissemg.dao.IfPtIssEmgListDAO;
import intf.enhance.dymos.pda.maissemg.service.IfPtIssEmgListService;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.LongSerializationPolicy;
import com.google.gson.reflect.TypeToken;

/**
 * 긴급출고 - 목록 serviceimpl
 * @author kim21017
 * @version $Id: IfPtIssEmgListServiceImpl.java,v 1.0 2015/12/02 09:12:51 kim21017 Exp $
 * @since 1.0
 *
 * @spring.bean id="ifPtIssEmgListServiceTarget"
 * @spring.txbn id="ifPtIssEmgListService"
 * @spring.property name="ifPtIssEmgListDAO" ref="ifPtIssEmgListDAO"
 */
public class IfPtIssEmgListServiceImpl implements IfPtIssEmgListService
{
    private IfPtIssEmgListDAO ifPtIssEmgListDAO = null;

    public IfPtIssEmgListDAO getIfPtIssEmgListDAO() {
		return ifPtIssEmgListDAO;
	}

	public void setIfPtIssEmgListDAO(IfPtIssEmgListDAO ifPtIssEmgListDAO) {
		this.ifPtIssEmgListDAO = ifPtIssEmgListDAO;
	}

    public int savePtEmgIssueList(List list) throws ParseException
    {
        Type type = new TypeToken<List<Map<String, String>>>(){}.getType();

        int resultQty  = 0;
        for(Object obj : list)
        {
            Map map = (Map)obj;

            String ptEmgIssListId = ifPtIssEmgListDAO.getNextSequence("SQAPTEMGISSLIST_ID");
            
            ifPtIssEmgListDAO.insertPtEmgIssList(map, ptEmgIssListId);

            //Insert PDA W/O Log
            ifPtIssEmgListDAO.insertTxPtEmgIssList(map, ptEmgIssListId);
            

        }
        return resultQty;
    }


    public String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";

        return result;
    }

}

