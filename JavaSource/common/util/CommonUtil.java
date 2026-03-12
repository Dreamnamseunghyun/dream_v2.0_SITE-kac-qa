package common.util;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.net.URL;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.log4j.Logger;
import org.apache.poi.hssf.usermodel.HSSFCellStyle;
import org.apache.poi.hssf.usermodel.HSSFFont;
import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormat;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.streaming.SXSSFCell;
import org.apache.poi.xssf.streaming.SXSSFRow;
import org.apache.poi.xssf.streaming.SXSSFSheet;
import org.apache.poi.xssf.streaming.SXSSFWorkbook;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.apache.struts.Globals;
import org.springframework.beans.BeansException;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.google.gson.FieldNamingStrategy;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;
import com.google.gson.stream.JsonWriter;

import common.bean.BaseDTO;
import common.bean.MwareConfig;
import common.bean.User;
import common.config.service.ConfigService;
import common.message.DataBaseMessageResources;
import common.struts.BaseAction;

/**
 * 공통으로 2군데 이상 사용하고, class를 따로 만들어 사용하지 않아도 될정도로 간단한 Util Method를 만들어 사용할때 이곳에
 * 만들어서 사용한다.
 * 
 * @author javaworker
 * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
 * @since 1.0
 */
public class CommonUtil
{
	private static final Logger logger = Logger.getLogger(CommonUtil.class);
    /**
     * main.jsp, menu.jsp 에서 사용된다. pMenuList 에서 Menu Id 가 Parent Id로 셋팅된 값을 찾아
     * 리턴한다.
     * 
     * @author javaworker
     * @since 1.0
     * @param pMenuList :
     *            전체 Menu List
     * @param pMenuId :
     *            Menu Id
     * @return subMenuHash
     */
    public static List getSubMenu(ArrayList<Map> pMenuList, String pMenuId)
    {
    	List returnList = new ArrayList();
    	
    	for(Map map : pMenuList)
    	{
    		if(pMenuId.equals(String.valueOf(map.get("pMenuId"))))
    		{
    			returnList.add(map);
    		}
    	}
    	
		return returnList;
    	
        /*String[][] tempSubMenu = new String[0][0];

        Hashtable tempHash = null;
        String tempParentId = null;
        int tempSize = 0;
        // Menu List 는 0 번째 메인 메뉴를 제외 하고 1번째 이상 서브 메뉴가 존재하여야한다.
        if (pMenuList != null && (tempSize = pMenuList.size()) < 2)
        {
            // 0 행렬로 셋팅하고 리턴한다.
            tempSubMenu = new String[0][0];
        }
        // 0 번째는 항상 Main Menu가 있기 때문에 1번부터 검색하면 된다.
        for (int i = 1; i < tempSize; i++)
        {
            tempHash = (Hashtable) pMenuList.get(i);
            // 검색된 Sub Menu의 parent Id
            tempParentId = (String) tempHash.get("parentId");
            // 검색된 parent id 와 파라메터로 넘어온 id를 비교한다.
            if (pMenuId.equals(tempParentId))
            {
                tempSubMenu = (String[][]) tempHash.get("menu");
                break;
            }
        }
        return tempSubMenu;*/
    }

    /**
     * 리턴 경로[path]에서 pageId를 추출한다.
     * 
     * @author javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since 1.0
     * @param path :
     *            page path
     * @return page id
     */
    public static String getPageIdFromPath(String path)
    {
        if (path == null || path.equals(""))
        {
            return "";
        }
        String pageId = "";
        StringTokenizer stPath = new StringTokenizer(path, ".");
        // 뒤에 확장자를 뺀 경로
        String tempPath = stPath.nextToken();
        // 확장자를 뺀 경로에서 마지막 값이 pageId 이다.
        stPath = new StringTokenizer(tempPath, "/");
        while (stPath.hasMoreTokens())
        {
            pageId = stPath.nextToken();
        }
        // 마지막 Token이 pageId 이다.
        return pageId;
    }
    
    public static String getPageIdFromREFERER(String path)
    {
        if (path == null || path.equals(""))
        {
            return "";
        }
       
        String pageId = "";
        StringTokenizer stPath = new StringTokenizer(path, "./");
        // 뒤에 확장자를 뺀 경로
        String tempPath = stPath.nextToken();
        
        while (stPath.hasMoreTokens())
        {
            if ("do".equals(tempPath))
            {
                break;
            }
            
            pageId = tempPath;
            tempPath = stPath.nextToken();          
        }

        // 마지막 Token이 pageId 이다.
        return pageId;
    }

    /**
     * HTML 본문 상단 공통 button을 생성
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param buttonId
     * @param buttonTtype
     * @return
     */
    public static String getButtonTag_TOP(HttpServletRequest request,
            String buttonId)
    {
        return CommonUtil.getButtonTag(request, buttonId, "top");
    }
    
    /**
     * HTML 본문 중간에 들어가는 button A 생성
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param buttonId
     * @param buttonTtype
     * @return
     */
    public static String getButtonTag_MIDA(HttpServletRequest request,
            String buttonId)
    {
        return CommonUtil.getButtonTag(request, buttonId, "midA");
    }
    
    /**
     * HTML 본문 하단 공통 button을 생성
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param buttonId
     * @param buttonTtype
     * @return
     */
    public static String getButtonTag_BOT(HttpServletRequest request,
            String buttonId)
    {
        return CommonUtil.getButtonTag(request, buttonId, "bot");
    }
    
    /**
     * 버튼이 해당 페이지에 있는경우 HTML태그를 생성해준다.
     * buttonId 는 T4Button 과 T4resource 테이블에 있는 Id 이어야 한다. 
     * 호출되는 스크립트 펑션은 go + buttionId(첫글자 대분자) 된다.
     * ex) buttonId : FIND
     * 호출 스크립트 펑션 : goFind(); 
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @param buttonId
     * @param buttonTtype
     * @return
     */
    public static String getButtonTag(HttpServletRequest request,
            String buttonId, String buttonTtype)
    {
        //===========================================================================
        // Security 에 있는지 체크
        String [] securityObjects = (String [])request.getAttribute("SEC_BUTTON");
        
        boolean securityFlag = false;
        for (int i=0; securityObjects != null && i<securityObjects.length; i++)
        {
            String securityObjectId = securityObjects[i];
            
            // security에 등록되어 있다면  저장되지 않게 한다.
            if (buttonId.equals(securityObjectId))
            {
                securityFlag = true;
            }
        }

        // security 에 등록되어있다면 hidden input 으로 생성되게 buttonName 에 null 셋팅
        if (securityFlag) return CommonUtil.getButtonTag(buttonId, null, buttonTtype);
        
        //==========================================================================
        DataBaseMessageResources dataBaseMessageResources =
            (DataBaseMessageResources)request.getAttribute(Globals.MESSAGES_KEY);
        //==========================================================================
        // Login User Instance
        User user = (User)request.getSession().getAttribute(request.getSession().getId());
        // message key : lang.pageId.keyId   ex) ko.BUTTON.CANCEL 
        String buttonName = dataBaseMessageResources.getMessage(user.getLocale(), "BUTTON." + buttonId);
        return CommonUtil.getButtonTag(buttonId, buttonName, buttonTtype);
    }
    
    /**
     * 버튼이 해당 페이지에 있는경우 HTML태그를 생성해준다.
     * buttonId 는 T4Button 과 T4resource 테이블에 있는 Id 이어야 한다. 
     * 호출되는 스크립트 펑션은 go + buttionId(첫글자 대분자) 된다.
     * ex) buttonId : FIND
     * 호출 스크립트 펑션 : goFind(); 
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param buttonId
     * @param buttonName
     * @param buttonType
     * @return
     */
    public static String getButtonTag(String buttonId, String buttonName, String buttonType)
    {
        String buttonTag = "";
        
        // 버튼 이름이 없는 경우는 security 에 적용되어서 hidden으로 제어시 호출
        if (buttonName != null)
        {
            // 글자수에 따라서 클래스 를 바꿔준다.
            String buttonClass = "";
            int strLength = buttonName.getBytes().length;
            if ("search".equals(buttonType))
            {
                // midD type 버튼은 길이랑 상관없이 style적용
                buttonClass = "btn_filter";
            }
            else if ("midD".equals(buttonType))
            {
                // midD type 버튼은 길이랑 상관없이 style적용
                buttonClass = "btn_midD";
            }
            else if ("treeP".equals(buttonType))
            {
                // midD type 버튼은 길이랑 상관없이 style적용
                buttonClass = "btn_treeP";
            }
            else if (strLength <= 4)
            {
                buttonClass = "btn_" + buttonType + "_2";
            }
            else if (strLength <= 6)
            {
                buttonClass = "btn_" + buttonType + "_3";
            }
            else if (strLength <= 8)
            {
                buttonClass = "btn_" + buttonType + "_4";
            }
            else if (strLength <= 10)
            {
                buttonClass = "btn_" + buttonType + "_6";
            }
            else
            {
                buttonClass = "btn_" + buttonType + "_8";
            }
            
            // 호출 function script 생성
            String functionName = "";
            /*
             * 저장 버튼은 스크립트를 바로 호출하지 않고,
             * callGoSave 안에서 goSave 를 호출한다.
             */ 
            if ("SAVE".equals(buttonId))
            {
                functionName = "callGo" + buttonId.substring(0, 1).toUpperCase() + 
                                          buttonId.substring(1).toLowerCase() +
                                          "();";
            }
            else
            {
                // 버튼을 클릭한 경우 호출되는 스크립트 펑션
                functionName = "go" + buttonId.substring(0, 1).toUpperCase() + 
                                      buttonId.substring(1).toLowerCase() +
                                      "();";
            }
            
//            buttonTag = "<span class='"+ buttonClass +"'><span class='text'>" +
//                        "<input id='" + buttonId + "' onfocus='this.blur();' type='button" +
//                                  "' value='" + buttonName + 
//                                  "' onClick='" + functionName + 
//                                  "' onfocus='this.blur();' onmouseover=\"this.style.cursor='pointer'\" /></span></span>";
            //Search 버튼인경우 value 값을 지정하지 않는다.
            if("search".equals(buttonType))
            {
                buttonTag = "<input id='" + buttonId + "' onfocus='this.blur();' type='button" +
                        "' class='" + buttonClass + 
                        "' onClick='" + functionName + 
                        "' onfocus='this.blur();' onmouseover=\"this.style.cursor='pointer'\" />";
                
            }else
            {
                buttonTag = "<input id='" + buttonId + "' onfocus='this.blur();' type='button" +
                        "' class='" + buttonClass + 
                         "' value='" + buttonName + 
                        "' onClick='" + functionName + 
                        "' onfocus='this.blur();' onmouseover=\"this.style.cursor='pointer'\" />";
            }
            

        }
        else
        {
            buttonTag = "<input name='" + buttonId + "' type='hidden' />";
        }
        
        return buttonTag;
    }
    
    /**
     * 삭제 예정
     * @deprecated
     */
    public static String getButtonUpTag(HttpServletRequest request,
            String buttonId, String buttonTtype)
    {
        return "";
    }
    
    /**
     * 스크립트 문자열로 바꾼다.
     * " --> \\"
     * ' --> \\'
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param scriptStr
     * @return
     */
    public static String toScript(String scriptStr)
    {
        scriptStr = scriptStr.replaceAll("\"", "\\\\\"");
        scriptStr = scriptStr.replaceAll("\'", "\\\\\'");
        return scriptStr;
    }
    
    /**
     * 스트링중에서 특정스트링을 대소문자 구별없이 변경한다.
     * 
     * @param target  바꾸려는 문자열을 가진 원본 
     * @param old  찾을 문자열 
     * @param newer  바꿔줄 문자열 
      */

     public static String replaceStr(String target, String old, String newer) 
     {
         target = target.toUpperCase();
         old = old.toUpperCase();

         int i = target.indexOf(old);
         if (i == -1) 
         {
            return target;
         }   

         StringBuffer buf = new StringBuffer();
         buf.append(target.substring(0, i) + newer);

         if (i + old.length() < target.length()) 
         {
            buf.append(replaceStr(target.substring(i 
                    + old.length(), target.length()), old, newer));
         }
         
         return buf.toString();
         
     }

    /**
     * String 배열 과 찾는 String을 넘겨서 같은 배열 index를 리턴한다.
     * page num 계산과 상세에서 이전 다음 계산시 사용한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param aCheckListNo
     * @param checkListNo
     * @return
     */
    public static int getSelecetedIndex(String[] aKeyListNo, String keyListNo)
    {
        int matchIndex = -1;
        int index = 0;
        
        if (aKeyListNo == null || keyListNo == null || "".equals(keyListNo))
        {
            return matchIndex;
        }
        
        for (int length=aKeyListNo.length; index<length; index++)
        {
            if (aKeyListNo[index].equals(keyListNo))
            {
                matchIndex = index;
                break;  // exit for
            }
        }
        
        return matchIndex;
    }
    
    /**
     * data에 - 가 붙여져서 있으면 - 를 빼주고,
     * 없으면 년월일로 나누어서 -를 붙여준다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String convertDate(String data)
    {
        String result = "";
        
        if (data == null || data.equals("") || data.length() < 7)
        {
        	if(data.length() == 6)
        	{
        		int tempIndex = data.indexOf("-");
            
	            // -1 이라면 '-'가 없는 경우이다.
	            if (tempIndex == -1)
	            {
	                result = data.substring(0, 4) + "-" + data.substring(4, 6);  
	            }
	            return result;
        	}
        	else
        		return data;
        }
        
        int tempIndex = data.indexOf("-");
        
        // -1 이라면 '-'가 없는 경우이다.
        if (tempIndex == -1)
        {
            result = data.substring(0, 4) + "-" + data.substring(4, 6) + "-" + data.substring(6);  
        }
        else
        {
            result = data.replaceAll("-", "");
        }
        
        return result;
    }
    
    /**
     * data의 값을 무조건 '-' 붙여준다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String dataToDate(String data)
    {
        String result = "";
        
        if (data.length() == 8)
        {
            result = data.substring(0, 4) + "-" + data.substring(4, 6) + "-" + data.substring(6); 
        }
        else if (data.length() == 6)
        {
            result = data.substring(0, 4) + "-" + data.substring(4);  
        }
        else
        {
            result = data;
        }

        return result;
    }
    
    /**
     * data의 값을 무조건 '-' 빼준다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String dateToData(String data)
    {
        String result = "";
        
        // 10자리가 아니라면 리턴한다.
        if (data == null || data.length() != 10)
        {
            return data;
        }
        
        result = data.replaceAll("-", "");

        return result;
    }
    
    /**
     * 시간에 : 가 붙여져서 있으면 : 를 빼주고,
     * 없으면 시 분으로 나누어서 :를 붙여준다.
     * @author  유영근
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String convertTime(String data)
    {
        String result = "";
        
        //if (data == null || data.equals("") || data.length() < 4)
        if (data == null || data.equals(""))
        {
            return data;
        }
        
        int tempIndex = data.indexOf(":");
        
        // -1 이라면 ':'가 없는 경우이다.
        if (tempIndex == -1)
        {
            if(data.length() == 6)
            {
                result = data.substring(0, 2) + ":" + data.substring(2, 4) + ":" + data.substring(4, 6);
            }
            else if(data.length() == 4)
            {
                result = data.substring(0, 2) + ":" + data.substring(2, 4);
            }
            else if(data.length() < 4)
            {
                result = data.substring(0, data.length()-2) + ":" + data.substring(data.length()-2, data.length());
            }
            else
            {
            	result = data.substring(0, data.length()-4) + ":" + data.substring(data.length()-4, data.length()-2) + ":" + data.substring(data.length()-2, data.length());
            }
        }
        else
        {
            result = data.replaceAll(":", "");
        }
        
        return result;
    }
    
    /**
     * 금액에 ,가 붙여져서 있으면 , 를 빼주고
     * 없으면 3자리 단위로 나우어서 ,를 붙여준다.
     * @author  oikesismiz
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String convertMoney(String money)
    {
        String result = "";
        
        if (money == null || money.equals(""))
        {
            return money;
        }
        
        // 마이너스 값 여부 체크 및 제거 
        boolean isMinus = false;
        if(money.startsWith("-"))
        {
            isMinus = true;
            money = money.replaceAll("-", "");
        }
        
        // 소수점이 붙은 index
        int commaIndex = money.indexOf(".");
        
        String decimalStr = "";
        if (commaIndex != -1)
        {
            decimalStr = money.substring(commaIndex+1);
            money = money.substring(0, commaIndex);
        }
        
        int tempIndex = money.indexOf(",");
        
        // -1 이라면 ','가 없는 경우이다.
        if (tempIndex == -1)
        {
        	for(int i = money.length(); i > 0; i-=3)
        	{
        		if(i - 3 <= 0 || i == 0)
        			result = money.substring(0, i) + result;
        		else
        			result = "," + money.substring(i-3, i) + result;
        	}
         }
        else
        {
            result = money.replaceAll(",", "");
        }
        
        if (commaIndex != -1)
        {
            result = result+"."+decimalStr;
        }
        
        if(isMinus) result = "-" + result;
        
        return result;
    }
    
    
    
    public static String convertString(Object obj)
    {
        String result = String.valueOf(obj);
        if(result == "null") result = "";

        return result;
    }
    
    
    /**
     * parameter 셋팅시 
     * null 인경우 '' 를 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param param
     * @return
     */
    public static String nullToBlank(String param)
    {
        if (param == null || "null".equals(param))
        {
            return "";
        }
        
        return param;
    }
    
    /**
     * 수자원 공사에서 사용한다.
     * ISO-8859-1 --> KSC5601 로한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @return
     * @throws UnsupportedEncodingException 
     */
    public static String convertEncoding(String orginData) 
    {
        /*
        String data = "";
        try 
        {
            data = new String(orginData.getBytes("ISO-8859-1"), "KSC5601");   
        }
        catch (Exception ex)
        {
            data = orginData;
        }
        
        return data;
        */
        return orginData;
    }
    
    /**
     * 수자원 공사에서 사용한다.
     * KSC5601 --> ISO-8859-1 로한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @return
     * @throws UnsupportedEncodingException 
     */
    public static String convertDecoding(String orginData)
    {
        /*
        String data = "";
        
        try
        {
            data = new String(orginData.getBytes("KSC5601"), "ISO-8859-1");
        }
        catch (Exception ex)
        {
            data = orginData;
        }
        
        return data;
        */
        return orginData;
    }
    
    /**
     * \ 를 \\ 로 바꾸어준다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginData
     * @return
     */
    public static String convertDataToWeb(String orginData)
    {
        String resultData = "";
        
        java.util.StringTokenizer stTemp = new java.util.StringTokenizer(orginData, "\\");
        
        String temp = "";
        while (stTemp.hasMoreTokens())
        {
            temp = stTemp.nextToken();
            if (stTemp.hasMoreTokens())
            {
                resultData = resultData + temp + "\\\\";
            }
            else
            {
                resultData = resultData + temp;
            }
        }
        
        return resultData;
    }
 
    /**
     * String 을 int 형으로 형변환한다.
     * 입력 인자가 null 이거나 int 형으로 변환이 안된다면 0 을 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public static int parseInt(String str)
    {
        int iStr = 0;
        
        try 
        {
            iStr = Integer.parseInt(str);
        }
        catch(Exception ex){}
        
        return iStr;
    }
    
    /**
     * String 을 double 형으로 형변환한다.
     * 입력 인자가 null 이거나 double 형으로 변환이 안된다면 0 을 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @return
     */
    public static double parseDouble(String str)
    {
    	double iStr = 0;
    	
    	try 
    	{
    		iStr = Double.parseDouble(str);
    	}
    	catch(Exception ex){}
    	
    	return iStr;
    }
    
    /**
     * Button 이 해당 페이지에 없는 경우 Hidden 으로 input 을 만들어서
     * 버튼 제어시 스크립트 오류가 발생하지 않게 한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param buttonName
     * @return
     */
    public static String makeHiddenButton(String buttonName)
    {
        String buttonTag = "<script>" +
                                "document.getElementById('buttonHiddenTab').insertAdjacentHTML('BeforeEnd', '<input type=hidden name="+buttonName+" />')" +
                            "</script>";
        return buttonTag;
    }

    /**
     * 개행 문자를 \n 로 바꾸어준다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param request
     * @return
     */
    public static String converEscapeChar(String request)
    {
        if (request == null)
        {
            return "";
        }
        
        return request.replaceAll("\\n", "\\\\n");
    }

    /**
     * 이전 다음 버튼을 셋팅하는 공통 함수
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param noticeNo
     * @param noticeNo2
     * @return
     */
    public static String[] getPrevNextButton(String[] aKeyArray, String key)
    {
        String [] prevNextButton = {"", ""};

        int index = CommonUtil.getSelecetedIndex(aKeyArray, key);
        
        if (index == -1) return prevNextButton;
        
        if (index != 0)
        {
            prevNextButton[0] = aKeyArray[index-1];     // 이전 Key 번호
        }
        
        if (aKeyArray == null || index == aKeyArray.length-1 || aKeyArray.length == 0)
        {
            prevNextButton[1] = "";
        }
        else
        {
            prevNextButton[1] = aKeyArray[index+1];     // 다음 Key 번호
        }
        
        return prevNextButton;
    }
    
    /**
     * List 에 값을 Key 값만을 추출하여 String 배열로 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param resultList
     * @param string
     * @return
     */
    public static String[] getKeyArray(List resultList, String keyNoName)
    {
        // return 할 String [] 에 조회된 결과의 rows 만큼 size를 잡는다.
        String [] sResults = new String[resultList.size()];
        
        Iterator rowIter = resultList.iterator();
        Map rowMap = null;

        for (int i = 0; rowIter.hasNext(); i++)
        {
            rowMap = (Map)rowIter.next(); // 해당 row의 컬럼 Map을 추출한다.
            
            sResults[i] = rowMap.get(keyNoName).toString();
        }
        
        return sResults;
    }
    
    /**
     * 첫번째 배열과 두번째 배열을 더해서 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param firstArray
     * @param secondArray
     * @return
     */
    public static String[] addTwoStringArray(String[] firstArray, String[] secondArray)
    {
        String [] resultArray = null;
        
        try
        {
            int firstKeyLength = firstArray.length;
            int secondKeyLength = secondArray.length;
            
            resultArray = new String[firstKeyLength + secondKeyLength];

            int tempKeyIndex = 0;
            for (tempKeyIndex=0; tempKeyIndex<firstKeyLength; tempKeyIndex++)
            {
                resultArray[tempKeyIndex] = firstArray[tempKeyIndex];
            }
            
            for (int i=0; i<secondKeyLength; i++, tempKeyIndex++)
            {
                resultArray[tempKeyIndex] = secondArray[i];
            }
        }
        catch(Exception ex) 
        {
            ex.printStackTrace();
        }
        
        return resultArray;
    }
    
    /**
     * 첫번째 List에 뒤의 List를 추가해서 리턴한다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginList
     * @param dumpList
     * @return
     */
    public static List addListToList(List orginList, List dumpList)
    {
        if (orginList == null) return dumpList;
        if (dumpList == null) return orginList;
        
        int dumpLength = dumpList.size();
        
        for (int i=0; i<dumpLength; i++)
        {
            orginList.add(dumpList.get(i));
        }
        
        return orginList;
    }
    
    /**
     * Grid 오류나는 특수문자 표시가능한 Data 형태로 변환
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginData
     * @return
     */
    public static String replaceGridChar(String orginData)
    {
        orginData = orginData.replaceAll("\\\\", "\\\\\\\\");
        //orginData = orginData.replaceAll("&", "&amp;");
        orginData = orginData.replaceAll("\"", "&quot;");
        orginData = orginData.replaceAll("<", "&lt;");
        orginData = orginData.replaceAll(">", "&gt;");
        orginData = orginData.replaceAll("\\r", "\\\\r");
        orginData = orginData.replaceAll("\\n", "\\\\n");
        //orginData = orginData.replaceAll("\\n", "");
        return orginData;
    }
    
    /**
     * html 태그 제거 후 text만 추출
     * @author  wondo
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginData
     * @return
     */
    public static String getText(String content) 
    {    
        Pattern SCRIPTS = Pattern.compile("<(no)?script[^>]*>.*?</(no)?script>",Pattern.DOTALL);    
        Pattern STYLE = Pattern.compile("<style[^>]*>.*</style>",Pattern.DOTALL);    
        Pattern TAGS = Pattern.compile("<(\"[^\"]*\"|\'[^\']*\'|[^\'\">])*>");    
        //Pattern nTAGS = Pattern.compile("<\\w+\\s+[^<]*\\s*>");    
        Pattern ENTITY_REFS = Pattern.compile("&[^;]+;");    
        Pattern WHITESPACE = Pattern.compile("\\s\\s+");    
            
        Matcher m;    
            
        m = SCRIPTS.matcher(content);    
        content = m.replaceAll("");    
        m = STYLE.matcher(content);    
        content = m.replaceAll("");
        m = TAGS.matcher(content);    
        content = m.replaceAll("");    
        m = ENTITY_REFS.matcher(content);    
        content = m.replaceAll("");    
        m = WHITESPACE.matcher(content);    
        content = m.replaceAll(" ");            
            
        return content;    
    }
    
    /**
     * 문자열 특수문자를 HTML 로 만든다.
     * @author  javaworker
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginData
     * @return
     */
    public static String strToHtml(String orginData)
    {
        if (orginData == null) return "";
        
        orginData = orginData.replaceAll("\\\\", "\\\\\\\\");
        orginData = orginData.replaceAll("\"", "&quot;");
        orginData = orginData.replaceAll("<", "&lt;");
        orginData = orginData.replaceAll(">", "&gt;");
        orginData = orginData.replaceAll("\\r", "<p>");
        orginData = orginData.replaceAll("\\n", "<p>");

        return orginData;
    }
    
    /**
     * 문자열 /n을  <br> 로 만든다.
     * @author  sun
     * @version $Id: CommonUtil.java,v 1.1 2013/08/30 09:09:47 javaworker Exp $
     * @since   1.0
     * 
     * @param orginData
     * @return
     */
    public static String strToBr(String orginData)
    {
        if (orginData == null) return "";
        	orginData = orginData.replaceAll("\\n", "<br>");

        return orginData;
    }
    
    /**
     * Make Head from TAGRID
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param resultList
     * @return
     */
    public static Map makeHeaderJson(List resultList)
    {
        List newResultList = new ArrayList();

        for(int i = 0; resultList.size() > i ; i++)
        {
            Map test = (Map)resultList.get(i);
            Iterator iter = test.keySet().iterator();
            Map headMap = new HashMap();
            
            while(iter.hasNext())
            {
                String key = (String)iter.next();
                String value = String.valueOf(test.get(key));
                
                if(key.toLowerCase().equals("id")) value = value.toUpperCase();

                headMap.put(key.toLowerCase(), value == null?"":value);
                
                headMap.remove("height");
            }
            newResultList.add(headMap); 
        }
        Map testmap = new HashMap();
        testmap.put("head", newResultList);
        return testmap;
        
    }
    
    /**
     * Make Head from result List
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param resultList
     * @param request 
     * @return
     */
    public static Map makeHeaderJsonByList(List resultList, HttpServletRequest request)
    {
      List headList = new ArrayList();
      
      if(resultList.size() > 0)
      {
          Set key = ((Map)resultList.get(0)).keySet();
          
          Iterator headIter = key.iterator();
          int listSize = key.size();
          
          //==========================================================================
          DataBaseMessageResources dataBaseMessageResources =
                  (DataBaseMessageResources)request.getAttribute(Globals.MESSAGES_KEY);
          //==========================================================================
          User user = (User)request.getSession().getAttribute(request.getSession().getId());
          
          int colCnt = 0;
          Iterator cnt = key.iterator();
          while(cnt.hasNext())
          {
              String headkey = (String)cnt.next();
              if(!headkey.startsWith("Z")) colCnt++;
          }

          while(headIter.hasNext())
          {
              Map headMap = new HashMap();
              
              String headkey = (String)headIter.next();
              headMap.put("id", headkey);
//              headMap.put("width", Math.round(1000/listSize));
              headMap.put("width", Math.round(770/colCnt));
              headMap.put("type", headkey.equals("ISDELCHECK")?"ch":"ro");
              headMap.put("align", "left");
              headMap.put("sort", "str");
              headMap.put("hidden", headkey.startsWith("Z")?"true":"false");
              
              headMap.put("value",dataBaseMessageResources.getMessage(user.getLocale(), headkey));

              headList.add(headMap);
          }
      }
      
      Map testmap = new HashMap();
      testmap.put("head", headList);
      testmap.put("data",makeJsonNoUpper(resultList));
      return testmap;
        
    }
    
    public static Map makeHeaderJsonByListForRpt(List resultList, HttpServletRequest request)
    {
      List headList = new ArrayList();
      
      if(resultList.size() > 0)
      {
          Iterator headIter = ((Map)resultList.get(0)).keySet().iterator();
          int listSize = ((Map)resultList.get(0)).keySet().size();
          
          //==========================================================================
          DataBaseMessageResources dataBaseMessageResources =
                  (DataBaseMessageResources)request.getAttribute(Globals.MESSAGES_KEY);
          //==========================================================================
          User user = (User)request.getSession().getAttribute(request.getSession().getId());
          
          while(headIter.hasNext())
          {
              Map headMap = new HashMap();
              
              String headkey = (String)headIter.next();
              headMap.put("id", headkey);
              headMap.put("width", Math.round(1000/listSize));
//              headMap.put("width", "*");
              headMap.put("type", headkey.equals("ISDELCHECK")?"ch":"ro");
              headMap.put("align", "center");
              headMap.put("sort", "str");
              headMap.put("hidden", "false");
              
//              headMap.put("value",dataBaseMessageResources.getMessage(user.getLocale(), "LABEL." + headkey));
              headMap.put("value",headkey);

              
              headList.add(headMap);
          }
      }
      
      Map testmap = new HashMap();
      testmap.put("head", headList);
      testmap.put("data",makeJsonNoId(resultList));
      return testmap;
        
    }
    
    public static Map makeHeaderJsonByListAtoCmp(List resultList)
    {
      List headList = new ArrayList();
      
      if(resultList.size() > 0)
      {
          Iterator headIter = ((Map)resultList.get(0)).keySet().iterator();
          int listSize = ((Map)resultList.get(0)).keySet().size();
          
          int hdCnt = 1;
          while(headIter.hasNext())
          {
              Map headMap = new HashMap();
              
              String headkey = (String)headIter.next();
              headMap.put("id", headkey.toUpperCase());
//              headMap.put("width", Math.round(1000/listSize));
              headMap.put("width", "*");
              headMap.put("type", headkey.equals("ISDELCHECK")?"ch":"ro");
              headMap.put("align", "left");
              headMap.put("sort", "str");
              headMap.put("hidden", "ZDISPLAY".equals(headkey.toUpperCase())?"false":"true");
              
              headMap.put("value",headkey);
              
              headList.add(headMap);
              
              hdCnt++;
          }
      }
      
      Map testmap = new HashMap();
      testmap.put("head", headList);
      testmap.put("data",makeJsonNoId(resultList));
      return testmap;
        
    }
    
    /**
     * Make json Result List 
     * @author  Mark
     * @version $Id: codetemplates.xml,v 1.1 2007/02/15 06:41:03 dawn Exp $
     * @since   1.0
     * 
     * @param resultList
     * @return
     */
    public static Map makeResultJson(List resultList)
    {
        Map header = new HashMap();
        
        List newResultList = makeJson(resultList);
        
        header.put("data", newResultList);

        return header;
        
    }
    
    public static Map makeResultAndroidJson(List resultList)
    {
        Map header = new HashMap();
        
        List newResultList = makeJsonNoId(resultList);
        
        header.put("data", newResultList); 

        return header;
        
    }
    
    public static String makeJsonString(List resultList) throws IOException
    { 	
    	Gson gson = new GsonBuilder().serializeNulls().disableHtmlEscaping().setFieldNamingStrategy(new UnderScoreToUpper()).create();

    	ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DataOutputStream oos = new DataOutputStream(bos);

        JsonWriter writer = new JsonWriter(new OutputStreamWriter(oos,"UTF8"));
//        writer.setIndent("  ");
        writer.beginArray();
        gson.toJson(resultList, List.class, writer);
        writer.endArray();
        writer.close();
        
        String jsonString  = bos.toString("UTF-8");

//        System.out.println(jsonString);
        jsonString = jsonString.substring(jsonString.indexOf("[")+1 , jsonString.length()-1);
        jsonString = jsonString.replaceAll("\"ID\"", "id");
        jsonString = jsonString.replaceAll("\"OPEN\"", "open");
        jsonString = jsonString.replaceAll("\"false\"", "false");
        jsonString = jsonString.replaceAll("\"true\"", "true");
        jsonString = jsonString.replaceAll("\"ROWS\"", "rows");
        jsonString = jsonString.replaceAll("\"id\"", "id");
        
    	return jsonString;
    }
    
    public static String makeJsonString(Map resultMap) throws IOException
    {
    	Gson gson = new GsonBuilder().serializeNulls().disableHtmlEscaping().setFieldNamingStrategy(new UnderScoreToUpper()).create();

        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        DataOutputStream oos = new DataOutputStream(bos);
        Type listType = new TypeToken<List<Map>>(){}.getType();

        JsonWriter writer = new JsonWriter(new OutputStreamWriter(oos,"UTF8"));
//        writer.setIndent("  ");
        writer.beginArray();
        gson.toJson(resultMap, Map.class, writer);
        writer.endArray();
        writer.close();
        
        String jsonString  = bos.toString("UTF-8");
        
        jsonString = jsonString.substring(jsonString.indexOf("[")+1 , jsonString.length()-1);
//        jsonString = jsonString.replaceAll("\"ID\"", "id");
        
    	return jsonString;
    }
    
    private static class UnderScoreToUpper implements FieldNamingStrategy{

        @Override
        public String translateName(Field f) {

            String name = f.getName();

            Pattern p = Pattern.compile("[_][a-z]{1}");

            Matcher m = p.matcher(name);

            while(m.find()){
                String c = m.group(0).replace("_", "").toUpperCase();
                name = name.replace(m.group(0), c);
            }
            return name;
        }

    }
    public static List makeNullToBlank(List resultList)
    {
        return makeJson(resultList);
    }
    
    public static List makeJson(List resultList)
    {
    	List newResultList = new ArrayList();
        LinkedHashMap newMap = new LinkedHashMap();
        
        for(int i = 0; resultList.size() > i ; i++)
        {
            Map test = (Map)resultList.get(i);
            newMap.clear();
            
            Iterator iter = test.keySet().iterator();
            
            while(iter.hasNext())
            {
                String key = (String)iter.next();
                newMap.put(key.toUpperCase(), test.get(key) == null?"":test.get(key));
            }
            String id = UUID.randomUUID().toString().replace("-", "")+i;
            
            newMap.put("ID", id);
            newResultList.add(newMap.clone()); 
        }

        return newResultList;
    }
    
    public static List makeJsonNoId(List resultList)
    {
    	List newResultList = new ArrayList();
        LinkedHashMap newMap = new LinkedHashMap();
        
        for(int i = 0; resultList.size() > i ; i++)
        {
            Map test = (Map)resultList.get(i);
            newMap.clear();
            
            Iterator iter = test.keySet().iterator();
            
            while(iter.hasNext())
            {
                String key = (String)iter.next();
                newMap.put(key.toUpperCase(), test.get(key) == null?"":test.get(key));
            }
            newResultList.add(newMap.clone()); 
        }

        return newResultList;
        
    }
    
    public static List makeJsonNoUpper(List resultList)
    {
        List newResultList = new ArrayList();

        for(int i = 0; resultList.size() > i ; i++)
        {
            Map test = (Map)resultList.get(i);
//            LinkedHashMap newTest = new LinkedHashMap();
//            newTest.putAll(test);
            
            LinkedHashMap newMap = new LinkedHashMap();
            
            Iterator iter = test.keySet().iterator();
            
            while(iter.hasNext())
            {
                String key = (String)iter.next();
                newMap.put(key, test.get(key) == null?"":test.get(key));
            }
            newResultList.add(newMap); 
        }

        return newResultList;
        
    }
    
    public static List makeTreeResultJson(List resultList)
    {
        //Map header = new HashMap();
        
/*        List newResultList = new ArrayList();

        for(int i = 0; resultList.size() > i ; i++)
        {
            Map test = (Map)resultList.get(i);
            Map newTest = new HashMap();
            newTest.putAll(test);
            
            Iterator iter = newTest.keySet().iterator();

            while(iter.hasNext())
            {
                String key = (String)iter.next();

                test.put(key.toLowerCase(), test.get(key) == null?"":test.get(key));
            }

            newResultList.add(test); 
        }

        //header.put("data", newResultList);
*/        return makeJsonNoId(resultList);
        
    }
    public static String[] makeRepRemoval(String[] arr){
    	ArrayList<String> tempArr = new ArrayList<String>();
		for (int i = 0; i < arr.length; i++) {
			boolean isHad = false;
			if(tempArr.size()==0){
				tempArr.add(arr[i]);
			}else{
				for (int j = 0; j < tempArr.size(); j++) {
					if(arr[i].equals(tempArr.get(j))){
						isHad = true;
					}
				}
				if(!isHad)
					tempArr.add(arr[i]);
			}
		}
		
		String[] reArr = new String[tempArr.size()];
    	for (int i = 0; i < tempArr.size(); i++) {
    		reArr[i] = tempArr.get(i);
		}
    	return reArr;
    }
    
    public static void exportXLSXfromMaps(List headList, List data, String excelName , HttpServletRequest req, HttpServletResponse res) throws IOException
    {
    	exportXLSXfromMaps_SXSSF(headList, data, excelName, req, res);
    	
    	// 기존 코드
    	// autoSizeColumn() 메서드 이슈로 2025-08 이후로 사용 안함.(문제생길경우 원복)
//    	exportXLSXfromMaps_XSSF(headList, data, excelName, req, res);
    }
    
    
    public static void exportXLSXfromMaps_SXSSF(List headList, List data, String excelName , HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        List newHeadList = new ArrayList();
    	
        // SXSSF 스트리밍 워크북: 메모리에 최근 100행만 유지
        SXSSFWorkbook wb = new SXSSFWorkbook(100);
        // 필요시: 임시파일 압축 (대용량 처리시...)
        // wb.setCompressTempFiles(true);
        
        BufferedInputStream bis = null;
        BufferedOutputStream bos = null;
        File tempFile = null;
        
        try {
            SXSSFSheet sheet = (SXSSFSheet) wb.createSheet("sheet");

            // ===== 스타일 구성 (POI 3.11: enum 대신 CellStyle 상수 사용) =====
            DataFormat df = wb.createDataFormat();
            
            // 헤더 스타일
            CellStyle headerStyle = wb.createCellStyle();
            headerStyle.setFillForegroundColor(IndexedColors.LIGHT_GREEN.getIndex());
            headerStyle.setFillPattern(CellStyle.SOLID_FOREGROUND);
            headerStyle.setBorderBottom(CellStyle.BORDER_THIN);
            headerStyle.setBorderLeft(CellStyle.BORDER_THIN);
            headerStyle.setBorderRight(CellStyle.BORDER_THIN);
            headerStyle.setBorderTop(CellStyle.BORDER_THIN);
            headerStyle.setAlignment(CellStyle.ALIGN_CENTER);
            headerStyle.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            headerStyle.setDataFormat(df.getFormat("@"));
            
            //폰트 객체 생성
            Font headerFont = wb.createFont();
            headerFont.setFontHeightInPoints((short)10);
            headerFont.setBoldweight(Font.BOLDWEIGHT_BOLD); // 3.11 방식
            headerStyle.setFont(headerFont);
            
            // 본문 기본 스타일(왼쪽 정렬)
            CellStyle bodyLeft = wb.createCellStyle();
            bodyLeft.setAlignment(CellStyle.ALIGN_LEFT);
            bodyLeft.setVerticalAlignment(CellStyle.VERTICAL_CENTER);
            bodyLeft.setBorderTop(CellStyle.BORDER_THIN);
            bodyLeft.setBorderBottom(CellStyle.BORDER_THIN);
            bodyLeft.setBorderLeft(CellStyle.BORDER_THIN);
            bodyLeft.setBorderRight(CellStyle.BORDER_THIN);
            bodyLeft.setDataFormat(df.getFormat("@"));
            
            // 본문 중앙/우측 - 필요한 경우 사용
            CellStyle bodyCenter = wb.createCellStyle();
            bodyCenter.cloneStyleFrom(bodyLeft);
            bodyCenter.setAlignment(CellStyle.ALIGN_CENTER);
            CellStyle bodyRight = wb.createCellStyle();
            bodyRight.cloneStyleFrom(bodyLeft);
            bodyRight.setAlignment(CellStyle.ALIGN_RIGHT);
            
            // ===== 헤더 작성 =====
            SXSSFRow headerRow = (SXSSFRow) sheet.createRow(0);
            headerRow.setHeight((short)512); //셀 높이 설정
            
            int k = 0; // colIdx
            for (Object obj : headList) {
                Map headMap = (Map) obj;

                String hidden  = String.valueOf(headMap.get("HIDDEN"));
                String colId   = String.valueOf(headMap.get("ID"));
                String colName = String.valueOf(headMap.get("VALUE"));
                // width 키 호환: WIDTH/width 둘 다 지원
                Object wObj = headMap.containsKey("WIDTH") ? headMap.get("WIDTH") : headMap.get("width");
                String colWidth = (wObj == null ? "" : String.valueOf(wObj));

                if("FALSE".equals(hidden.toUpperCase())) {
                	SXSSFCell cell = (SXSSFCell) headerRow.createCell(k);
                	cell.setCellValue(colName);
                    cell.setCellStyle(headerStyle);

                    int colW = Integer.parseInt(colWidth) * 40;
                    sheet.setColumnWidth(k, colW);
                    
                    newHeadList.add(obj);
                    k++;
                }
            }
            
            // 헤더 고정
            sheet.createFreezePane(0, 1, 0, 1);

            // ===== 데이터 작성 =====
            int i = 0; // rowIdx
            for (Object obj : data) {
                SXSSFRow dataRow = (SXSSFRow) sheet.createRow(i+1);
                
                Map<String,String> record=(Map)obj;
                
                CellStyle style2 = wb.createCellStyle();

                int j = 0;
                for (Object headRowObj : newHeadList) {
                	Map headRowMap = (Map)headRowObj;
                    String headKey = String.valueOf(headRowMap.get("ID"));

                    for (String key : record.keySet()) {
                    	if(!headKey.toUpperCase().equals(key.toUpperCase())) continue;
                    	
                    	String colVal = String.valueOf(record.get(key));
                    	if("null".equals(colVal)) colVal = "";
                    	
                    	SXSSFCell cell = (SXSSFCell) dataRow.createCell(j);
                    	cell.setCellValue(colVal);
                        cell.setCellStyle(bodyLeft);
                        
                        j++;
                    }// end for record key
                    
                }// end for newHeadList
                
                i++;
            }// end for data

            // 다운로드 진행률 계산을 위한 임시 파일 생성
            tempFile = File.createTempFile("xlsx_", ".xlsx");
            FileOutputStream fos = null;
            try {
                fos = new FileOutputStream(tempFile);
                wb.write(fos);
                fos.flush();
            } finally {
                if (fos != null) try { fos.close(); } catch (Exception ignore) {}
            }
            
            // SXSSF temp 정리
            try { wb.dispose(); } catch (Exception ignore) {}
            try { wb.close(); } catch (Exception ignore) {}
            
            // ===== 응답 헤더 =====
            String fileName = excelName + DateUtil.getDateTime() + ".xlsx";
            res.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
            res.setHeader("Content-Disposition", "attachment; filename=" + K2E(fileName) + ";");
            res.setCharacterEncoding("UTF-8");
            // 캐싱 방지 (표준 방식)
            res.setHeader("Cache-Control", "no-store, no-cache, must-revalidate");
            res.setHeader("Pragma", "no-cache");   // HTTP/1.0 구형 브라우저 대비
            res.setDateHeader("Expires", 0);       // 즉시 만료 처리
            
            long len = tempFile.length();
            if (len <= Integer.MAX_VALUE) res.setContentLength((int) len);
            else res.setHeader("Content-Length", String.valueOf(len)); // 서블릿 3.1 미만 호환

            // ===== 파일 -> 응답 스트림 복사 (한 번만) =====
            byte[] buffer = new byte[8192];
            int read;
            bis = new BufferedInputStream(new FileInputStream(tempFile));
            bos = new BufferedOutputStream(res.getOutputStream());

            while ((read = bis.read(buffer)) != -1) {
                bos.write(buffer, 0, read);
            }
            bos.flush();

        } finally {
            if (bos != null) try { bos.close(); } catch (Exception ignore) {}
            if (bis != null) try { bis.close(); } catch (Exception ignore) {}
            try { tempFile.delete(); } catch (Exception ignore) {}
        }
            
    }
    
    public static void exportXLSXfromMaps_XSSF(List headList, List data, String excelName , HttpServletRequest req, HttpServletResponse res) throws IOException
    {
        List newHeadList = new ArrayList();
        
        XSSFWorkbook wb = new XSSFWorkbook();

        XSSFSheet sheet = wb.createSheet("sheet");
        
        //스타일 객체 생성
        XSSFCellStyle style = wb.createCellStyle();
        
        //셀 스타일
        style.setFillBackgroundColor(HSSFColor.WHITE.index);
        style.setFillForegroundColor(HSSFColor.LIGHT_GREEN.index);
        style.setFillPattern(HSSFCellStyle.SOLID_FOREGROUND);
        //보더 스타일
        style.setBorderBottom(HSSFCellStyle.BORDER_THIN);
        style.setBottomBorderColor(HSSFColor.BLACK.index);
        style.setBorderLeft(HSSFCellStyle.BORDER_THIN);
        style.setLeftBorderColor(HSSFColor.BLACK.index);
        style.setBorderRight(HSSFCellStyle.BORDER_THIN);
        style.setRightBorderColor(HSSFColor.BLACK.index);
        style.setBorderTop(HSSFCellStyle.BORDER_THIN);
        style.setTopBorderColor(HSSFColor.BLACK.index);
        style.setAlignment(HSSFCellStyle.ALIGN_CENTER_SELECTION);
        style.setVerticalAlignment(HSSFCellStyle.VERTICAL_CENTER);
        //폰트 객체 생성
        XSSFFont font = wb.createFont(); 
        
        font.setFontHeightInPoints((short)10); //폰트 크기
        font.setBoldweight(HSSFFont.BOLDWEIGHT_BOLD); //폰트 굵게

        style.setFont(font); 

        // Header Set
        XSSFRow headerRow = sheet.createRow(0);
        
        //셀 높이 설정
        headerRow.setHeight((short)512);
        
        Map<String, String> headMapA = new HashMap<String, String>();
        int k = 0;
        for(Object obj : headList)
        {
            Map headMap = (Map)obj;
            
            String hidden = String.valueOf(headMap.get("HIDDEN"));
            String colId = String.valueOf(headMap.get("ID"));
            String colName = String.valueOf(headMap.get("VALUE"));
            String colWidth = String.valueOf(headMap.get("width"));

            if("FALSE".equals(hidden.toUpperCase()))
            {
                XSSFCell cell = headerRow.createCell(k);
                
                style.setAlignment(HSSFCellStyle.ALIGN_CENTER);
                
                cell.setCellStyle(style);
                cell.setCellValue(colName);
                
                headMapA.put(colId.toUpperCase(), colName);
                sheet.autoSizeColumn(k); //셀 사이즈(width) 자동 조정
                
                int colW = Integer.parseInt(colWidth) * 40;

                sheet.setColumnWidth(k, colW);
                
                newHeadList.add(obj);
                k++;
            }
//            else headList.remove(obj);

        }
        
        sheet.createFreezePane( 0, 1, 0, 1 );

        int i = 0;
        for(Object obj : data)
//        for (int i=0,len=data.size();i<len;i++)
        {
            XSSFRow dataRow = sheet.createRow(i+1);
            
            Map<String,String> record=(Map)obj;

            XSSFCellStyle style2 = wb.createCellStyle();
            
            int j = 0;
            for(Object headRowObj : newHeadList)
            {
                Map headRowMap = (Map)headRowObj;
                
                for( String key : record.keySet() )
                {
//                    if(!headMapA.containsKey(key.toUpperCase())) continue;
                    String headKey = String.valueOf(headRowMap.get("ID"));

                    if(!headKey.toUpperCase().equals(key.toUpperCase())) continue;

//                    System.out.println("해더키:"+headKey+"   "+key+"  Value:"+String.valueOf(record.get(key)));
                    String colVal = String.valueOf(record.get(key));
                    if(colVal == "null")colVal = "";
                    
                    XSSFCell cell = dataRow.createCell(j);  
                    cell.setCellValue(colVal);
                    cell.setCellStyle(style2);
                    
                    if(colVal.length() > 35)
                    {
                        //sheet.setColumnWidth(j, 6000);
//                        sheet.autoSizeColumn(j);
                    }

//                    sheet.autoSizeColumn(j);
                    
                    j++;
                }
                
            }
            
            i++;
        }

        //파일 생성 다운
        String excelFileName = MwareConfig.getWebAppPath()+"dream\\imgSlide\\Test.xlsx";
        String fileName =excelName +".xlsx";
        FileOutputStream fileOut = new FileOutputStream(excelFileName);
        
        wb.write(fileOut);
        fileOut.flush();
        fileOut.close();
//        
        java.io.File tempFile = new java.io.File(excelFileName);
//
//        res.setContentType("application/octet-stream; charset=ISO-8859-1");
//        res.setHeader("Content-Disposition", 
//                "attachment; filename=" + K2E(fileName) + ";");
//        res.setContentLength((int)tempFile.length());
//        
//        transport(new FileInputStream(tempFile), res.getOutputStream());
        
        //엑셀 다운
//        String fileName ="grid.xlsx";
        
//        res.setContentType("application/vnd.ms-excel"); 
        res.setContentType("application/vnd.openxml"); 
//        res.setContentType("application/vnd.openxmlformats-officedocument.spreadsheetml.sheet");
//        res.setContentType("application/octet-stream; charset=ISO-8859-1");
        res.setHeader("Content-Disposition", 
            "attachment; filename=" + K2E(fileName) + ";");
        res.setCharacterEncoding("UTF-8");
//        res.setContentLength(Const.nullInt);
        res.setContentLength((int)tempFile.length());
        res.setHeader("Cache-Control", "max-age=0");
        
        
        BufferedOutputStream bos = null;
        OutputStream os = null;
        try
        {
//            os = res.getOutputStream();
            bos = new BufferedOutputStream(res.getOutputStream());
            wb.write(bos);
            
//            os.flush();
//            os.close();
            bos.flush();
            bos.close();
//            getResponse().setContentType("application/vnd.ms-excel");
//            getResponse().setCharacterEncoding("UTF-8");
//
//            String fileName = java.net.URLEncoder.encode("grid", "UTF-8");
//            fileName = fileName +".xlsx";
//
//            getResponse().setHeader("Content-Disposition", "attachment;filename="+fileName);
//            getResponse().setHeader("Cache-Control", "max-age=0");
//            wb.write(bos);  
//            bos.flush();
//            wb.close();
        }   
        finally 
        {
            if(os != null) os.close();
            if (bos != null)
                bos.close();
        }
    }
    
    public static final String KOR_CHARSET = "MS949"; //EUC-KR
       public static final String ENG_CHARSET = "ISO-8859-1";
       private static String K2E(String korean) 
       {
            String english = null;
            
            if (korean == null ) {
                return null;
            }
            
            try { 
                english = new String(korean.getBytes(KOR_CHARSET), ENG_CHARSET);
            } catch (UnsupportedEncodingException e) {
                english = new String(korean);
            }

            return english;
        }
       
    private static void transport(InputStream in, OutputStream out)
            throws IOException 
            {
                    
                BufferedInputStream bin = null;
                BufferedOutputStream bos = null;
                
                try 
                {
                    bin = new BufferedInputStream( in );
                    bos = new BufferedOutputStream( out );
                
                    byte[] buf = new byte[2048]; //buffer size 2K.
                    int read = 0;
//                  while ((read = bin.read(buf)) != -1) 
//                  {
//                      bos.write(buf,0,read);
//                  }

                    while ((read = bin.read()) != -1) {
                        bos.write(read);
                    }
                    
                    bos.flush();
                    bin.close();
                    
                }
                finally 
                {
                    bos.flush();
                    bin.close();
                }        
            }
    
    
    /**
     * Execute Query with Objects
     * @param driveName
     * @param dbUrl
     * @param dbUser
     * @param dbPass
     * @param exeQuery
     * @param objArr
     * @throws IOException
     */
    public static void jdbcConnUpdate(String driveName, String dbUrl, String dbUser, String dbPass , String exeQuery, Object[] objArr) throws IOException
    {
    	//jdbc:oracle:thin:@10.122.246.190:1521:gmms
        String DB_URL = dbUrl;
        String DB_USER = dbUser;
        String DB_PASSWORD = dbPass;

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 드라이버를 로딩한다. 
        	/**
        	 *  MSSQL com.microsoft.sqlserver.jdbc.SQLServerDriver  jdbc:sqlserver://10.214.101.22:1433;databaseName=SEIS
        	 * 	MySQL com.mysql.jdbc.Driver jdbc:mysql://hostname/ databaseName 
				ORACLE oracle.jdbc.driver.OracleDriver jdbc:oracle:thin:@hostname:port Number:databaseName 
				DB2 COM.ibm.db2.jdbc.net.DB2Driver jdbc:db2:hostname:port Number/databaseName 
				Sybase com.sybase.jdbc.SybDriver jdbc:sybase:Tds:hostname: port Number/databaseName 
        	 */
            Class.forName(driveName);
        } catch (ClassNotFoundException e ) {
            e.printStackTrace();
        }

        try {
            // 데이터베이스의 연결을 설정한다.
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            
            // Statement를 가져온다.
            stmt = conn.createStatement();

            PreparedStatement preparedStatement  = conn.prepareStatement(exeQuery);
            int i = 0;
            for(Object obj : objArr)
            {
            	i++;
            	preparedStatement.setString(i, String.valueOf(obj));
            }
    		
    		rs = preparedStatement.executeQuery();
    		
            // SQL문을 실행한다.
           // rs = stmt.executeQuery(query);

        } catch ( Exception e ) {
            e.printStackTrace();
        } finally {
            try {
                // ResultSet를 닫는다.
                rs.close();
                // Statement를 닫는다.
                stmt.close();
                // Connection를 닫는다.
                conn.close();
            } catch ( SQLException e ) {}
        }

    }
    
    public static void jdbcConnBatch(String driveName, String dbUrl, String dbUser, String dbPass , String exeQuery, List<Object[]> paramList) throws IOException
    {
        //jdbc:oracle:thin:@10.122.246.190:1521:gmms
        String DB_URL = dbUrl;
        String DB_USER = dbUser;
        String DB_PASSWORD = dbPass;

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 드라이버를 로딩한다. 
            /**
             *  MySQL com.mysql.jdbc.Driver jdbc:mysql://hostname/ databaseName 
                ORACLE oracle.jdbc.driver.OracleDriver jdbc:oracle:thin:@hostname:port Number:databaseName 
                DB2 COM.ibm.db2.jdbc.net.DB2Driver jdbc:db2:hostname:port Number/databaseName 
                Sybase com.sybase.jdbc.SybDriver jdbc:sybase:Tds:hostname: port Number/databaseName 
             */
            Class.forName(driveName);
        } catch (ClassNotFoundException e ) {
            e.printStackTrace();
        }

        try {
            // 데이터베이스의 연결을 설정한다.
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);
            conn.setAutoCommit(false);
            
            // Statement를 가져온다.
            //stmt = conn.createStatement();

            PreparedStatement preparedStatement  = conn.prepareStatement(exeQuery);
            int j = 0;
            for(Object[] objArr : paramList)
            {
                int i = 0;
                for(Object obj : objArr)
                {
                    i++;
                    preparedStatement.setString(i, String.valueOf(obj));
                }
                preparedStatement.addBatch();
            }
                preparedStatement.executeBatch();
                conn.commit();
            
            // SQL문을 실행한다.
           // rs = stmt.executeQuery(query);

        } catch ( Exception e ) {
            e.printStackTrace();
        } finally {
            try {
                // ResultSet를 닫는다.
                //rs.close();
                // Statement를 닫는다.
                //stmt.close();
                // Connection를 닫는다.
                conn.close();
            } catch ( SQLException e ) {}
        }

    }
    
    /**
     * Execute Query 
     * @param driveName
     * @param dbUrl
     * @param dbUser
     * @param dbPass
     * @param exeQuery
     * @throws IOException
     */
    public static void jdbcConnUpdate(String driveName, String dbUrl, String dbUser, String dbPass , String exeQuery) throws IOException
    {
    	//jdbc:oracle:thin:@10.122.246.190:1521:gmms
        String DB_URL = dbUrl;
        String DB_USER = dbUser;
        String DB_PASSWORD = dbPass;

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        try {
            // 드라이버를 로딩한다. 
        	/**
        	 * 	MySQL com.mysql.jdbc.Driver jdbc:mysql://hostname/ databaseName 
				ORACLE oracle.jdbc.driver.OracleDriver jdbc:oracle:thin:@hostname:port Number:databaseName 
				DB2 COM.ibm.db2.jdbc.net.DB2Driver jdbc:db2:hostname:port Number/databaseName 
				Sybase com.sybase.jdbc.SybDriver jdbc:sybase:Tds:hostname: port Number/databaseName 
        	 */
            Class.forName(driveName);
        } catch (ClassNotFoundException e ) {
            e.printStackTrace();
        }

        try {
            // 데이터베이스의 연결을 설정한다.
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Statement를 가져온다.
            stmt = conn.createStatement();

         // Statement를 가져온다.
            stmt = conn.createStatement();

            // SQL문을 실행한다.
            rs = stmt.executeQuery(exeQuery);

        } catch ( Exception e ) {
            e.printStackTrace();
        } finally {
            try {
                // ResultSet를 닫는다.
                rs.close();
                // Statement를 닫는다.
                stmt.close();
                // Connection를 닫는다.
                conn.close();
            } catch ( SQLException e ) {}
        }

    }

    /**
     * Execute For List
     * @param driveName
     * @param dbUrl
     * @param dbUser
     * @param dbPass
     * @param exeQuery
     * @return
     * @throws IOException
     */
    public static List jdbcConnForList(String driveName, String dbUrl, String dbUser, String dbPass , String exeQuery) throws IOException
    {
    	//jdbc:oracle:thin:@10.122.246.190:1521:gmms
        String DB_URL = dbUrl;
        String DB_USER = dbUser;
        String DB_PASSWORD = dbPass;

        Connection conn = null;
        Statement stmt = null;
        ResultSet rs = null;

        List resultList = null;
        
        try {
            // 드라이버를 로딩한다. 
        	/**
        	 * 	MySQL com.mysql.jdbc.Driver jdbc:mysql://hostname/ databaseName 
				ORACLE oracle.jdbc.driver.OracleDriver jdbc:oracle:thin:@hostname:port Number:databaseName 
				DB2 COM.ibm.db2.jdbc.net.DB2Driver jdbc:db2:hostname:port Number/databaseName 
				Sybase com.sybase.jdbc.SybDriver jdbc:sybase:Tds:hostname: port Number/databaseName 
        	 */
            Class.forName(driveName);
        } catch (ClassNotFoundException e ) {
            e.printStackTrace();
        }

        try {

            // 데이터베이스의 연결을 설정한다.
//        	System.out.println("DB_URL:"+DB_URL+"     DB_USER:"+DB_USER+"     DB_PASSWORD:"+DB_PASSWORD);
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASSWORD);

            // Statement를 가져온다.
            stmt = conn.createStatement();

            // SQL문을 실행한다.
            rs = stmt.executeQuery(exeQuery);
            
            resultList= getResultMapRows(rs);
//            while (rs.next()) { 
//                String empno = rs.getString(1);
//                // 결과를 출력한다.
//                System.out.println( "!!!!!"+
//                   empno ); 
//            }

        } catch ( Exception e ) {
            e.printStackTrace();
        } finally {
            try {
                // ResultSet를 닫는다.
                rs.close();
                // Statement를 닫는다.
                stmt.close();
                // Connection를 닫는다.
                conn.close();
            } catch ( SQLException e ) {}
        }

        return resultList;
    }
    
    
    private static List<Map> getResultMapRows(ResultSet rs) throws Exception 
    { 
        // ResultSet 의 MetaData를 가져온다. 
        ResultSetMetaData metaData = rs.getMetaData(); 
        // ResultSet 의 Column의 갯수를 가져온다. 
        int sizeOfColumn = metaData.getColumnCount(); 

        List<Map> list = new ArrayList<Map>(); 
        Map<String, Object> map; 
        String column; 
        // rs의 내용을 돌려준다. 
        while (rs.next()) 
        { 
            // 내부에서 map을 초기화 
            map = new HashMap<String, Object>(); 
            // Column의 갯수만큼 회전 
            for (int indexOfcolumn = 0; indexOfcolumn < sizeOfColumn; indexOfcolumn++) 
            { 
                column = metaData.getColumnName(indexOfcolumn + 1); 
                // map에 값을 입력 map.put(columnName, columnName으로 getString) 
                map.put(column, rs.getString(column)); 
            } 
            // list에 저장 
            list.add(map); 
        } 
        return list; 
    }
    
    /**
     * AC LOV Header
     * @param resultList
     * @param headerList
     * @return
     */
    public static String makeHeaderForAcLov(List resultList, List headerList )
    {
      List headList = new ArrayList();
      
      //데이터 결과  리스트의 수량이 0보다 크면...
      if(resultList.size() > 0)
      {
    	  //첫번째 Row를 추출해서 iterator를 만듬.
          Iterator headIter = ((Map)resultList.get(0)).keySet().iterator();
          int listSize = ((Map)resultList.get(0)).keySet().size();

          Map hMap = null;
          while(headIter.hasNext())
          {
        	  //조회된 값의 column ID와 Header 정보의 Column ID를 비교하여 같은 값이 있는지 확인한다.
        	  String headkey = (String)headIter.next();
        	  boolean flag = false;
        	  for(int i = 0; headerList.size() > i ; i++)
              {
                  hMap = (Map)headerList.get(i);
                  
                  if(headkey.toUpperCase().equals(String.valueOf(hMap.get("ID")).toUpperCase()))
                  {
                	  flag = true;
                	  break;
                  }
              }
        	  
        	  //조회된 값의 Column Id와 Header의 Column ID가 같다면 Header로 세팅한다.
        	  if(flag)
        	  {
        		  Iterator iter = hMap.keySet().iterator();
                  Map headMap = new HashMap();
                  
                  while(iter.hasNext())
                  {
                      String key = (String)iter.next();
                      String value = String.valueOf(hMap.get(key));
                      
                      if(key.toLowerCase().equals("id")) value = value.toUpperCase();

                      headMap.put(key.toLowerCase(), value == null?"":value);
                      
                      headMap.remove("height");
                  }
                  
        		  //header 정보에 조회된 Header List를 세팅한다.
        		  headList.add(headMap);
        	  }
        	  
        	  //Header 정보에 Column Id가 없다면 화면에 표시되지 않는다.
        	 
          }
      }
      //결과 List의 항목이 1개도 없을경우...Head List의 값으로 Head 세팅
      else
      {
          for(int i = 0; headerList.size() > i ; i++)
          {
              Map test = (Map)headerList.get(i);
              Iterator iter = test.keySet().iterator();
              Map headMap = new HashMap();
              
              while(iter.hasNext())
              {
                  String key = (String)iter.next();
                  String value = String.valueOf(test.get(key));
                  
                  if(key.toLowerCase().equals("id")) value = value.toUpperCase();

                  headMap.put(key.toLowerCase(), value == null?"":value);
                  
                  headMap.remove("height");
              }
              headList.add(headMap); 
          }
      }
      
      Map testmap = new HashMap();
      testmap.put("head", headList);
      testmap.put("data",makeJson(resultList));
      
      Gson gson = new Gson();
      String dataJString = gson.toJson(makeJson(resultList));
      
      dataJString = dataJString.replaceAll("\"ID\"", "id");
      dataJString = dataJString.replaceAll("\"OPEN\"", "open");
      dataJString = dataJString.replaceAll("\"false\"", "false");
      dataJString = dataJString.replaceAll("\"true\"", "true");
      dataJString = dataJString.replaceAll("\"ROWS\"", "rows");
      dataJString = dataJString.replaceAll("\"rows\"", "rows");
      
      StringBuffer strB = new StringBuffer();
      
      strB.append("{\"data\":");
      strB.append(dataJString);
      strB.append(",\"head\":");
      strB.append(gson.toJson(headList));
      strB.append("}");
      
      System.out.println("!!!!!!!"+strB.toString());
      return strB.toString();
        
    }
    
    public static String aesEncodeString(String str){
    	String encodeStr = "";
    	try {
    		encodeStr = AES256Cipher2.getInstance().AES_Encode(str);
		} catch (Exception e) {
    		//ETC- ServerJRE 폴더를 참조하세요.
			e.printStackTrace();
		}
    	
    	return encodeStr;
    }
    
    public static String urlCallValue(String strURL)
    {
    	URL myURL;
    	InputStream is;
    	BufferedReader br;
    	String data;
    	StringBuffer sb1 = new StringBuffer();
    	
    	try{
    		// URL을 표시하는 String으로 URL클래스 객체생성.
    		myURL = new URL(strURL);
    	 
    		// 생성된 URL클래스로 URL이 지시하는 서버와 접속후.
    		// 해당 스트림을 넘겨준다.
    		is = myURL.openStream();
    	 
    		// 입력 스트림을 이용하여 BufferedReader 클래스 객체를 생성.
    		br = new BufferedReader(new InputStreamReader(is));
    	   
    		// 입력 스트림에서 데이터가 완료될때까지 데이터를 읽어서 화면에 표시.
    		while((data = br.readLine()) != null){
    		  sb1.append(data);
    		}
    	} catch(Exception e) {
    	   e.printStackTrace();
    	   System.out.println("url = " + strURL);
    	   System.out.println("ViewURL--> made in parana");
    	}
    	return sb1.toString().trim();
    }
    
    /**
     * data에 -와 :가 붙여져서 있으면 빼주고,
     * 없으면 년월일 시분초로 나누어서 -와 :를 붙여준다.
     * @author  nhkim8548
     * @version $Id$
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String convertDateTime(String data)
    {
        String result = "";

        int tempHyphenIndex = data.indexOf("-");
        int tempColonIndex = data.indexOf(":");
        
        // -1 이라면 '-'과 ':'이 없는 경우이다.
        if (tempHyphenIndex == -1 && tempColonIndex == -1 && data.length() == 14)
        {
        	if(data.length() > 8) {
        		result = convertDate(data.substring(0, 8)) +" "+ convertTime(data.substring(8)) ;
        	} else if(data.length() == 8){
        		result = convertDate(data.substring(0, 8));
        	} else {
        		result = convertDate(data);
        	}
        }
        else
        {
            result = data.replaceAll("-", "").replaceAll(":", "").replaceAll(" ", "");
        }
        
        return result;
        
    }

    public static List<Method> getAllMethods(List<Method> fields, Class<?> type)
    {
        fields.addAll(Arrays.asList(type.getDeclaredMethods()));

        if (type.getSuperclass() != null) {
            getAllMethods(fields, type.getSuperclass());
        }

        return fields;
    }
    

    private static String getMethodName(String configName) 
    {
        return getMethodName(configName, "set"); 
    }
    
    public static String getMethodName(String configName, String mType) 
    {
        mType = mType.toLowerCase();
        StringTokenizer stConfigName = new StringTokenizer(configName, "_");
        
        String methodName = "";
        while (stConfigName.hasMoreTokens())
        {
            String nameToken = stConfigName.nextToken();
            
            methodName = methodName + nameToken.substring(0, 1).toUpperCase() + nameToken.substring(1).toLowerCase();
        }
               
        return mType + methodName;
    }
    
    
    public static Object makeDTO(Map<String,Object> mapDto, Class className) throws RuntimeException
    {
        try {
            Method configMethod = null;
            String methodName = "";
            
            Object obj = className.newInstance();
//        Method[] methods = className.getMethods();
            boolean isMethod = false;
            
            List<Method> methods = new ArrayList<Method>();
            methods = getAllMethods(methods, className);
            
            for( String key : mapDto.keySet() )
            {
                methodName = getMethodName(key).toUpperCase();
                isMethod = false;
                for(Method method : methods)
                {
                    if(methodName.equals(method.getName().toUpperCase()))
                    { 
                        isMethod = true;
                        methodName = method.getName();
                    }
                    
                    if(isMethod) break;
                }
                
                if(!isMethod) continue;
                
                configMethod = className.getMethod(methodName, new Class[]{java.lang.String.class});
                configMethod.invoke(obj, new Object[]{StringUtil.valueOf(mapDto.get(key))});
                
            }
            
            return obj;
        }
        catch(IllegalAccessException | InvocationTargetException | InstantiationException | NoSuchMethodException e) {
            throw new RuntimeException(e);
        }
    }
    
    
    
    public static Object makeDetailFromList(List list, Object obj) throws RuntimeException
    {
        if(list.isEmpty() || list.size() == 0 || list.size() > 1) return obj;  
        
        if(list.get(0) instanceof Map)
        {
            return CommonUtil.makeDTO((Map)list.get(0), obj.getClass());
        }
        else if(list.get(0) instanceof BaseDTO)
        {
            return list.get(0);
        }
        else
        {
            return obj;
        }
    }
    
    public static boolean isNullCheck(Object id) 
    {
    	if (id instanceof List)
    	{
    		List s = (List) id;
    		if(null == s || s.size() == 0)
    			return true;
		}    	
    	else if (id instanceof String[])
    	{
    		String[] s = (String[]) id;
    		if(null == s || s.length == 0)
    			return true;
		}
    	else 
    	{
    		if(null == id || "".equals(id) || "NULL".equals(id) || "null".equals(id) )
    			return true;
		}
    	
    	return false;
    }
    
    /**
     * 숫자를 제외한 모든 특수문자 및 공백 제거
     * 
     * @author nhkim8548
     * @version $Id$
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String getRowDateToNum(Object data)
    {
        String clean = String.valueOf(data).replaceAll("[^0-9]", "");
        
        return clean;
    }
    
    /**
     * '숫자', '-', '.' 을 제외한 특수문자 및 공백 제거 
     * 
     * @author nhkim8548
     * @version $Id$
     * @since   1.0
     * 
     * @param data
     * @return
     */
    public static String getRowMoneyToNum(Object data)
    {
        String clean = String.valueOf(data).replaceAll("[^-0-9.]", "");
        
        return clean;
    }

    public static String setDecoBeanId(String initBeanId,String compNo)
    {
        List<Map> decoList = MwareConfig.getDecoMapList();

        for(Map decoMap : decoList)
        {
            String beanNo = StringUtil.valueOf(decoMap.get("BEAN_NO")).toUpperCase();
            if(initBeanId.toUpperCase().equals(beanNo) && compNo.equals(decoMap.get("COMP_NO")))
            {
                initBeanId = "null".equals(String.valueOf(decoMap.get("PACKAGE_NO")))?initBeanId:String.valueOf(decoMap.get("PACKAGE_NO"))+initBeanId;
                break;
            }
        }
        
        System.out.println("Decorator Pattern Applied:"+initBeanId);
        return initBeanId;
    }
    
    public static Object getBean(String name, HttpServletRequest request)
    {
        return getBean(name, getUser(request));
    }
    
    public static Object getBean(String name, User user)
    {
        return getBean(name, user.getCompNo());
    }
    
    public static Object getBean(String beanId) {
        
//        ApplicationContext applicationContext = ApplicationContextProvider.getApplicationContext();
//        
//        if( applicationContext == null ) {
//            throw new NullPointerException("Spring의 ApplicationContext초기화 안됨");
//        }
//        
        return BaseAction.ctx.getBean(beanId);
    }

    public static Object getBean(String name, String compNo)
    {
        try {
            String beanName = setDecoBeanId(name, compNo);
            return getBean(beanName);
        }
        catch(BeansException be) {
            String camelBeanName = setDecoBeanId(name.substring(0, 1).toUpperCase()+name.substring(1), compNo);
            return getBean(camelBeanName);
        }
    }
    
    /**
     * 현재 로그인 유저 리턴
     * 
     * @return
     */
    public static User getUser()
    {
        User user = null;
        if(RequestContextHolder.getRequestAttributes() == null)
        {
            String language = "en"; //기본 랭귀지 설정 ?!!!?!!?!?!?
            Locale locale = new Locale(language);
            user = new User();
            user.setLangId(language);
            user.setLocale(locale);
        }
        else
        {                
            HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.currentRequestAttributes()).getRequest();
            user = getUser(request);
        }
        return user;
    }
    
    /**
     * 현재 로그인 유저 리턴
     * @author  javaworker
     * @version $Id: BaseAction.java,v 1.2 2015/01/09 00:16:42 pochul2423 Exp $
     * @since   1.0
     * 
     * @param request
     * @return
     */
    public static User getUser(HttpServletRequest request)
    {
        HttpSession session = request.getSession();
        
        User user = (User) session.getAttribute(request.getSession().getId());
        if(user == null)
        {
            ConfigService configService = (ConfigService)getBean("configService");
            String language = configService.findLanguage();//"en"; //기본 랭귀지 설정 ?!!!?!!?!?!?
            Locale locale = new Locale(language);
            user = new User();
            user.setLangId(language);
            user.setLocale(locale);
        }
        return user;
    }
    
    public static void makeJsonResult(List resultList, HttpServletRequest request,  HttpServletResponse response, String totalCount) throws IOException
    {
        String isHeaderLoaded = request.getParameter("isHeaderLoaded");
        int firstRow = 0;
        String totCount = request.getParameter("isTotalCount");

        if (totalCount == null || totalCount.isEmpty()) {
            totalCount = "0";
        }

        try {
            firstRow = Integer.parseInt(request.getParameter("firstRow"));
        } catch (NumberFormatException e) {
            firstRow = 0;
        }

        if (totCount == null || "null".equals(totCount) || "0".equals(totCount)) {
            totCount = totalCount;
        }

        Map<String, Object> result = CommonUtil.makeResultJson(resultList);

        String gridMaxLoadCount = MwareConfig.getGridMaxLoadCount();
        int maxLoadCount = Integer.parseInt(gridMaxLoadCount);

        int calculatedTotalCount = firstRow + maxLoadCount < Integer.parseInt(totCount) ? firstRow + maxLoadCount : Integer.parseInt(totCount);

        result.put("view_count", totCount);
        result.put("total_count", calculatedTotalCount);
        result.put("pos", firstRow);

        String jsonString = CommonUtil.makeJsonString(result);

        response.getWriter().print(jsonString);
        resultList.clear();
        result.clear();
    }
    
    //순서변경
    public static List setGridMap(HttpServletRequest request)
    {
        String gridIds = request.getParameterValues("ids")[0];
        String[] gridIdArr = gridIds.split(",");
        
        Map paramMap = request.getParameterMap();
        Iterator<String> keys = null;
        
        List returnList = new ArrayList();
        Map parameterMap = null;
        
        for(String gridId : gridIdArr)
        {
            parameterMap = new HashMap();
            keys = paramMap.keySet().iterator();
            while( keys.hasNext() ){
                String key = keys.next();
                
                if(key.indexOf("_") > 0)
                {
                    String[] idNColumnId = key.split("_");
                    if(gridId.equals(idNColumnId[0]))
                    {
                        parameterMap.put(idNColumnId[1].replace("!", ""), ((String[])paramMap.get(key))[0]);
                    }
                }

            }
            
            returnList.add(parameterMap);
        }
        
        return returnList;
    }

}
