package common.util;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.StringTokenizer;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

/**
 * mware 파일 관련 Util
 * @author  javaworker
 * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
 * @since   1.0
 */
public class FileUtil
{
    /**
     * 파일의 내용을 String 으로 리턴한다.
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param fileName
     * @return
     * @throws IOException
     * @throws FileNotFoundException
     */
    public static String readFile(String fileName) throws IOException, FileNotFoundException
    {
        // 최대 파일 크기는 100,000[byte]로 한다.
        StringBuffer sFileContent = new StringBuffer(100000);
        
        FileReader fileReader = new FileReader(fileName);
        if (fileReader != null) 
        {
            BufferedReader brReader = new BufferedReader(fileReader);
            if (brReader != null) 
            {
                while(brReader.ready()) 
                {
                    String sLine = brReader.readLine();
                    if ( sLine == null )
                    {
                        break;
                    }
                    sFileContent.append( sLine ).append( '\n' );
                }
                brReader.close();
            }
            fileReader.close();
        }
    
        return sFileContent.toString();
    }
    
    /**
     * 파일에 내용을 쓴다.
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param fileName
     * @param content
     * @throws IOException
     */
    public static void writeFile(String fileName, String content) throws IOException
    {
        FileOutputStream fos = new FileOutputStream(fileName);
        for ( int i = 0; i < content.length(); i++ ) 
        {
            fos.write(content.charAt(i));
        }
        fos.close();
    }
    
    /**
     * file Name에서 뒤의 확장자를 추출하여 리턴
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param fileName
     * @return
     */
    public static String getFileType(String fileName) 
    {
        // fileName을 . 으로 토튼을 설정하면 가장 뒤에 토튼이 확장자가 된다. 
        
        StringTokenizer stFileName = new StringTokenizer(fileName, ".");
        
        String fileType = "";
        
        while (stFileName.hasMoreTokens())
        {
            fileType = stFileName.nextToken();
        }
        
        
        return fileType;
    }
    
    /**
     * xls 엑셀파일 Data 추출
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param mgImpCommonDTO
     * @return
     */
    public static String[][] getXSSFdata(String excelFileDir, String excelFileName)
    {
        //excel에서 읽어 온 data
        String[][] excelData = null;
        FileInputStream fis = null;
        try
        {
            String filePath = excelFileDir + excelFileName;
            File file = new File(filePath);
            fis = new FileInputStream(file);
            XSSFWorkbook wb = new XSSFWorkbook(fis);

            Sheet sheet = wb.getSheetAt(0);
            
            excelData = FileUtil.sheetTOStringArray(sheet);
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        finally
        {
            try
            {
                if (fis != null) fis.close();
            }
            catch(IOException ioe){}
        }
        
        return excelData;
    }

    /**
     * Excel 의 data를 String 배열로 추출 
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param excelFileDir : Excel 저장 directory
     * @param excelFileName : Excel 파일이름
     * @return
     */
    public static String[][] getExcelData(String excelFileDir, String excelFileName)
    {
        String [][] excelData = null;
        
        String fileType = FileUtil.getFileType(excelFileName);
        
        // HSSF : xls
        if ("xls".equals(fileType.toLowerCase()))
        {
            excelData = FileUtil.getHSSFdata(excelFileDir, excelFileName);
        }
        // XSSF : excel 2007 이상
        else if ("xlsx".equals(fileType.toLowerCase()))
        {
            excelData = FileUtil.getXSSFdata(excelFileDir, excelFileName);
        }
        
        return excelData;
    }
    
    /**
     * xlsx 엑셀파일 Data 추출
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param mgImpCommonDTO
     * @return
     */
    public static String[][] getHSSFdata(String excelFileDir, String excelFileName)
    {
        //excel에서 읽어 온 data
        String[][] excelData = null;
        
        FileInputStream fis = null;
        try
        {
            String filePath = excelFileDir + excelFileName;
            
            fis = new FileInputStream(filePath);
            HSSFWorkbook wb = new HSSFWorkbook(fis);

            Sheet sheet = wb.getSheetAt(wb.getActiveSheetIndex());
            
            excelData = FileUtil.sheetTOStringArray(sheet);
        }
        catch(Exception ex)
        {
            ex.printStackTrace();
        }
        finally
        {
            try
            {
                if (fis != null) fis.close();
            }
            catch(IOException ioe){}
        }
        
        return excelData;
    }
    
    /**
     * Excel Sheet(Apache POI)를 String[][] 로 변환
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.3 2013/12/10 08:12:30 javaworker Exp $
     * @since   1.0
     * 
     * @param sheet
     * @return
     */
    public static String[][] sheetTOStringArray(Sheet sheet)
    {
        int rowNumber = sheet.getLastRowNum();
        int cellNumber = sheet.getRow(0).getLastCellNum();
        
        String [][] excelData = new String[rowNumber+1][cellNumber];
        
        for (int i=0; i<=rowNumber; i++)
        {
            Row row = sheet.getRow(i);
            if (row == null) continue;
            
            for (int j=0; j<cellNumber; j++)
            {
                Cell cell = row.getCell(j);
                
                if (cell == null)
                {
                    excelData[i][j] = "";
                    continue;
                }
                switch(cell.getCellType()) 
                {
                    /*
                    case Cell.CELL_TYPE_STRING:
                        excelData[i][j] = cell.getRichStringCellValue().getString();
                        break;
                    case Cell.CELL_TYPE_NUMERIC:
                        if(DateUtil.isCellDateFormatted(cell)) 
                        {
                            excelData[i][j] = cell.getDateCellValue().toString();
                        } 
                        else 
                        {
                            excelData[i][j] = Double.toString(cell.getNumericCellValue());
                        }
                        break;
                    case Cell.CELL_TYPE_BOOLEAN:
                        
                        break;
                    */
                    case Cell.CELL_TYPE_FORMULA:
                        
                        try
                        {
                            // 수식 안의 값이 String
                            excelData[i][j] = cell.getRichStringCellValue().getString();
                        }
                        catch(Exception ex)
                        {
                            try
                            {
                                // 수식 안의 값이 숫자
                                excelData[i][j] = Double.toString(cell.getNumericCellValue());
                            }
                            catch(Exception ex2)
                            {
                                // String 문자열로 그대로 나타나게 함
                                excelData[i][j] = cell.toString();
                            }
                        }
                        break;
                    case Cell.CELL_TYPE_NUMERIC:
                        if (DateUtil.isCellDateFormatted(cell))
                        {
                            SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
                            excelData[i][j] = sdf.format(cell.getDateCellValue());
                        }
                        else
                        {
                            cell.setCellType(Cell.CELL_TYPE_STRING);
                            excelData[i][j] = cell.toString().replaceAll(",", "");
                        }
                        break;
                    default:
                        excelData[i][j] = cell.toString();
                }
            }
        }
        
        return excelData;
    }
    /**
     * file Name추출
     * @author  javaworker
     * @version $Id: FileUtil.java,v 1.1 2015/09/03 07:58:34 brpark Exp $
     * @since   1.0
     * 
     * @param fileName
     * @return
     */
    public static String getFileName(String filePath) 
    {
        String[] fileToken = filePath.split("\\\\");
        String fileName = fileToken[fileToken.length-1];
        return fileName.split("\\.")[0];
    }
}
