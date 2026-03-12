package common.util;

import java.text.DecimalFormat;

/**
 * String 처리 관련
 * @author  javaworker
 * @version $Id: StringUtil.java,v 1.1 2013/08/30 09:09:48 javaworker Exp $
 * @since   1.0
 *
 */
public class StringUtil
{
    /**
     * 배열을 반대로 한다.
     * @author  javaworker
     * @version $Id: StringUtil.java,v 1.1 2013/08/30 09:09:48 javaworker Exp $
     * @since   1.0
     * 
     * @param origin
     * @return
     */
    public static String [] convertArray(String [] origin)
    {
        int dataLength = 0;
        if (origin == null || (dataLength = origin.length) == 0)
        {
            return origin;
        }

        String [] result = new String[dataLength];
        
        for (int i=0; i<dataLength; i++)
        {
            result[dataLength-(i+1)] = origin[i];
        }

        return result;
    }
    
    /**
     * 배열을 반대로 한다.
     * @author  javaworker
     * @version $Id: StringUtil.java,v 1.1 2013/08/30 09:09:48 javaworker Exp $
     * @since   1.0
     * 
     * @param origin
     * @return
     */
    public static String [][] convertArray(String [][] origin)
    {
        int dataLength = 0;
        if (origin == null || (dataLength = origin.length) == 0)
        {
            return origin;
        }

        String [][] result = new String[dataLength][];
        
        for (int i=0; i<dataLength; i++)
        {
            result[dataLength-(i+1)] = origin[i];
        }

        return result;
    }
    
    /**
     * String을 length 만큼 배열로 만들어서 리턴한다.
     * @author  javaworker
     * @version $Id: StringUtil.java,v 1.1 2013/08/30 09:09:48 javaworker Exp $
     * @since   1.0
     * 
     * @param origin
     * @param length
     * @return
     */
    public static String [] stringToArray(String origin, int length)
    {
        String [] resultArray = new String[length];
        
        for (int i=0; i<length; i++)
        {
            resultArray[i] = origin;
        }
        
        return resultArray;
    }
    
    /**
     * String[]을 length 만큼 배열로 만들어서 리턴한다.
     * @author  javaworker
     * @version $Id: StringUtil.java,v 1.1 2013/08/30 09:09:48 javaworker Exp $
     * @since   1.0
     * 
     * @param origin
     * @param length
     * @return
     */
    public static String [] arrayLength(String [] origin, int length)
    {
        String [] resultArray = new String[length];
        
        // 자르려는 배열의 길이보다 배열이 작다면 현재 배열을 리턴한다.
        if (origin.length < length)
        {
            return origin;
        }
        
        for (int i=0; i<length; i++)
        {
            resultArray[i] = origin[i];
        }
        
        return resultArray;
    }
    
    public static String valueOf(Object obj) {
        String result = "";
        if(obj instanceof Double || obj instanceof Float)
        {
            result = new DecimalFormat("###.####").format(obj);
        }
        else
        {
            result = String.valueOf(obj);
        }
        return result == "null"?"":result;
    }
    
}
